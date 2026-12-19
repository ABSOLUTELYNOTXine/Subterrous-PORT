package net.hecco.subterrous.mixin.ambience;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hecco.subterrous.definition.effect.RedriftedFogFunction;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBiomes;
import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.Util;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.CubicSampler;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.IntSupplier;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @Shadow @Final @Mutable private static List<FogRenderer.MobEffectFogFunction> MOB_EFFECT_FOG;

    @Shadow private static float fogRed;

    @Shadow private static float fogBlue;

    @Shadow
    private static float fogGreen;

    @Shadow
    private static FogRenderer.MobEffectFogFunction getPriorityFogFunction(Entity entity, float partialTick) {
        return null;
    }

    static {
        MOB_EFFECT_FOG = new ArrayList<>(MOB_EFFECT_FOG);
        MOB_EFFECT_FOG.add(new RedriftedFogFunction());
    }

    @Unique private static float subterrous$fogRed;
    @Unique private static float subterrous$fogGreen;
    @Unique private static float subterrous$fogBlue;

    @Unique private static float subterrous$fogFactor = 0;
    @Unique private static float subterrous$oFogFactor = 0;

    @Unique
    private static BooleanSupplier subterrous$caveFogRenders = () -> Services.CONFIG.getBoolConfigValue("caveFogRenders");
    @Unique
    private static BooleanSupplier subterrous$lushCavesFog = () -> Services.CONFIG.getBoolConfigValue("lushCavesFog");
    @Unique
    private static BooleanSupplier subterrous$dripstoneCavesFog = () -> Services.CONFIG.getBoolConfigValue("dripstoneCavesFog");
    @Unique
    private static BooleanSupplier subterrous$deepDarkFog = () -> Services.CONFIG.getBoolConfigValue("deepDarkFog");
    @Unique
    private static BooleanSupplier subterrous$spectatorCaveFog = () -> Services.CONFIG.getBoolConfigValue("spectatorCaveFog");
    @Unique
    private static IntSupplier subterrous$caveFogDensity = () -> Services.CONFIG.getIntConfigValue("caveFogDensity");


    @Inject(method = "setupFog", at = @At("HEAD"))
    private static void subterrous$fogFactorUpdate(Camera camera, FogRenderer.FogMode fogMode, float farPlaneDistance, boolean shouldCreateFog, float partialTick, CallbackInfo ci) {
        subterrous$fogFactor = subterrous$tickDepthFogFactor(camera, Minecraft.getInstance().level, partialTick, subterrous$fogFactor);
    }

    @Inject(method = "setupColor", at = @At("TAIL"))
    private static void subterrous$redFeverFogColor(Camera camera, float partialTicks, ClientLevel level, int renderDistanceChunks, float bossColorModifier, CallbackInfo ci) {
        boolean affected = subterrous$canRenderCaveFog();
        if (camera.getFluidInCamera() == FogType.NONE && camera.getEntity() instanceof LivingEntity entity) {
            if (entity.getEffect(STEffects.RED_FEVER) != null) {
                float i = entity.getEffect(STEffects.RED_FEVER).getBlendFactor(entity, partialTicks);
                fogRed = Mth.lerp(i, fogRed,   0.4F);
                fogGreen = Mth.lerp(i, fogGreen, 0.05F);
                fogBlue = Mth.lerp(i, fogBlue,  0.05F);
                affected = true;
            }
        }

        if (affected) {
            RenderSystem.clearColor(fogRed, fogGreen, fogBlue, subterrous$canRenderCaveFog() ? 1 : 0);
        }
    }

    @Inject(method = "setupColor", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;clearColor(FFFF)V", ordinal = 1, shift = At.Shift.BEFORE))
    private static void subterrous$depthFogColor(Camera activeRenderInfo, float partialTicks, ClientLevel level, int renderDistanceChunks, float bossColorModifier, CallbackInfo ci) {
        float darkness = Math.min((float) (Minecraft.getInstance().player.getEyePosition(partialTicks).y - level.getLevelData().getHorizonHeight(level)), 0);
        FogType fogtype = activeRenderInfo.getFluidInCamera();
        if (subterrous$canRenderCaveFog() && fogtype == FogType.NONE) {
            float i = (float) (subterrous$fogFactor * Math.clamp(Math.pow(-0.3f * darkness, 0.3), 0, 1));
            Vec3 vec31 = activeRenderInfo.getPosition().scale(0.25F);
            Vec3 vec32 = CubicSampler.gaussianSampleVec3(vec31, (x, y, z) -> {
                if (level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(STBiomes.REDSTONE_CAVES)) {
//                    Subterrous.LOGGER.info("true~!!!");
                    return Vec3.fromRGB24(0x430904);
                }
                if (subterrous$lushCavesFog.getAsBoolean() && level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(Biomes.LUSH_CAVES)) {
//                    Subterrous.LOGGER.info("true~!!!");
                    return Vec3.fromRGB24(0x34382f);
                }
                if (subterrous$dripstoneCavesFog.getAsBoolean() && level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(Biomes.DRIPSTONE_CAVES)) {
//                    Subterrous.LOGGER.info("true~!!!");
                    return Vec3.fromRGB24(0x110f0c);
                }
                if (subterrous$deepDarkFog.getAsBoolean() && level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(Biomes.DEEP_DARK)) {
//                    Subterrous.LOGGER.info("true~!!!");
                    return Vec3.fromRGB24(0x010102);
                }
                return Vec3.fromRGB24(level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).value().getFogColor()).scale(0.13);
            });

            fogRed = (float) Math.max(0, Mth.lerp(i, fogRed, vec32.x));
            fogGreen = (float) Math.max(0, Mth.lerp(i, fogGreen, vec32.y));
            fogBlue = (float) Math.max(0, Mth.lerp(i, fogBlue, vec32.z));
        }
    }

    @Unique
    private static boolean subterrous$canRenderCaveFog() {
        return subterrous$fogFactor > 0;
    }

    @Inject(method = "setupFog", at = @At("TAIL"))
    private static void subterrous$depthFog(Camera camera, FogRenderer.FogMode fogMode, float farPlaneDistance, boolean shouldCreateFog, float partialTick, CallbackInfo ci, @Local FogRenderer.FogData fogrenderer$fogdata) {
        ClientLevel level = Minecraft.getInstance().level;
        float darkness = Math.min((float) (Minecraft.getInstance().player.getEyePosition(partialTick).y - level.getLevelData().getHorizonHeight(level)), 0);
        if (subterrous$canRenderCaveFog()) {

            float depthFogFactor = (float) (subterrous$fogFactor * Math.clamp(Math.pow(-0.015f * darkness, 0.2), 0, 1));

            double caveStart = subterrous$getCaveStart(camera, level);

            RenderSystem.setShaderFogStart((float) Mth.lerp(depthFogFactor, RenderSystem.getShaderFogStart(), caveStart));

            double caveEnd = subterrous$getCaveEnd(camera, level);

            RenderSystem.setShaderFogEnd((float) Mth.lerp(depthFogFactor, RenderSystem.getShaderFogEnd(), caveEnd));

            RenderSystem.setShaderFogShape(FogShape.SPHERE);
        }
    }

    @Unique
    private static double subterrous$getCaveStart(Camera camera, ClientLevel level) {
        return CubicSampler.gaussianSampleVec3(camera.getPosition().subtract(2.0F, 2.0F, 2.0F).scale(0.25F), (x, y, z) -> {
            if (subterrous$dripstoneCavesFog.getAsBoolean() && level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(Biomes.DRIPSTONE_CAVES)) {
                return new Vec3(-20, 0, 0);
            }
            return new Vec3(0, 0, 0);
        }).x();
    }

    @Unique
    private static double subterrous$getCaveEnd(Camera camera, ClientLevel level) {
        return CubicSampler.gaussianSampleVec3(camera.getPosition().subtract(2.0F, 2.0F, 2.0F).scale(0.25F), (x, y, z) -> {
            int density = 192 - (subterrous$caveFogDensity.getAsInt() * 8);
            if (subterrous$dripstoneCavesFog.getAsBoolean() && level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(Biomes.DRIPSTONE_CAVES)) {
                return new Vec3(density - 30, 0, 0);
            }
            if (subterrous$lushCavesFog.getAsBoolean() && level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(Biomes.LUSH_CAVES)) {
                return new Vec3(density + 30, 0, 0);
            }
            if (level.getBiomeManager().getNoiseBiomeAtQuart(x, y, z).is(STBiomes.REDSTONE_CAVES)) {
                return new Vec3(density - 15, 0, 0);
            }
            return new Vec3(density, 0, 0);
        }).x();
    }

    @Inject(method = "setupColor", at = @At("TAIL"))
    private static void subterrous$captureFog(Camera camera, float partialTicks, ClientLevel level, int renderDistanceChunks, float bossColorModifier, CallbackInfo ci) {
        if (subterrous$canRenderCaveFog()) {
            subterrous$fogRed = fogRed;
            subterrous$fogGreen = fogGreen;
            subterrous$fogBlue = fogBlue;
        }
    }

    @Inject(method = "setupColor", at = @At("TAIL"))
    private static void subterrous$applySkyMatch(Camera camera, float partialTicks, ClientLevel level, int renderDistanceChunks, float bossColorModifier, CallbackInfo ci) {
        if (subterrous$fogFactor > 0) {
            RenderSystem.clearColor(subterrous$fogRed, subterrous$fogGreen, subterrous$fogBlue, 1.0F);
        }
    }

    @Unique
    private static float subterrous$tickDepthFogFactor(Camera camera, ClientLevel level, float partialTick, float factor) {
        if (!subterrous$caveFogRenders.getAsBoolean()) return 0;

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return 0;

        FogType type = camera.getFluidInCamera();
        if (type == FogType.WATER && !camera.getEntity().isUnderWater()) return 0;
        else if (type != FogType.NONE) return 0;

        if (subterrous$fogFactor < 0.01f) {
            subterrous$fogFactor = 0;
        }
        if (subterrous$fogFactor > 0.99f) {
            subterrous$fogFactor = 0;
        }

        float darkness = Math.min((float) (camera.getPosition().y - level.getLevelData().getHorizonHeight(level)), 0);
        boolean isUnderground = darkness < 0;
        boolean noSkyLight = level.getBrightness(LightLayer.SKY, BlockPos.containing(minecraft.player.position())) == 0;
        boolean hasFogAffectingEffect = getPriorityFogFunction(minecraft.player, partialTick) != null;

        boolean notSpectator = true;
        if (!subterrous$spectatorCaveFog.getAsBoolean()) {
            if (level.getBlockState(camera.getBlockPosition()).isSolidRender(level, camera.getBlockPosition())) {
                notSpectator = false;
            }
        }
        boolean foggingUp = camera.getFluidInCamera() == FogType.NONE && isUnderground && level.dimension() == Level.OVERWORLD && noSkyLight && !hasFogAffectingEffect && notSpectator;
        long now = Util.getMillis();
        float difference = (now - subterrous$oFogFactor) / 1000;
        subterrous$oFogFactor = now;
        if (foggingUp) {
            return Math.clamp(Mth.lerp(difference, factor, 1), 0, 1);
        } else {
            return Math.clamp(Mth.lerp(difference, factor, 0), 0, 1);
        }
    }


}
