package net.hecco.subterrous.mixin.ambience;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.material.FogType;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

    @Shadow
    private ClientLevel level;

    @Inject(method = "doesMobEffectBlockSky", at = @At(value = "HEAD"), cancellable = true)
    private void subterrous$doesMobEffectBlockSky(Camera camera, CallbackInfoReturnable<Boolean> cir) {
        if (camera.getEntity() instanceof LivingEntity living && living.hasEffect(STEffects.RED_FEVER)) {
            cir.setReturnValue(true);
        }
    }

    @Unique
    private static float subterrous$fogFactor = 0;

    @Unique private static boolean subterrous$caveFogRenders;
    @Unique private static boolean subterrous$spectatorCaveFog;
    @Unique private static boolean subterrous$configListenersRegistered = false;

    @Unique
    private static float subterrous$tickDepthFogFactor(Camera camera, ClientLevel level, float factor) {
        if (!subterrous$caveFogRenders) return 0;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return 0;

        float darkness = Math.min((float) (camera.getPosition().y - level.getLevelData().getHorizonHeight(level)), 0);
        boolean isUnderground = darkness < 0;
        boolean noSkyLight = level.getBrightness(LightLayer.SKY, BlockPos.containing(minecraft.player.position())) == 0;

        boolean notSpectator = true;
        if (!subterrous$spectatorCaveFog) {
            if (level.getBlockState(camera.getBlockPosition()).isSolidRender(level, camera.getBlockPosition())) {
                notSpectator = false;
            }
        }

        if (camera.getFluidInCamera() == FogType.NONE && isUnderground && level.dimension() == Level.OVERWORLD && noSkyLight && notSpectator) {
            return Mth.lerp(0.001f, factor, 1);
        } else {
            return Mth.lerp(0.0005f, factor, 0);
        }
    }

    @Inject(method = "renderSky", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;getFluidInCamera()Lnet/minecraft/world/level/material/FogType;"))
    private void subterrous$tickFogFactor(Matrix4f frustumMatrix, Matrix4f projectionMatrix, float partialTick, Camera camera, boolean isFoggy, Runnable skyFogSetup, CallbackInfo ci) {
        if (!subterrous$configListenersRegistered) {
            Services.CONFIG.registerConfigUpdateListener(() -> {
                subterrous$caveFogRenders = Services.CONFIG.getBoolConfigValue("caveFogRenders");
                subterrous$spectatorCaveFog = Services.CONFIG.getBoolConfigValue("spectatorCaveFog");
            });
            subterrous$caveFogRenders = Services.CONFIG.getBoolConfigValue("caveFogRenders");
            subterrous$spectatorCaveFog = Services.CONFIG.getBoolConfigValue("spectatorCaveFog");
            subterrous$configListenersRegistered = true;
        }
        subterrous$fogFactor = subterrous$tickDepthFogFactor(Minecraft.getInstance().gameRenderer.getMainCamera(), Minecraft.getInstance().level, subterrous$fogFactor);
    }

    @ModifyVariable(method = "renderSky", at = @At(value = "STORE", ordinal = 0))
    private float[] subterrous$fadeSunrise(float[] original, @Local(argsOnly = true) float partialTick) {
        if (original != null) {
            if (Minecraft.getInstance().level != null && Minecraft.getInstance().player != null && subterrous$fogFactor > 0.001f) {
                ClientLevel level = Minecraft.getInstance().level;
                float darkness = Math.min((float) (Minecraft.getInstance().player.getEyePosition(partialTick).y - level.getLevelData().getHorizonHeight(level)), 0);
                float i = 1 - (subterrous$fogFactor * (float) Math.clamp(Math.pow(-0.015f * darkness, 0.2), 0, 1));
                original[3] = original[3] * i;
            }
        }
        return original;
    }

    @ModifyExpressionValue(method = "renderSky", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"))
    private float subterrous$depthFogHideSky(float original, @Local(argsOnly = true) float partialTick) {
        if (Minecraft.getInstance().level != null && Minecraft.getInstance().player != null && subterrous$fogFactor > 0.001f) {
            ClientLevel level = Minecraft.getInstance().level;
            float darkness = Math.min((float) (Minecraft.getInstance().player.getEyePosition(partialTick).y - level.getLevelData().getHorizonHeight(level)), 0);
            float depth = Math.max(-darkness, 0.0F);

            float fade = (subterrous$fogFactor * (float)Math.pow(depth * 0.015F, 0.2F));

            fade = Mth.clamp(fade, 0.0F, 1.0F);

            return Math.min(original + (fade), 1.0F);
        }
        return original;
    }
}
