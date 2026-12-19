package net.hecco.subterrous.definition.entity.sparkslime;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.block.state.BlockState;

public class SparkgelExplosionDamageCalculator extends ExplosionDamageCalculator {

    private final float multiplier;

    public SparkgelExplosionDamageCalculator(float multiplier) {
        this.multiplier = multiplier;
    }

    public boolean shouldBlockExplode(Explosion explosion, BlockGetter reader, BlockPos pos, BlockState state, float power) {
        return false;
    }

    public boolean shouldDamageEntity(Explosion explosion, Entity entity) {
        return !(entity instanceof ItemEntity);
    }

    public float getKnockbackMultiplier(Entity entity) {
        return 0.5F + multiplier;
    }

    public float getEntityDamageAmount(Explosion explosion, Entity entity) {
//        float f = explosion.radius() * 2.0F;
//        Vec3 vec3 = explosion.center();
//        double d = Math.sqrt(entity.distanceToSqr(vec3)) / (double)f;
//        double e = ((double)1.0F - d) * (double)Explosion.getSeenPercent(vec3, entity);
//        return (float)((e * e + e) / (double)2.0F * (double)7.0F * (double)f + (double)1.0F);
        if (entity instanceof Sparkslime) return 0;
        if (entity instanceof ArmorStand) return 0;
        if (entity instanceof TamableAnimal tamableAnimal && tamableAnimal.getOwner() != null) return 0;
        if (!(entity instanceof LivingEntity)) return 0;
        return 2 + (explosion.radius() * 0.9f);
    }
}
