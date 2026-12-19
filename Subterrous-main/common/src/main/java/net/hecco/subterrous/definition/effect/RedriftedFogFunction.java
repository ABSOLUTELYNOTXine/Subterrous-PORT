package net.hecco.subterrous.definition.effect;

import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class RedriftedFogFunction implements FogRenderer.MobEffectFogFunction {
    public @NotNull Holder<MobEffect> getMobEffect() {
        return STEffects.RED_FEVER;
    }

    public void setupFog(FogRenderer.FogData fogData, LivingEntity entity, MobEffectInstance effect, float farPlaneDistance, float partialTick) {
        float eased = effect.getBlendFactor(entity, partialTick);

        float f = Mth.lerp(1.0F - (1.0F - eased) * (1.0F - eased), farPlaneDistance, 200 / (Mth.clamp((effect.getAmplifier() * 4) + 4, 8, 64)));
        fogData.start = Mth.lerp(1.0F - (1.0F - eased) * (1.0F - eased), farPlaneDistance - Mth.clamp(farPlaneDistance / 10.0F, 4.0F, 64.0F), 0.0f);
        fogData.end = f;
    }

    public float getModifiedVoidDarkness(LivingEntity p_234189_, MobEffectInstance p_234190_, float p_234191_, float p_234192_) {
        return 1.0F - p_234190_.getBlendFactor(p_234189_, p_234192_);
    }
}