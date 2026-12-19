package net.hecco.subterrous.mixin.redrift;

import com.mojang.authlib.GameProfile;
import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerSpinningEffectMixin extends AbstractClientPlayer {
    @Shadow
    public float spinningEffectIntensity;

    @Shadow public float oSpinningEffectIntensity;
    @Unique
    private float subterrous$redriftEffectIntensity = 0.0f;

    public LocalPlayerSpinningEffectMixin(ClientLevel clientLevel, GameProfile gameProfile) {
        super(clientLevel, gameProfile);
    }

    @Inject(method = "aiStep", at = @At(value = "TAIL"))
    private void subterrous$redriftedScreenEffect(CallbackInfo ci) {
        if (!Minecraft.getInstance().player.hasEffect(MobEffects.CONFUSION) && Minecraft.getInstance().player.hasEffect(STEffects.RED_FEVER)) {
            subterrous$redriftEffectIntensity = Mth.clamp(subterrous$redriftEffectIntensity + (Minecraft.getInstance().player.getEffect(STEffects.RED_FEVER).endsWithin(60) ? -0.01f : 0.001f), 0.0f, 0.5f);
            spinningEffectIntensity = subterrous$redriftEffectIntensity;
        }
    }

    @Inject(method = "removeEffectNoUpdate", at = @At("HEAD"))
    private void subterrous$removeEffectNoUpdate(Holder<MobEffect> effect, CallbackInfoReturnable<MobEffectInstance> cir) {
        if (effect.is(STEffects.RED_FEVER)) {
            this.oSpinningEffectIntensity = 0.0F;
            this.spinningEffectIntensity = 0.0F;
            subterrous$redriftEffectIntensity = 0.0f;
        }
    }



    @Inject(method = "tickDeath", at = @At("TAIL"))
    private void subterrous$removePortalOverlay(CallbackInfo ci) {
        if (this.deathTime == 20) { //mojang mojang mojang.....FIX YOUR GAME!
            this.oSpinningEffectIntensity = 0.0F;
            this.spinningEffectIntensity = 0.0F;
            subterrous$redriftEffectIntensity = 0.0f;
        }
    }
}
