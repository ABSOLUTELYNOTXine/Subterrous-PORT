package net.hecco.subterrous.definition.entity.sparkgel_arrow;

import net.hecco.subterrous.definition.entity.sparkslime.SparkgelExplosionDamageCalculator;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class SparkgelArrow extends AbstractArrow {
    public SparkgelArrow(Level level, LivingEntity owner, ItemStack pickupItemStack, ItemStack firedFromWeapon) {
        super(STEntities.SPARKGEL_ARROW.get(), owner, level, pickupItemStack, firedFromWeapon);
    }

    public SparkgelArrow(EntityType<SparkgelArrow> type, Level level) {
        super(STEntities.SPARKGEL_ARROW.get(), level);
    }

    public SparkgelArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(STEntities.SPARKGEL_ARROW.get(), x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    public ItemStack getDefaultPickupItem() {
        return Items.ARROW.getDefaultInstance();
    }

    @Override
    public void onHitEntity(EntityHitResult result) {
        explode(result.getLocation());
        discard();
        super.onHitEntity(result);
    }

    @Override
    public void onHitBlock(BlockHitResult result) {
        if (!level().isClientSide) {
            explode(result.getLocation());

            Arrow arrow = new Arrow(EntityType.ARROW, level());
            arrow.setOwner(getOwner());
            arrow.setPos(getX(), getY(), getZ());
            arrow.setYRot(getYRot());
            arrow.setXRot(getXRot());
            arrow.setDeltaMovement(getDeltaMovement());
            arrow.pickup = this.pickup;
            arrow.setCritArrow(this.isCritArrow());
            arrow.setBaseDamage(this.getBaseDamage());
            level().addFreshEntity(arrow);

            this.discard();
        }
        super.onHitBlock(result);
    }

    private void explode(Vec3 pos) { //probably temporary particle cuz idk what it's meant to have
        this.level().explode(this,
                null,
                new SparkgelExplosionDamageCalculator((float) this.getDeltaMovement().length()/8),
                pos.x(),
                pos.y(),
                pos.z(),
                1.6F,
                false,
                Level.ExplosionInteraction.BLOCK,
                STParticles.SPARK_EXPLOSION.get(), STParticles.SPARK_EXPLOSION_EMITTER.get(), BuiltInRegistries.SOUND_EVENT.wrapAsHolder(STSounds.SPARKGEL_EXPLOSION.get()));
    }
}
