package net.hecco.subterrous.definition.entity.miasmer;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.MiasmerHeadBlock;
import net.hecco.subterrous.definition.block.RedstoneHeartBlock;
import net.hecco.subterrous.definition.entity.MineableEntity;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.large_area_effect.RedriftCloud;
import net.hecco.subterrous.definition.entity.throwing_pick.ThrowingPick;
import net.hecco.subterrous.definition.networking.c2s.MiasmerDancePayload;
import net.hecco.subterrous.registry.content.*;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class Miasmer extends Mob implements Enemy, MineableEntity {
    private static final EntityDataAccessor<Integer> DATA_REDRIFT_FUSE_SPEED = SynchedEntityData.defineId(Miasmer.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_REDRIFT_COOLDOWN = SynchedEntityData.defineId(Miasmer.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DATA_DANCE_SPEED = SynchedEntityData.defineId(Miasmer.class, EntityDataSerializers.FLOAT);
    public static final EntityDataAccessor<Integer> DATA_MINING_PROGRESS = SynchedEntityData.defineId(Miasmer.class, EntityDataSerializers.INT);

    private int fuse;
    private final int max_fuse = 8;
    private final int max_cooldown = 150;

    public final AnimationState redriftingAnimationState = new AnimationState();
    public final AnimationState dancingAnimationState = new AnimationState();
    private GlobalPos jukebox;

    private static final List<Class<? extends LivingEntity>> TARGET_LIST = List.of(Player.class, Erythmite.class);

    public Miasmer(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new ReleaseRedriftGoal(this));
        this.goalSelector.addGoal(3, new MiasmerLookAtEntityGoal(this, Player.class, 8.0F, 1.0f));
        //this.goalSelector.addGoal(4, new MiasmerLookAtEntityGoal(this, Erythmite.class, 16.0F, 1.0f));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_REDRIFT_FUSE_SPEED, -1);
        builder.define(DATA_REDRIFT_COOLDOWN, 0);
        builder.define(DATA_DANCE_SPEED, 1.0f);
        builder.define(DATA_MINING_PROGRESS, 0);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        nbt.putInt("Fuse", this.entityData.get(DATA_REDRIFT_FUSE_SPEED));
        nbt.putInt("Cooldown", this.entityData.get(DATA_REDRIFT_COOLDOWN));
        nbt.putFloat("DanceSpeed", this.entityData.get(DATA_DANCE_SPEED));
        nbt.putFloat("MiningProgress", this.entityData.get(DATA_MINING_PROGRESS));
        super.addAdditionalSaveData(nbt);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        this.entityData.set(DATA_REDRIFT_FUSE_SPEED, nbt.getInt("Fuse"));
        this.entityData.set(DATA_REDRIFT_COOLDOWN, nbt.getInt("Cooldown"));
        this.entityData.set(DATA_DANCE_SPEED, nbt.getFloat("DanceSpeed"));
        this.entityData.set(DATA_MINING_PROGRESS, nbt.getInt("MiningProgress"));
        super.readAdditionalSaveData(nbt);
    }

    @Override
    public void die(DamageSource damageSource) {
        super.die(damageSource);
        createBreakParticles(blockPosition(), false);
        this.level().broadcastEntityEvent(this, (byte)3);
        this.discard();
    }

    @Override
    public void tick() {
        super.tick();
        this.setDeltaMovement(0, Math.min(getDeltaMovement().y, 0), 0);

        if (redriftingAnimationState.getAccumulatedTime() > 3301) redriftingAnimationState.stop();
        if (redriftingAnimationState.isStarted()) {
            Vec3 dir = Vec3.directionFromRotation(0, yBodyRot).scale(32);
            if (random.nextFloat() < 0.4f) {
                level().addParticle(STParticles.REDRIFT_FLECKS.get(), getX() + dir.scale(0.5/32).x, Mth.lerp(0.15, getEyeY(), getY()), getZ() + dir.scale(0.5/32).z, dir.x + ((random.nextFloat() - 0.5) * dir.x), -0.05 + ((random.nextFloat() - 0.5) / 10), dir.z + (random.nextFloat() - 0.5) * dir.z);
            } else {
                level().addParticle(STParticles.REDRIFT_CLOUD.get(), getX() + dir.scale(0.5/32).x, Mth.lerp(0.15, getEyeY(), getY()), getZ() + dir.scale(0.5/32).z, dir.x + ((random.nextFloat() - 0.5) * dir.x), -0.05 + ((random.nextFloat() - 0.5) / 10), dir.z + (random.nextFloat() - 0.5) * dir.z);
            }
        }

        if (!this.isNoAi()) {
            if (this.isAlive()) {
                int cool = this.entityData.get(DATA_REDRIFT_COOLDOWN);
                if (cool > 0) this.entityData.set(DATA_REDRIFT_COOLDOWN, cool - 1);

                int i = this.getFuse();
                if (i > 0 && this.fuse == 0) {
                    this.gameEvent(GameEvent.PRIME_FUSE);
                }

                this.fuse += i;
                if (this.fuse < 0) this.fuse = 0;

                if (this.fuse >= this.max_fuse) {
                    this.fuse = 0;
                    this.setCooldown(max_cooldown);
                    this.doRedrift();
                }
            }

            float snapped = Math.round(getYRot() / 90f) * 90f;
            setYRot(snapped);
            yBodyRot = snapped;
            if (onGround()) {
                setPos(Math.floor(getX()) + 0.5f, getY(), Math.floor(getZ()) + 0.5f);
            }
        }
        if (level().getBlockState(blockPosition().below()).is(STBlocks.REDSTONE_HEART.get()) && level().getBlockState(blockPosition().below()).getValue(RedstoneHeartBlock.PULSING) && getCooldown() == 0) {
            this.doRedrift();
            this.setCooldown(100);
        }

        if (!level().isClientSide() && tickCount % 100 == 0) {
            Player nearestPlayer = this.level().getNearestPlayer(this, 32);
            if (nearestPlayer == null) {
                Vec3 vec = Vec3.directionFromRotation(0.0F, this.getYRot());
                if (!level().getBlockState(BlockPos.containing(getEyePosition().add(vec))).isAir()) {
                    for (Direction direction : Direction.Plane.HORIZONTAL) {
                        if (level().getBlockState(BlockPos.containing(getEyePosition()).relative(direction)).isAir()) {
                            setYRot(direction.toYRot());
                            break;
                        }
                    }
                }
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
//        Entity attacker = source.getDirectEntity();
//        if (source.is(STTags.DamageTags.MINES_MIASMERS) || (attacker instanceof Player player && player.getMainHandItem().is(ItemTags.PICKAXES))) {
//            this.entityData.set(DATA_MINING_PROGRESS, this.entityData.get(DATA_MINING_PROGRESS)+1);
//            int progress = this.entityData.get(DATA_MINING_PROGRESS);
//            createBreakParticles(blockPosition(), true);
//            if (progress > 3) {
//                this.makeSound(this.getHurtSound(null));
//                this.makeSound(this.getDeathSound());
//                if (this.level() instanceof ServerLevel level) {
//                    FallingBlockEntity.fall(level, blockPosition().above(2), STBlocks.MIASMER_HEAD.get().defaultBlockState().setValue(MiasmerHeadBlock.FACING, getDirection()));
//                    if (source.getDirectEntity() instanceof ThrowingPick pih) pih.setKilledEntity();
//
//                    if (source.getEntity() instanceof ServerPlayer serverPlayer) {
//                        STDataRegistries.CriteriaTriggers.DECAPITATE_MIASMER.get().trigger(serverPlayer);
//                    }
//                }
//                this.discard();
//            }
//        }

//        if (this.entityData.get(DATA_MINING_PROGRESS) < 3) {
//            int cool = this.entityData.get(DATA_REDRIFT_COOLDOWN);
//            if (cool == 0 && !this.isDeadOrDying()) {
//                this.fuse = 0;
//                this.setFuse(-1);
//                this.setCooldown(max_cooldown);
//                this.doRedrift();
//            }
//        }
        int cool = this.entityData.get(DATA_REDRIFT_COOLDOWN);
        if (cool == 0 && !this.isDeadOrDying()) {
            this.fuse = 0;
            this.setFuse(-1);
            this.setCooldown(max_cooldown);
            this.doRedrift();
        }

        return super.hurt(source, amount);
    }

    private void createBreakParticles(BlockPos pos, boolean head) {
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.levelEvent(2001, pos, Block.getId(STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState()));
            serverLevel.levelEvent(2001, pos.above(), Block.getId(STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState()));
            if (!head) serverLevel.levelEvent(2001, pos.above().above(), Block.getId(STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState()));
        }
    }

    @Override
    public PushReaction getPistonPushReaction() {
        return PushReaction.IGNORE;
    }

    @Override
    public boolean addEffect(MobEffectInstance effectInstance, @Nullable Entity entity) {
        if (effectInstance.getEffect().is(STEffects.RED_FEVER)) return false;
        return super.addEffect(effectInstance, entity);
    }

    public int getCooldown() {
        return this.entityData.get(DATA_REDRIFT_COOLDOWN);
    }

    public void setCooldown(int value) {
        this.entityData.set(DATA_REDRIFT_COOLDOWN, value);
    }

    public int getFuse() {
        return this.entityData.get(DATA_REDRIFT_FUSE_SPEED);
    }

    public void setFuse(int value) {
        this.entityData.set(DATA_REDRIFT_FUSE_SPEED, value);
    }

    @Override
    public void playAmbientSound() {
        if (this.getCooldown() == 0 && level().random.nextFloat() < 0.5f) {
            playSound(STSounds.MIASMER_AMBIENT.get(), 0.1f, 0.8f + random.nextFloat() / 8);
        }
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return STSounds.MIASMER_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return STSounds.MIASMER_DEATH.get();
    }

    @Override
    public void setRecordPlayingNearby(BlockPos jukebox, boolean isPartying) {
        if (isPartying) {
            dancingAnimationState.startIfStopped(this.tickCount);
        } else {
            dancingAnimationState.stop();
        }
        this.jukebox = new GlobalPos(this.level().dimension(), jukebox);
        NLServices.NETWORK.sendToServer(new MiasmerDancePayload(this.getUUID(), this.jukebox));
        super.setRecordPlayingNearby(jukebox, isPartying);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.jukebox == null || !this.jukebox.pos().closerToCenterThan(this.position(), 3.46) || !this.level().getBlockState(this.jukebox.pos()).is(Blocks.JUKEBOX)) {
            this.dancingAnimationState.stop();
            this.jukebox = null;
        }
    }

    private void doRedrift() {
        if (!this.level().isClientSide) {
            if (!this.isDeadOrDying()) {
                this.playSound(STSounds.MIASMER_RELEASE_REDRIFT.get(), 2.0F, 1.2F + (random.nextFloat()/8));

                float size = 1F;
                Vec3 pos = this.getOnPos().getCenter().add(0, 0.5F, 0);

                Vec3 spawnPos = pos.add(Vec3.directionFromRotation(0, yBodyRot).scale(1.5));
                LargeAreaEffectCloud cloud = RedriftCloud.createAtPos(this.level(), spawnPos.x, spawnPos.y+0.2, spawnPos.z);
                cloud.setOwner(this);
                cloud.setRadius(size);
                cloud.setWaitTime(8);
                cloud.setRadiusPerTick(cloud.getRadius() * 5 / (float)cloud.getDuration());
                cloud.setDuration(250);
                cloud.setParticleEndOffset(425);
                cloud.setParticle(STParticles.REDRIFT_CLOUD.get());
                cloud.setSecondaryParticle(STParticles.REDRIFT_FLECKS.get());
                cloud.setPresetVeloc(Vec3.directionFromRotation(0, yBodyRot).scale(0.04));
                cloud.addEffect(new MobEffectInstance(STEffects.RED_FEVER, 2400));
                this.level().addFreshEntity(cloud);
                List<LivingEntity> entities = level().getEntitiesOfClass(LivingEntity.class, AABB.unitCubeFromLowerCorner(this.position()).inflate(2, 1, 2));
                for (LivingEntity entity : entities) {
                    entity.addEffect(new MobEffectInstance(STEffects.RED_FEVER, 100), this);
                }
            }
            level().broadcastEntityEvent(this, (byte)67);
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 67) {
            this.redriftingAnimationState.start(this.tickCount);
        }
        super.handleEntityEvent(id);
    }

    public static AttributeSupplier.Builder createMobAttributes() {
        return LivingEntity.createLivingAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.MOVEMENT_SPEED, 0.0f)
                .add(Attributes.KNOCKBACK_RESISTANCE, 100f)
                .add(Attributes.FOLLOW_RANGE, 16.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.0F);
    }

    @Override
    protected void dropCustomDeathLoot(ServerLevel level, DamageSource damageSource, boolean recentlyHit) {
        super.dropCustomDeathLoot(level, damageSource, recentlyHit);
        Entity entity = damageSource.getEntity();
        if (entity instanceof Creeper creeper) {
            if (creeper.canDropMobsSkull()) {
                creeper.increaseDroppedSkulls();
                // Because we are SO much cooler than just dropping it :trol:
                FallingBlockEntity.fall(level, blockPosition().above(2), STBlocks.MIASMER_HEAD.get().defaultBlockState().setValue(MiasmerHeadBlock.FACING, getDirection()));
            }
        }
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        return !(entity instanceof LivingEntity living) || !living.isDeadOrDying();
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    protected BodyRotationControl createBodyControl() {
        return new MiasmerBodyRotationControl(this);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);

        if (spawnType == MobSpawnType.SPAWN_EGG && level instanceof ServerLevel serverLevel) {
            Player player = serverLevel.getNearestPlayer(this, 8.0D);
            if (player != null) {
                float snapped = Math.round((player.getYRot() + 180f) / 90f) * 90f;
                this.setYRot(snapped);
                this.setYHeadRot(snapped);
                this.yBodyRot = snapped;
            }
        } else {
            float snapped = Math.round(this.getYRot() / 90f) * 90f;
            this.setYRot(snapped);
            this.setYHeadRot(snapped);
            this.yBodyRot = snapped;
        }

        return result;
    }

    public static boolean canSpawn(EntityType<Miasmer> miasmerEntityType, ServerLevelAccessor serverLevelAccessor, MobSpawnType mobSpawnType, BlockPos pos, RandomSource randomSource) {
        return true;
    }

    @Override
    protected boolean shouldDespawnInPeaceful() {
        return true;
    }

    private float brightness = 0;

    public float vibeCheck(float v, float v1) {
        Player lookAt = level().getNearestPlayer(TargetingConditions.forNonCombat().range(8).selector((p_25531_) -> EntitySelector.notRiding(this).test(p_25531_)), this, this.getX(), this.getEyeY(), this.getZ());
        Entity lookAt2 = level().getNearestEntity(level().getEntitiesOfClass(Erythmite.class, getBoundingBox().inflate(16, 3.0F, 16), (p_148124_) -> true), TargetingConditions.forNonCombat().range(8).selector((p_25531_) -> EntitySelector.notRiding(this).test(p_25531_)), this, this.getX(), this.getEyeY(), this.getZ());
        float targetBrightness = 0f;
        float targetBrightness2 = 0f;
        if (lookAt != null && !lookAt.getInventory().getArmor(3).is(STBlocks.MIASMER_HEAD.get().asItem())) {
            targetBrightness = 1f - Math.clamp((distanceTo(lookAt) / 3f) - 1f, 0f, 1f);
        }
        if (lookAt2 != null) {
            targetBrightness2 = 1f - Math.clamp((distanceTo(lookAt2) / 3f) - 1f, 0f, 1f);
        }
        if (redriftingAnimationState.isStarted()) targetBrightness = 1.0f;
        brightness = Mth.lerp(0.01f, brightness, dancingAnimationState.isStarted() ? 1 : Math.max(targetBrightness, targetBrightness2));
        return brightness;
    }

    public void handleDancePacket(MiasmerDancePayload payload) {
        this.jukebox = payload.jukeboxPos();
        if (level().getBlockEntity(jukebox.pos()) instanceof JukeboxBlockEntity entity) {
            if (entity.getTheItem().is(STTags.ItemTags.MIASMER_DISCS)) {
                if (entity.getTheItem().is(STItems.MUSIC_DISC_CHALCOGEN.get())) {
                    this.entityData.set(DATA_DANCE_SPEED, 1.16666666666667f);
                }
                if (entity.getTheItem().is(STItems.MUSIC_DISC_JELJAMSTRA.get())) {
                    this.entityData.set(DATA_DANCE_SPEED, 1.2679f);
                }
                if (entity.getTheItem().is(STItems.MUSIC_DISC_KRYSTELLE.get())) {
                    this.entityData.set(DATA_DANCE_SPEED, 1.6833333333333f);
                }
            } else {
                this.entityData.set(DATA_DANCE_SPEED, 0.0f);
            }
        }
    }

    public float getDanceSpeed() {
        return this.entityData.get(DATA_DANCE_SPEED);
    }

    public boolean isShiny() { return this.getName().getString().equalsIgnoreCase("shiny"); }

    @Override
    public float getHardness() {
        return 20;
    }

    @Override
    public boolean canBeMined(Player player, ItemStack stack) {
        return MineableEntity.super.canBeMined(player, stack) && stack.is(ItemTags.PICKAXES);
    }

    @Override
    public BlockState getClosestBlockState() {
        return this.isShiny() ? Blocks.AMETHYST_BLOCK.defaultBlockState() : STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState();
    }

    @Override
    public void onMined(ServerPlayer player, ItemStack stack) {
        this.makeSound(this.getHurtSound(null));
        this.makeSound(this.getDeathSound());
        this.makeSound(this.getMineSound());
        if (this.level() instanceof ServerLevel level) {
            FallingBlockEntity.fall(level, blockPosition().above(2), STBlocks.MIASMER_HEAD.get().defaultBlockState().setValue(MiasmerHeadBlock.FACING, getDirection()));
            createBreakParticles(blockPosition(), true);
            STDataRegistries.CriteriaTriggers.DECAPITATE_MIASMER.get().trigger(player);
        }
        this.discard();
    }

    @Override
    public SoundEvent getMiningProgressSound() {
        return this.isShiny() ? SoundEvents.AMETHYST_BLOCK_HIT : STSounds.REDSTONE_CRYSTAL_HIT.get();
    }

    @Override
    public SoundEvent getMineSound() {
        return this.isShiny() ? SoundEvents.AMETHYST_BLOCK_BREAK : STSounds.REDSTONE_CRYSTAL_BREAK.get();
    }

    static class MiasmerBodyRotationControl extends BodyRotationControl {
        public MiasmerBodyRotationControl(Mob mob) {
            super(mob);
        }

        public void clientTick() {
        }
    }
}
