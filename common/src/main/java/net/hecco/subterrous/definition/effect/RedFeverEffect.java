package net.hecco.subterrous.definition.effect;

import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

public class RedFeverEffect extends MobEffect {
    public RedFeverEffect(MobEffectCategory category) {
        super(category, 0xce2e11);
    }

    @Override
    public @NotNull ParticleOptions createParticleOptions(MobEffectInstance effect) {
        return STParticles.TINTED_REDSTONE_GLEAM.get();
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (livingEntity.getHealth() > 1.0F) {
            livingEntity.hurt(new DamageSource(livingEntity.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(STDataRegistries.DamageTypes.REDRIFT)), Math.min(2.0F + amplifier, livingEntity.getHealth()-1.0f));
        }
        return super.applyEffectTick(livingEntity, amplifier);
    }

    public static void sparkArc(ServerLevel level, LivingEntity livingEntity, BlockPos pos) {
        for (int i = 0; i < 20; i++) {
            float random1 = level.random.nextFloat();
            double posX = Mth.lerp(random1, livingEntity.position().x, pos.getX());
            double posY = livingEntity.position().y + 0.5f + random1 * (pos.getY() - livingEntity.position().y) + 0.8 * (4 * random1 * (1 - random1));
            double posZ = livingEntity.position().z + 0.5f + (random1 * (pos.getZ() - livingEntity.position().z));

            posX += Math.sin(random1 * Math.PI * 4) * 0.1;
            posY += Math.cos(random1 * Math.PI * 4) * 0.2;
            posZ += Math.sin(random1 * Math.PI * 4) * 0.1;
            level.sendParticles(STParticles.REDSTONE_SPARK.get(), posX, posY, posZ, 1, 0, 0, 0, 0);
        }
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 60 == 0;
    }
}
