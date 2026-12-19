package net.hecco.subterrous.definition.entity.erythmite;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.RedstoneCrustBlock;
import net.hecco.subterrous.definition.entity.RedstoneHeartConductive;
import net.hecco.subterrous.definition.entity.erythmite.goal.*;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class Erythmite extends Animal implements RedstoneHeartConductive, Shearable {
    private static final EntityDataAccessor<Integer> DATA_POWER = SynchedEntityData.defineId(Erythmite.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_EMITTING_SIGNAL = SynchedEntityData.defineId(Erythmite.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Integer> DATA_EMITTING_TIMER = SynchedEntityData.defineId(Erythmite.class, EntityDataSerializers.INT);
    public static final EntityDataAccessor<Integer> DATA_SIGNAL_COOLDOWN = SynchedEntityData.defineId(Erythmite.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> HAS_EGG = SynchedEntityData.defineId(Erythmite .class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> LAYING_EGG = SynchedEntityData.defineId(Erythmite.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Boolean> HAS_ANTENNAE = SynchedEntityData.defineId(Erythmite .class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Integer> DATA_ANTENNAE_TIMER = SynchedEntityData.defineId(Erythmite.class, EntityDataSerializers.INT);
    public static final AttributeModifier ENERVATED_SLOW_ATTRIBUTE_MODIFIER = new AttributeModifier(Subterrous.id("underpowered"), -0.25, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);

    public final AnimationState glowingAntennaeAnimationState = new AnimationState();
    public final AnimationState danceAnimationState = new AnimationState();
    private BlockPos jukebox;

    public Erythmite(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    public boolean isFood(ItemStack stack) {
        return stack.is(Items.REDSTONE);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicAndAlertGoal(this, 2));
        this.goalSelector.addGoal(2, new ErythmiteBreedGoal(this, 1.2F));
        this.goalSelector.addGoal(2, new ErythmiteLayEggGoal(this, 1.0F));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.1, (stack) -> stack.is(Items.REDSTONE), false));
        this.goalSelector.addGoal(4, new ErythmiteMoveToRedstoneGoal(this, 1.2F));
        this.goalSelector.addGoal(6, new ErythmiteRandomStrollGoal(this, 1.0));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 5.0F));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Erythmite.class, 5.0F));
        this.goalSelector.addGoal(9, new RandomLookAroundGoal(this));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_EMITTING_SIGNAL, false)
                .define(DATA_EMITTING_TIMER, 0)
                .define(DATA_SIGNAL_COOLDOWN, 0)
                .define(DATA_POWER, 1600)
                .define(HAS_EGG, false)
                .define(LAYING_EGG, false)
                .define(HAS_ANTENNAE, true)
                .define(DATA_ANTENNAE_TIMER, 0)
        ;
    }

    public static AttributeSupplier.Builder createMobAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 10.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.2F)
                .add(Attributes.STEP_HEIGHT, 1.2F);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag nbt) {
        nbt.putInt("SignalCooldown", this.entityData.get(DATA_SIGNAL_COOLDOWN));
        nbt.putInt("EmittingTimer", this.entityData.get(DATA_EMITTING_TIMER));
        nbt.putBoolean("EmittingSignal", this.entityData.get(DATA_EMITTING_SIGNAL));
        nbt.putInt("Power", this.entityData.get(DATA_POWER));
        nbt.putBoolean("HasEgg", this.hasEgg());
        nbt.putBoolean("HasAntennae", this.hasAntennae());
        nbt.putInt("AntennaeTimer", this.entityData.get(DATA_ANTENNAE_TIMER));
        super.addAdditionalSaveData(nbt);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag nbt) {
        this.entityData.set(DATA_SIGNAL_COOLDOWN, nbt.getInt("SignalCooldown"));
        this.entityData.set(DATA_EMITTING_TIMER, nbt.getInt("EmittingTimer"));
        this.entityData.set(DATA_EMITTING_SIGNAL, nbt.getBoolean("EmittingSignal"));
        this.entityData.set(DATA_POWER, nbt.getInt("Power"));
        this.setHasEgg(nbt.getBoolean("HasEgg"));
        this.setHasAntennae(nbt.getBoolean("HasAntennae"));
        this.entityData.set(DATA_ANTENNAE_TIMER, nbt.getInt("AntennaeTimer"));
        super.readAdditionalSaveData(nbt);
    }

    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        if (this.isFood(itemstack)) {
            if (!this.level().isClientSide && this.getPower() < this.getMaxPower() - 400) {
                setPower(getPower() + 800);
                this.usePlayerItem(player, hand, itemstack);
                return InteractionResult.SUCCESS;
            }
        }

        if (itemstack.is(Items.SHEARS) && readyForShearing()) {
            shear(SoundSource.PLAYERS);
            this.gameEvent(GameEvent.SHEAR, player);
            if (!this.level().isClientSide) {
                itemstack.hurtAndBreak(1, player, getSlotForHand(hand));
            }
            return InteractionResult.sidedSuccess(this.level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void shear(SoundSource soundSource) {
        this.level().playSound(null, this, STSounds.ERYTHMITE_SHEAR.get(), soundSource, 1.0F, 1.0F);
        popResource(STDataRegistries.LootKeys.ERYTHMITE_SHEARING, level(), position());

        AttributeModifier shearedHealth = new AttributeModifier(Subterrous.id("sheared_health"), -0.5, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);

        if (getAttributes().hasAttribute(Attributes.MAX_HEALTH) && !this.getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(shearedHealth.id())) {
            getAttribute(Attributes.MAX_HEALTH).addTransientModifier(shearedHealth);

            if (getHealth() > getMaxHealth()) {
                setHealth(getMaxHealth());
            }
        }
        hurt(new DamageSource(this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                .getHolderOrThrow(STDataRegistries.DamageTypes.ERYTHMITE_SHEAR)), (getMaxHealth() / 2));

        setEarTimer(12000);
        setHasAntennae(false);
    }

    protected void popResource(ResourceKey<LootTable> table, Level level, Vec3 pos) {
        if (level instanceof ServerLevel server) {
            LootTable lootTable = level.getServer().reloadableRegistries().getLootTable(table);
            LootParams lootContextParameterSet = new LootParams.Builder(server)
                    .withParameter(LootContextParams.ORIGIN, pos)
                    .create(LootContextParamSets.CHEST);

            List<ItemStack> list = lootTable.getRandomItems(lootContextParameterSet);
            for (ItemStack itemStack : list) {
                spawnAtLocation(itemStack, getBbHeight());
            }
        }
    }

    @Override
    public boolean readyForShearing() {
        return !this.isBaby() && this.hasAntennae() && this.isAlive();
    }

    public boolean isEmittingSignal() {
        return this.entityData.get(DATA_EMITTING_SIGNAL);
    }

    public void setEmittingSignal(boolean i) {
        this.entityData.set(DATA_EMITTING_SIGNAL, i);
    }

    public int getSignalCooldown() {
        return this.entityData.get(DATA_SIGNAL_COOLDOWN);
    }

    public void setSignalCooldown(int i) {
        this.entityData.set(DATA_SIGNAL_COOLDOWN, i);
    }

    public int getEmittingTimer() {
        return this.entityData.get(DATA_EMITTING_TIMER);
    }

    public void setEmittingTimer(int i) {
        this.entityData.set(DATA_EMITTING_TIMER, i);
    }

    public int getEarTimer() {
        return this.entityData.get(DATA_ANTENNAE_TIMER);
    }

    public void setEarTimer(int i) {
        this.entityData.set(DATA_ANTENNAE_TIMER, i);
    }

    public int getPower() {
        return this.entityData.get(DATA_POWER);
    }

    public int getMaxPower() {
        return 1600;
    }

    public void setPower(int i) {
        this.entityData.set(DATA_POWER, Math.clamp(i, 0, 1600));
    }

    public boolean isEnervated() {
        return getPower() < 200;
    }

    public boolean hasEgg() {
        return this.entityData.get(HAS_EGG);
    }

    public void setLayingEgg(boolean isLayingEgg) {
        this.entityData.set(LAYING_EGG, isLayingEgg);
    }

    public void setHasEgg(boolean hasEgg) {
        this.entityData.set(HAS_EGG, hasEgg);
    }

    public boolean hasAntennae() {
        return this.entityData.get(HAS_ANTENNAE);
    }

    public void setHasAntennae(boolean hasAntennae) {
        this.entityData.set(HAS_ANTENNAE, hasAntennae);
    }

    @Override
    public boolean canMate(Animal otherAnimal) {
        if (otherAnimal instanceof Erythmite otherErythmite) {
            return super.canMate(otherAnimal) && !hasEgg() && !hasFriendName() && !otherErythmite.hasFriendName();
        }
        else return false;
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel level, Animal mate) {

    }

    @Override
    public boolean canBeLeashed() {
        return true;
    }

    public boolean hasFriendName() { //prevents attempting to breed, fall in love, or lay eggs if they have any of these names
        String entityName = this.getName().getString();
        return
                entityName.equalsIgnoreCase("yirmiri") ||
                        entityName.equalsIgnoreCase("thehecco") ||
                        entityName.equalsIgnoreCase("pancakes") ||
                        entityName.equalsIgnoreCase("_artyrian") ||
                        entityName.equalsIgnoreCase("dri")
                ;
    }

    int underpoweredDamageTimer = 0;

    public float powerLerp = 1600;
    public float oPowerLerp = 1600;

    @Override
    public void tick() {
        if (level().isClientSide()) {
            if (isEmittingSignal()) {
                glowingAntennaeAnimationState.startIfStopped(this.tickCount);
            } else {
                glowingAntennaeAnimationState.stop();
            }
        }
        oPowerLerp = powerLerp;
        powerLerp = (float) Mth.lerp(0.3, powerLerp, getPower());

        if (isEnervated()) {
            if (getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED) && !this.getAttribute(Attributes.MOVEMENT_SPEED).hasModifier(ENERVATED_SLOW_ATTRIBUTE_MODIFIER.id())) {
                this.getAttribute(Attributes.MOVEMENT_SPEED).addTransientModifier(ENERVATED_SLOW_ATTRIBUTE_MODIFIER);
            }
            if (underpoweredDamageTimer > 0) {
                underpoweredDamageTimer --;
            }
            if (underpoweredDamageTimer == 0) {
                this.hurt(this.damageSources().starve(), 2);
                underpoweredDamageTimer = random.nextIntBetweenInclusive(30, 50);
            }
        } else if (getAttributes().hasAttribute(Attributes.MOVEMENT_SPEED)) {
            this.getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(ENERVATED_SLOW_ATTRIBUTE_MODIFIER);
        }

        if (level() instanceof ServerLevel level && level.random.nextFloat() < 0.2f && hasAntennae() && isEmittingSignal()) {
            Vec3 facingVec = Vec3.directionFromRotation(0, this.getYRot());
            Vec3 right = new Vec3(-facingVec.z, 0, facingVec.x);
            float yOffset = 0.6f;
            if (isBaby()) {
                yOffset = 0.2f;
            }
            float xOffset = 0.2f;
            if (isBaby()) {
                xOffset = 0.15f;
            }

            Vec3 posRight = position().add(facingVec.scale(0.5f)).add(right.scale(xOffset));
            Vec3 posLeft = position().add(facingVec.scale(0.5f)).add(right.scale(-xOffset));
            level.sendParticles(STParticles.REDSTONE_GLEAM.get(), posRight.x, posRight.y + yOffset, posRight.z, 1, 0.1f, 0.1f, 0.1f, 0.01f);
            level.sendParticles(STParticles.REDSTONE_GLEAM.get(), posLeft.x, posLeft.y + yOffset, posLeft.z, 1, 0.1f, 0.1f, 0.1f, 0.01f);
        }

        super.tick();
    }

    @Override
    public void spawnAnim() {
        if (this.level().isClientSide) {
            for(int i = 0; i < 20; ++i) {
                double x = this.random.nextGaussian() * 0.02D;
                double y = this.random.nextGaussian() * 0.02D;
                double z = this.random.nextGaussian() * 0.02D;
                this.level().addParticle(STParticles.REDSTONE_GLEAM.get(),
                        this.getX(1.0F) - x * (double) 10.0F,
                        this.getRandomY() - y * (double) 10.0F,
                        this.getRandomZ(1.0F) - z * (double) 10.0F, x, y, z);
            }
        } else {
            this.level().broadcastEntityEvent(this, (byte) 20);
        }
    }

    @Override
    public void aiStep() {
        if (this.jukebox == null || !this.jukebox.closerToCenterThan(this.position(), 3.46) || !this.level().getBlockState(this.jukebox).is(Blocks.JUKEBOX)) {
            this.danceAnimationState.stop();
            this.jukebox = null;
        }
        if (!this.isNoAi()) {
            if (getEmittingTimer() > 0) {
                setEmittingTimer(getEmittingTimer() - 1);
            }
            if (isEmittingSignal() && getEmittingTimer() <= 0) {
                setEmittingSignal(false);
                setSignalCooldown(40);
            }
            if (getSignalCooldown() > 0) {
                setSignalCooldown(getSignalCooldown() - 1);
            }
            if (getEarTimer() > 0) {
                setEarTimer(getEarTimer() - 1);
            }
            this.tickPower();
        }
        super.aiStep();
    }

    private void tickPower() {
        if (level().getBlockState(blockPosition().below()).is(STTags.BlockTags.ERYTHMITES_BASK_ON)) {
            if (!(level().getBlockState(blockPosition().below()).getBlock() instanceof RedstoneCrustBlock) || level().getBlockState(blockPosition().below()).getValue(RedstoneCrustBlock.FACE) == Direction.UP) {
                setPower(getPower() + 10);
            }
        } else {
            if (getPower() > 0) {
                setPower(getPower() - 1);
                if (isInWaterRainOrBubble()) {
                    setPower(getPower() - 7);
                }
            }
        }
    }

    @Override
    public void setRecordPlayingNearby(BlockPos jukebox, boolean partyBUGGGGGGGG) {
        if (partyBUGGGGGGGG) {
            danceAnimationState.startIfStopped(this.tickCount);
        } else {
            danceAnimationState.stop();
        }
        this.jukebox = jukebox;
        super.setRecordPlayingNearby(jukebox, partyBUGGGGGGGG);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        Entity entity = source.getEntity();
        if (entity != null) {
            if (entity instanceof LivingEntity) {
                if (!source.is(DamageTypeTags.NO_ANGER) && (!source.is(DamageTypes.WIND_CHARGE) || !this.getType().is(EntityTypeTags.NO_ANGER_FROM_WIND_CHARGE))) {
                    setEmittingSignal(true);
                }
            }
        }
        return super.hurt(source, amount);
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader level) {
        return level.getBlockState(pos.below()).is(STTags.BlockTags.ERYTHMITES_BASK_ON) ? 100.0f : super.getWalkTargetValue(pos, level);
    }

    @Override
    public void playAmbientSound() {
        playSound(STSounds.ERYTHMITE_AMBIENT.get(), 1.0f - (isBaby() ? 0.5f : 0), 0.8f + random.nextFloat()/4 + (isBaby() ? 0.5f : 0));
    }

    @Override
    protected void playHurtSound(DamageSource source) {
        playSound(STSounds.ERYTHMITE_HURT.get(), 1.0f - (isBaby() ? 0.5f : 0), 0.8f + random.nextFloat()/4 + (isBaby() ? 0.5f : 0));
    }

    @Override
    protected SoundEvent getDeathSound() {
        return STSounds.ERYTHMITE_HURT.get();
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(STSounds.ERYTHMITE_STEP.get(), 0.15F, 1.0F);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return STEntities.ERYTHMITE.get().create(level);
    }

    public static boolean canSpawn(EntityType<Erythmite> entity, ServerLevelAccessor accessor, MobSpawnType spawnType, BlockPos pos, RandomSource source) {
        int radius = 128;
        for (Player player : accessor.players()) {
            if (player.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) <= radius * radius && accessor.getEntities(entity, new AABB(pos).inflate(radius),
                    erythmite -> erythmite.getType().getCategory() == entity.getCategory()).size() >= entity.getCategory().getMaxInstancesPerChunk()) {
                return false;
            }
        }
        return true;
    }

    private void repairMyEars() {
        if (getAttributes().hasAttribute(Attributes.MAX_HEALTH)) {
            this.getAttribute(Attributes.MAX_HEALTH).removeModifier(Subterrous.id("sheared_health"));
            setHasAntennae(true);
        }
    }

    @Override
    public void onHeartPulse() {
        if (level() instanceof ServerLevel level) {
            setPower(getPower() + 800);
            playSound(STSounds.ERYTHMITE_AMBIENT.get(), 1.0f, 0.5f + random.nextFloat() / 5);
            AABB aabb = getHitbox();
            for (int i = 0; i < 20; i++) {
                float x = (float) ((random.nextFloat()-0.5f) + aabb.getCenter().x);
                float y = (float) ((random.nextFloat()-0.5f) + aabb.getCenter().y);
                float z = (float) ((random.nextFloat()-0.5f) + aabb.getCenter().z);
                level.sendParticles(STParticles.REDSTONE_GLEAM.get(), x, y, z, 1, 0 ,0 ,0, 0.01);
            }
            heal(3);

            if (random.nextFloat() < 0.2F && !(getEarTimer() > 0)) {
                repairMyEars();
            }
        }
    }
}
