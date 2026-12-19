package net.hecco.subterrous.definition.entity.throwing_pick;

import net.hecco.subterrous.definition.trigger.ThrowingPickTrigger;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public class ThrowingPick extends AbstractArrow implements ItemSupplier {

    public Direction blockSide = null;
    public float embeddedRotOffset = 0;
    private boolean killedEntity = false;

    private static final EntityDataAccessor<Boolean> ID_FOIL = SynchedEntityData.defineId(ThrowingPick.class, EntityDataSerializers.BOOLEAN);

    private final ItemStack itemStack;

    public ThrowingPick(EntityType<? extends AbstractArrow> entityType, double x, double y, double z, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(entityType, x, y, z, level, pickupItemStack, firedFromWeapon);
        this.entityData.set(ID_FOIL, pickupItemStack.hasFoil());
        this.itemStack = pickupItemStack;
        this.setBaseDamage(0.5);
    }

    public ThrowingPick(EntityType<? extends AbstractArrow> entityType, LivingEntity owner, Level level, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(entityType, owner, level, pickupItemStack, firedFromWeapon);
        this.entityData.set(ID_FOIL, pickupItemStack.hasFoil());
        this.itemStack = pickupItemStack;
        this.setBaseDamage(0.5);
    }

    public ThrowingPick(EntityType<ThrowingPick> entityType, Level level) {
        super(entityType, level);
        this.itemStack = null;
        this.setBaseDamage(0.5);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ID_FOIL, false);
    }

    public int removeDelay = -1;

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        blockSide = result.getDirection();
        embeddedRotOffset = random.nextFloat()*45;
        this.shakeTime = 24;
        boolean minedBlock = false;
        boolean shouldBeInGround = true;
        BlockPos blockPos = result.getBlockPos();
        if (level() instanceof ServerLevel level) {
            Vec3 particlePos = result.getLocation();
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(blockPos)), particlePos.x, particlePos.y, particlePos.z, 10, 0.1, 0.1, 0.1, 0.5);
        }
        BlockState blockState = level().getBlockState(blockPos);
        if (getOwner() instanceof Player player) {
            if (((ThrowingPickValuesAccessor)player).getThrowingPickPos().isPresent()) {
            }
            if (((ThrowingPickValuesAccessor)player).getThrowingPickPos().isPresent() && ((ThrowingPickValuesAccessor) player).getThrowingPickPos().get().pos().equals(blockPos)) {
            } else {
                ((ThrowingPickValuesAccessor)player).setThrowingPickPos(Optional.of(GlobalPos.of(level().dimension(), blockPos)));
                ((ThrowingPickValuesAccessor)player).setThrowingPickProgress(0);
            }
            float mineSpeed = blockState.getDestroySpeed(level(), blockPos);
            if (mineSpeed >= 0) {
                double hardness = (Math.pow(mineSpeed, 1.6)) / 5 + 1.35f;
                double prevprogress = ((ThrowingPickValuesAccessor) player).getThrowingPickProgress() == 0 ? 0 : (((ThrowingPickValuesAccessor) player).getThrowingPickProgress() * hardness) / 10;
                double newProgress = (prevprogress + 1);
                if (this.getOwner() != null && this.getOwner().isUnderWater()) {
                    newProgress -= 0.5;
                }
                double progress = (newProgress / hardness) * 10;
                ((ThrowingPickValuesAccessor) player).setThrowingPickProgress((float) Math.clamp(progress, 0, 9.4));
                if (progress >= 10 || mineSpeed == 0) {
                    if (!level().isClientSide()) {
                        if (this.getOwner() instanceof ServerPlayer player1) {
                            STDataRegistries.CriteriaTriggers.THROWING_PICK.get().trigger(player1, blockPos, this.killedEntity, true, this.distanceTo(player1),
                                    this.getY() > player1.getY() &&
                                           Math.abs(this.getX() - player1.getX()) < 5 &&
                                           Math.abs(this.getZ() - player1.getZ()) < 5
                                    );
                            minedBlock = true;
                        }

                        level().destroyBlock(blockPos,
                                false, getOwner());
                        blockState.getBlock().playerDestroy(level(), player, blockPos, blockState, level().getBlockEntity(blockPos), Items.IRON_PICKAXE.getDefaultInstance());
                    }
                    level().destroyBlockProgress(player.getId(), blockPos, -1);
                    ((ThrowingPickValuesAccessor) player).setThrowingPickPos(Optional.empty());
                    ((ThrowingPickValuesAccessor) player).setThrowingPickProgress(0);
                    shouldBeInGround = false;
                    removeDelay = 3;
                } else {
                    removeDelay = (Services.CONFIG.getIntConfigValue("throwingPickMaxTimeInBlock")*20)+1;
                }
            } else {
                removeDelay = 3;
            }
        }
        this.playSound(blockState.getSoundType().getHitSound(), 1.0F, 0.6f);
        if (!minedBlock && this.getOwner() instanceof ServerPlayer player1) {
            STDataRegistries.CriteriaTriggers.THROWING_PICK.get().trigger(player1, blockPos, this.killedEntity, false, this.distanceTo(player1),
                    this.getY() > player1.getY() &&
                            Math.abs(this.getX() - player1.getX()) < 5 &&
                            Math.abs(this.getZ() - player1.getZ()) < 5
            );
        }
        super.onHitBlock(result);
        inGround = shouldBeInGround;
    }

    @Override
    protected boolean tryPickup(@NotNull Player player) {
        if (Services.CONFIG.getBoolConfigValue("throwingPickDirectPickup")) {
            return super.tryPickup(player) || this.isNoPhysics() && this.ownedBy(player) && player.getInventory().add(this.getPickupItem());
        }
        return false;
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        Entity entity = result.getEntity();
        float f = (float)this.getDeltaMovement().length();
        double d0 = this.getBaseDamage();
        Entity entity1 = this.getOwner();
        DamageSource damagesource = new DamageSource(
                level().registryAccess()
                        .registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(STDataRegistries.DamageTypes.THROWING_PICK), this, entity1);

        int j = Mth.ceil(Mth.clamp((double)f * d0, 0.0F, Integer.MAX_VALUE));


        ResourceLocation entityId = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        if (entityId.equals(ResourceLocation.fromNamespaceAndPath(STCompat.CAVERNS_AND_CHASMS_MOD_ID, "deeper")) || entityId.equals(ResourceLocation.fromNamespaceAndPath(STCompat.CAVERNS_AND_CHASMS_MOD_ID, "evendeeper"))) {
            j = j * 3;
        }

        if (this.isCritArrow()) {
            long k = this.random.nextInt(j / 2 + 2);
            j = (int)Math.min(k + (long)j, 2147483647L);
        }

        if (entity1 instanceof LivingEntity livingentity1) {
            livingentity1.setLastHurtMob(entity);
        }

        boolean flag = entity.getType() == EntityType.ENDERMAN;
        int i = entity.getRemainingFireTicks();
        if (this.isOnFire() && !flag) {
            entity.igniteForSeconds(5.0F);
        }

        if (entity.getType() == EntityType.ALLAY) {
            return;
        }

        if (this.getOwner() instanceof ServerPlayer player1) {
            STDataRegistries.CriteriaTriggers.THROWING_PICK.get().trigger(player1, BlockPos.containing(entity.getX(), entity.getY(), entity.getZ()), true, false, this.distanceTo(player1),
                    this.getY() > player1.getY() &&
                            Math.abs(this.getX() - player1.getX()) < 5 &&
                            Math.abs(this.getZ() - player1.getZ()) < 5
            );
        }

        if (entity.hurt(damagesource, (float)j)) {
            if (flag) {
                return;
            }

            if (entity instanceof LivingEntity livingentity) {
                if (livingentity.isDeadOrDying()) {
                    this.killedEntity = true;
                }

                this.doKnockback(livingentity, damagesource);

                this.doPostHurtEffects(livingentity);

                float f1 = 170.0F + random.nextFloat() * 20.0F;
                this.setDeltaMovement(this.getDeltaMovement().scale(-0.01F));
                this.setYRot(this.getYRot() + f1);
                this.yRotO += f1;
                this.hasImpulse = true;
            }

            this.playSound(this.getHitGroundSoundEvent(), 1.0F, 0.9f + (random.nextFloat()/3));
        } else {
            entity.setRemainingFireTicks(i);
            float f1 = 170.0F + random.nextFloat() * 20.0F;
            this.setDeltaMovement(this.getDeltaMovement().scale(-0.01F));
            this.setYRot(this.getYRot() + f1);
            this.yRotO += f1;
            this.hasImpulse = true;
            this.setDeltaMovement(this.getDeltaMovement().scale(0.2));
            if (!this.level().isClientSide && this.getDeltaMovement().lengthSqr() < 1.0E-7) {
                if (this.pickup == AbstractArrow.Pickup.ALLOWED) {
                    this.spawnAtLocation(this.getPickupItem(), 0.1F);
                }

                this.discard();
            }
        }

    }

    @Override
    protected @NotNull SoundEvent getDefaultHitGroundSoundEvent() {
        return STSounds.THROWING_PICK_HIT.get();
    }

    @Override
    public boolean canCollideWith(@NotNull Entity entity) {
        if (entity.getType() == EntityType.ALLAY) {
            return false;
        }
        return super.canCollideWith(entity);
    }

    public boolean isInGround() {
        return this.inGround;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (blockSide != null) {
            tag.putInt("BlockSide", blockSide.ordinal());
        }
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("BlockSide")) {
            this.blockSide = Direction.values()[tag.getInt("BlockSide")];
        }
    }

    public Optional<Direction> getBlockSide() {
        return Optional.ofNullable(this.blockSide);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().random.nextFloat() < Services.CONFIG.getIntConfigValue("throwingPickBreakChance")/100f && (removeDelay > 0 && !inGround)) {
            if (level() instanceof ServerLevel level) {
                level.sendParticles(new ItemParticleOption(ParticleTypes.ITEM, this.getItem()), position().x, position().y, position().z, 10, 0.1, 0.1, 0.1, 0.1);
            }
            level().playSound(null, position().x, position().y, position().z, STSounds.THROWING_PICK_BREAK.get(), SoundSource.NEUTRAL, 0.9f, Mth.lerp(level().random.nextFloat(), 0.8f, 1.2f));
            this.remove(RemovalReason.DISCARDED);
        } else if (removeDelay == 0 || (removeDelay > 0 && !inGround)) {
            float x = 0;
            float y = 0;
            float z = 0;
            if (blockSide != null) {
                if (blockSide == Direction.EAST) {
                    x = 0.5f;
                } else if (blockSide == Direction.WEST) {
                    x = -0.5f;
                } else {
                    switch (blockSide) {
                        case UP -> y = 0.5f;
                        case DOWN -> y = -0.5f;
                        case NORTH -> z = -0.5f;
                        case SOUTH -> z = 0.5f;
                    }
                }
            }
            if (!this.level().isClientSide) {
                ItemEntity itementity = new ItemEntity(this.level(), this.getX()+x, this.getY()+y, this.getZ()+z, getItem(), x/8, 0.1+y/6, z/8);
                itementity.setDefaultPickUpDelay();
                this.level().addFreshEntity(itementity);
            }
            this.remove(RemovalReason.DISCARDED);
        }
        if (removeDelay > 0) {
            removeDelay--;
        }
        if (this.shakeTime > 0) {
            --this.shakeTime;
        }
    }

    public boolean isFoil() {
        return this.entityData.get(ID_FOIL);
    }

    public void setKilledEntity() {
        this.killedEntity = true;
    }

    public ItemStack getItem() {
       if (itemStack != null) {
           return itemStack;
       }
       return getDefaultPickupItem();
    }

    @Override
    protected @NotNull ItemStack getDefaultPickupItem() {
        return STItems.THROWING_PICK.get().getDefaultInstance();
    }
}
