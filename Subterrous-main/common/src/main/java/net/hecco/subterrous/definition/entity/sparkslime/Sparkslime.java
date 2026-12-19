package net.hecco.subterrous.definition.entity.sparkslime;

import com.google.common.annotations.VisibleForTesting;
import net.hecco.subterrous.definition.entity.RedstoneHeartConductive;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class Sparkslime extends Mob implements Enemy, RedstoneHeartConductive {
    private static final EntityDataAccessor<Integer> ID_SIZE;

    public float targetJumpSquish;
    public float jumpSquish;
    public float oJumpSquish;
    public double targetFlop;
    public double flop;
    public double oFlop;
    private boolean wasOnGround;
    private int leapCooldown;
    private boolean leaping;

    private float glow;
    private float oGlow;

    public final AnimationState leapingAnimationState = new AnimationState();
    private static final EntityDataAccessor<Boolean> LEAPING_ANIMATION = SynchedEntityData.defineId(Sparkslime.class, EntityDataSerializers.BOOLEAN);

    public Sparkslime(EntityType<? extends Sparkslime> entityType, Level level) {
        super(entityType, level);
        this.fixupDimensions();
        this.moveControl = new SparkslimeMoveControl(this);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(1, new SparkslimeFloatGoal(this));
        this.goalSelector.addGoal(3, new SparkslimeAttackGoal(this));
        this.goalSelector.addGoal(2, new SparkslimeLeapAttackGoal(this));
        this.goalSelector.addGoal(4, new SparkslimeRandomDirectionGoal(this));
        this.goalSelector.addGoal(5, new SparkslimeKeepOnJumpingGoal(this));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, (p_352812_) -> Math.abs(p_352812_.getY() - this.getY()) <= (double)4.0F));
    }

    private void explode(Vec3 pos) {
        this.level().explode(this,
                null,
                new SparkgelExplosionDamageCalculator(0),
                pos.x(),
                pos.y(),
                pos.z(),
                0.2F + this.getSize(),
                false,
                Level.ExplosionInteraction.BLOCK,
                STParticles.SPARK_EXPLOSION.get(), STParticles.SPARK_EXPLOSION_EMITTER.get(), BuiltInRegistries.SOUND_EVENT.wrapAsHolder(STSounds.SPARKGEL_EXPLOSION.get()));
    }

    public SoundSource getSoundSource() {
        return SoundSource.HOSTILE;
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ID_SIZE, 1);
        builder.define(LEAPING_ANIMATION, false);
    }

    @VisibleForTesting
    public void setSize(int size, boolean resetHealth) {
        int i = Mth.clamp(size, 1, 127);
        this.entityData.set(ID_SIZE, i);
        this.reapplyPosition();
        this.refreshDimensions();
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(i * i);
        this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.2F + 0.1F * (float)i);
        this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(i);
        if (resetHealth) {
            this.setHealth(this.getMaxHealth());
        }

        this.xpReward = i;
    }

    public int getSize() {
        return this.entityData.get(ID_SIZE);
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Size", this.getSize() - 1);
        compound.putBoolean("wasOnGround", this.wasOnGround);
        compound.putBoolean("LeapingAnimation", this.entityData.get(LEAPING_ANIMATION));
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        this.setSize(compound.getInt("Size") + 1, false);
        super.readAdditionalSaveData(compound);
        this.wasOnGround = compound.getBoolean("wasOnGround");
        this.entityData.set(LEAPING_ANIMATION, compound.getBoolean("LeapingAnimation"));
    }

    public boolean isTiny() {
        return this.getSize() <= 1;
    }

    protected boolean shouldDespawnInPeaceful() {
        return this.getSize() > 0;
    }

    public Vec3 prevVel = new Vec3(0, 0, 0);
    public boolean tookDamageThisJump = false;

    private int explodeDelay = -10;

    public void tick() {
        this.oJumpSquish = this.jumpSquish;
        this.oFlop = flop;
        this.jumpSquish += (this.targetJumpSquish - this.jumpSquish) * 0.2F;
        this.flop += (this.targetFlop - this.flop) * 0.2F;
        this.targetFlop = Math.abs(this.getDeltaMovement().y) < 0.1 ? 0 : this.getDeltaMovement().y > 0 ? -15 : 10;
        float oldXRot = getXRot();
        super.tick();
        this.setXRot(oldXRot);
        if (this.level().isClientSide && this.entityData.get(LEAPING_ANIMATION)) {
            leapingAnimationState.start(tickCount);
            this.entityData.set(LEAPING_ANIMATION, false);
        }
        if (leapingAnimationState.getAccumulatedTime() > 3300) leapingAnimationState.stop();
        if (this.onGround() && !this.wasOnGround) {
            float f = this.getDimensions(this.getPose()).width() * 2.0F;
            float f1 = f / 2.0F;

            for(int i = 0; (float)i < f * 16.0F; ++i) {
                float f2 = this.random.nextFloat() * ((float)Math.PI * 2F);
                float f3 = this.random.nextFloat() * 0.5F + 0.5F;
                float f4 = Mth.sin(f2) * f1 * f3;
                float f5 = Mth.cos(f2) * f1 * f3;
                this.level().addParticle(new ItemParticleOption(ParticleTypes.ITEM, STItems.SPARKGEL.get().getDefaultInstance()), this.getX() + (double)f4, this.getY(), this.getZ() + (double)f5, 0.0F, 0.0F, 0.0F);
            }

            this.playSound(this.getSquishSound(), this.getSoundVolume(), ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) / 0.8F);
            this.targetJumpSquish = -1.0f;
        } else if (!this.onGround() && this.wasOnGround) {
            this.targetJumpSquish = 4.0F;
        }

        this.wasOnGround = this.onGround();

        this.decreaseSquish();

        if (!level().isClientSide() && getSize() > 1) {
            Vec3 vel = this.getDeltaMovement();
            if (prevVel.length() > (leaping ? 0.5 : 1.0) && !tookDamageThisJump) {
                if (this.onGround()) {
                    this.explodeDelay = 4;
                }
            }
            prevVel = vel;
        }
        this.explodeDelay--;
        if (this.explodeDelay == 0 && !tookDamageThisJump) {
            this.explode(this.position());
            this.setHealth(0);
            this.remove(RemovalReason.KILLED);
            this.explodeDelay = -10;
        }
        if (this.onGround()) {
            tookDamageThisJump = false;
            leaping = false;
        }
        if (leapCooldown > 0) {
            leapCooldown--;
        }

        if (this.level().isClientSide()) {
            this.oGlow = this.glow;
            double dx = this.getX() - this.xo;
            double dy = this.getY() - this.yo;
            double dz = this.getZ() - this.zo;

            double speed = Math.sqrt((dx * dx) + (dy * dy) + (dz * dz));

            double target = Mth.clamp(speed / 0.9F, 0.0F, 0.8F);
            float v = (float) ((target - this.glow) * 0.5f);
            this.glow += !onGround() ? Math.max(v, -0.02f) : v;
        }
    }

    public float getGlowFactor(float partialTicks) {
        return Mth.lerp(partialTicks, this.oGlow, this.glow);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.getEntity() instanceof ServerPlayer player && !this.wasOnGround) {
            tookDamageThisJump = true;
            if (leaping) {
                this.leapCooldown = 800;
                STDataRegistries.CriteriaTriggers.AVOID_SPARKSLIME_ATTACK.get().trigger(player);
            }
        }
        return super.hurt(source, amount);
    }

    protected void decreaseSquish() {
        this.targetJumpSquish *= 0.6F;
    }

    protected int getJumpDelay() {
        return this.random.nextInt(20) + 10;
    }

    public void refreshDimensions() {
        double d0 = this.getX();
        double d1 = this.getY();
        double d2 = this.getZ();
        super.refreshDimensions();
        this.setPos(d0, d1, d2);
    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (ID_SIZE.equals(key)) {
            this.refreshDimensions();
            this.setYRot(this.yHeadRot);
            this.yBodyRot = this.yHeadRot;
            if (this.isInWater() && this.random.nextInt(20) == 0) {
                this.doWaterSplashEffect();
            }
        }

        super.onSyncedDataUpdated(key);
    }

    public void remove(Entity.RemovalReason reason) {
        int i = this.getSize();
        if (!this.level().isClientSide && i > 1 && this.isDeadOrDying()) {
            Component component = this.getCustomName();
            boolean flag = this.isNoAi();
            float f = this.getDimensions(this.getPose()).width();
            float f1 = f / 2.0F;
            int j = i / 2;

            for(int l = 0; l < 2; ++l) {
                float f2 = ((float)(l % 2) - 0.5F) * f1;
                float f3 = ((float)(l / 2) - 0.5F) * f1;
                Sparkslime slime = (Sparkslime)this.getType().create(this.level());
                if (slime != null) {
                    if (this.isPersistenceRequired()) slime.setPersistenceRequired();

                    if (component != null) slime.setCustomName(component);
                    slime.setNoAi(flag);
                    slime.setInvulnerable(this.isInvulnerable());
                    slime.setSize(j, true);
                    slime.moveTo(this.getX() + (double)f2, this.getY() + (double)0.5F, this.getZ() + (double)f3, this.random.nextFloat() * 360.0F, 0.0F);
                    slime.leapCooldown = 200;
                    this.level().addFreshEntity(slime);
                }
            }
        }

        super.remove(reason);
    }

    public void push(Entity entity) {
        super.push(entity);
        if (entity instanceof IronGolem && this.isDealsDamage()) {
            this.dealDamage((LivingEntity)entity);
        }

    }

    public static boolean canSpawn(EntityType<Sparkslime> ignoredType, ServerLevelAccessor serverLevelAccessor, MobSpawnType mobSpawnType, BlockPos pos, RandomSource randomSource) {
        return true;
    }

    public void playerTouch(Player entity) {
        if (this.isDealsDamage()) {
            this.dealDamage(entity);
        }

    }

    protected void dealDamage(LivingEntity livingEntity) {
        if (!this.leaping && this.isAlive() && this.isWithinMeleeAttackRange(livingEntity) && this.hasLineOfSight(livingEntity)) {
            DamageSource damagesource = this.damageSources().mobAttack(this);
            if (livingEntity.hurt(damagesource, this.getAttackDamage())) {
                this.playSound(STSounds.SPARKSLIME_ATTACK.get(), 0.6F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                Level var4 = this.level();
                if (var4 instanceof ServerLevel serverlevel) {
                    EnchantmentHelper.doPostAttackEffects(serverlevel, livingEntity, damagesource);
                }
            }
        }

    }

    protected Vec3 getPassengerAttachmentPoint(Entity entity, EntityDimensions dimensions, float partialTick) {
        return new Vec3(0.0F, (double)dimensions.height() - (double)0.015625F * (double)this.getSize() * (double)partialTick, 0.0F);
    }

    protected boolean isDealsDamage() {
        return this.isEffectiveAi();
    }

    protected float getAttackDamage() {
        return (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
    }

    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return this.isTiny() ? STSounds.SPARKSLIME_HURT_SMALL.get() : STSounds.SPARKSLIME_HURT.get();
    }

    protected SoundEvent getDeathSound() {
        return this.isTiny() ? STSounds.SPARKSLIME_DEATH_SMALL.get() : STSounds.SPARKSLIME_DEATH.get();
    }

    protected SoundEvent getSquishSound() {
        return this.isTiny() ? STSounds.SPARKSLIME_SQUISH_SMALL.get() : STSounds.SPARKSLIME_SQUISH.get();
    }

    protected SoundEvent getJumpSound() {
        return this.isTiny() ? STSounds.SPARKSLIME_JUMP_SMALL.get() : STSounds.SPARKSLIME_JUMP.get();
    }

    protected float getSoundVolume() {
        return 0.4F * (float)this.getSize();
    }

    protected boolean doPlayJumpSound() {
        return this.getSize() > 0;
    }

    public void jumpFromGround() {
        Vec3 vec3 = this.getDeltaMovement();
        this.setDeltaMovement(vec3.x, this.getJumpPower(), vec3.z);
        this.hasImpulse = true;
    }

    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnGroupData) {
        RandomSource randomsource = level.getRandom();
        int i = randomsource.nextInt(3);
        if (i < 2 && randomsource.nextFloat() < 0.5F * difficulty.getSpecialMultiplier()) {
            ++i;
        }

        int j = 1 << i;
        this.setSize(j, true);
        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
    }

//    @Nullable
//    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
//        RandomSource randomsource = level.getRandom();
//        int i = randomsource.nextInt(2)+1;
//        if (i < 2 && randomsource.nextFloat() < 0.5F * difficulty.getSpecialMultiplier()) {
//            ++i;
//        }
//
//        int j = 1 << i;
//        this.setSize(j, true);
//        return super.finalizeSpawn(level, difficulty, spawnType, spawnGroupData);
//    }

    float getSoundPitch() {
        float f = this.isTiny() ? 1.4F : 0.7F;
        return ((this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F) * f;
    }

    static {
        ID_SIZE = SynchedEntityData.defineId(Sparkslime.class, EntityDataSerializers.INT);
    }

    @Override
    public void onHeartPulse() {
        if (level() instanceof ServerLevel level) {
            float healthPercent = getHealth() / getMaxHealth();

            if (random.nextFloat() < 0.15F && !(getSize() > 3)) {
                if (getSize() == 2) { //[Minecrap] IS [[$4.99]] PIECE OF [$#ε*] and skips size 3 (size 2 in game since in there it starts from 0)
                    setSize(getSize() + 2, false);
                } else setSize(getSize() + 1, false);
                setHealth(getMaxHealth() * healthPercent);

                playSound(STSounds.SPARKSLIME_SQUISH.get(), 1.0F, 0.5F + random.nextFloat() / 5);
                AABB aabb = getHitbox();
                for (int i = 0; i < 20; i++) {
                    float x = (float) ((random.nextFloat() - 0.5F) + aabb.getCenter().x);
                    float y = (float) ((random.nextFloat() - 0.5F) + aabb.getCenter().y);
                    float z = (float) ((random.nextFloat() - 0.5F) + aabb.getCenter().z);
                    level.sendParticles(STParticles.REDSTONE_GLEAM.get(), x, y, z, 1, 0, 0, 0, 0.01);
                }
            }
        }
    }

    static class SparkslimeAttackGoal extends Goal {
        private final Sparkslime slime;
        private int growTiredTimer;

        public SparkslimeAttackGoal(Sparkslime slime) {
            this.slime = slime;
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        public boolean canUse() {
            LivingEntity livingentity = this.slime.getTarget();
            if (livingentity == null || livingentity.distanceTo(this.slime) > 8) {
                return false;
            } else {
                return this.slime.canAttack(livingentity) && this.slime.getMoveControl() instanceof SparkslimeMoveControl;
            }
        }

        public void start() {
            this.growTiredTimer = reducedTickDelay(300);
            super.start();
        }

        public boolean canContinueToUse() {
            LivingEntity livingentity = this.slime.getTarget();
            if (livingentity == null) {
                return false;
            } else {
                return this.slime.canAttack(livingentity) && --this.growTiredTimer > 0;
            }
        }

        public boolean requiresUpdateEveryTick() {
            return true;
        }

        public void tick() {
            LivingEntity livingentity = this.slime.getTarget();
            if (livingentity != null) {
                this.slime.lookAt(livingentity, 10.0F, 10.0F);
            }

            MoveControl var3 = this.slime.getMoveControl();
            if (var3 instanceof SparkslimeMoveControl slime$slimemovecontrol) {
                slime$slimemovecontrol.setDirection(this.slime.getYRot(), this.slime.isDealsDamage());
            }

        }
    }

    static class SparkslimeLeapAttackGoal extends Goal {
        private final Sparkslime slime;
        private int growTiredTimer;
        private int animTimer = 12;

        public SparkslimeLeapAttackGoal(Sparkslime slime) {
            this.slime = slime;
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        public boolean canUse() {
            LivingEntity livingentity = this.slime.getTarget();
            if (livingentity == null || slime.getSize() <= 1 || slime.level().random.nextFloat() < 0.5f || slime.leapCooldown > 0) {
                return false;
            } else {
                float f = (float)(slime.getX() - livingentity.getX());
                float f2 = (float)(slime.getZ() - livingentity.getZ());
                boolean withinDistance = Mth.sqrt(f * f + f2 * f2) < 4;
                return !withinDistance && this.slime.canAttack(livingentity) && this.slime.getMoveControl() instanceof SparkslimeMoveControl control && control.jumpDelay == 0;
            }
        }

        public void start() {
            this.growTiredTimer = reducedTickDelay(300);
            ((SparkslimeMoveControl)slime.getMoveControl()).jumpDelay = 20;
            super.start();
            animTimer = slime.getSize() > 2 ? 19 : 10;
            slime.entityData.set(LEAPING_ANIMATION, true);
            slime.level().playSeededSound(null, slime, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(STSounds.SPARKSLIME_LEAP.get()), SoundSource.HOSTILE, 2.0f, slime.getSize() > 2 ? 0.7f : 1.0f, 0);
        }

        public boolean canContinueToUse() {
            LivingEntity livingentity = this.slime.getTarget();
            if (slime.leapCooldown > 0) {
                return false;
            }
            if (livingentity != null) {
                return this.slime.canAttack(livingentity) && --this.growTiredTimer > 0;
            }
            return false;
        }

        public boolean requiresUpdateEveryTick() {
            return true;
        }

        public void tick() {
            LivingEntity livingentity = this.slime.getTarget();
            if (livingentity != null) {
                this.slime.lookAt(livingentity, 80.0F, 80.0F);
            }
            if (animTimer > 0) {
                animTimer--;
            }
            if (slime.onGround()) {
                if (animTimer == 0) {
                    Vec3 pos = this.slime.position();
                    Vec3 targetPos = livingentity.position();
                    this.slime.setDeltaMovement(new Vec3(targetPos.x - pos.x, 0.0, targetPos.z - pos.z).normalize().scale(0.8).add(0, 1.2, 0));
                    this.slime.hasImpulse = true;
                    slime.leapCooldown = 200;
                    slime.leaping = true;
                }
            }
        }
    }

    static class SparkslimeFloatGoal extends Goal {
        private final Sparkslime slime;

        public SparkslimeFloatGoal(Sparkslime slime) {
            this.slime = slime;
            this.setFlags(EnumSet.of(Flag.JUMP, Flag.MOVE));
            slime.getNavigation().setCanFloat(true);
        }

        public boolean canUse() {
            return (this.slime.isInWater() || this.slime.isInLava()) && this.slime.getMoveControl() instanceof SparkslimeMoveControl;
        }

        public boolean requiresUpdateEveryTick() {
            return true;
        }

        public void tick() {
            if (this.slime.getRandom().nextFloat() < 0.8F) {
                this.slime.getJumpControl().jump();
            }

            MoveControl var2 = this.slime.getMoveControl();
            if (var2 instanceof SparkslimeMoveControl slime$slimemovecontrol) {
                slime$slimemovecontrol.setWantedMovement(1.2);
            }

        }
    }

    static class SparkslimeKeepOnJumpingGoal extends Goal {
        private final Sparkslime slime;

        public SparkslimeKeepOnJumpingGoal(Sparkslime slime) {
            this.slime = slime;
            this.setFlags(EnumSet.of(Flag.JUMP, Flag.MOVE));
        }

        public boolean canUse() {
            return !this.slime.isPassenger();
        }

        public void tick() {
            MoveControl var2 = this.slime.getMoveControl();
            if (var2 instanceof SparkslimeMoveControl slime$slimemovecontrol) {
                slime$slimemovecontrol.setWantedMovement(1.0F);
            }

        }
    }

    static class SparkslimeMoveControl extends MoveControl {
        private float yRot;
        public int jumpDelay;
        private final Sparkslime slime;
        private boolean isAggressive;

        public SparkslimeMoveControl(Sparkslime slime) {
            super(slime);
            this.slime = slime;
            this.yRot = 180.0F * slime.getYRot() / (float)Math.PI;
        }

        public void setDirection(float yRot, boolean aggressive) {
            this.yRot = yRot;
            this.isAggressive = aggressive;
        }

        public void setWantedMovement(double speed) {
            this.speedModifier = speed;
            this.operation = Operation.MOVE_TO;
        }

        public void tick() {
            this.mob.setYRot(this.rotlerp(this.mob.getYRot(), this.yRot, 90.0F));
            this.mob.yHeadRot = this.mob.getYRot();
            this.mob.yBodyRot = this.mob.getYRot();
            if (this.operation != Operation.MOVE_TO) {
                this.mob.setZza(0.0F);
            } else {
                this.operation = Operation.WAIT;
                if (this.mob.onGround()) {
                    this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                    if (this.jumpDelay-- <= 0) {
                        this.jumpDelay = this.slime.getJumpDelay();
                        if (this.isAggressive) {
                            this.jumpDelay /= 3;
                        }

                        this.slime.getJumpControl().jump();
                        if (this.slime.doPlayJumpSound()) {
                            this.slime.playSound(this.slime.getJumpSound(), this.slime.getSoundVolume(), this.slime.getSoundPitch());
                        }
                    } else {
                        this.slime.xxa = 0.0F;
                        this.slime.zza = 0.0F;
                        this.mob.setSpeed(0.0F);
                    }
                } else {
                    this.mob.setSpeed((float)(this.speedModifier * this.mob.getAttributeValue(Attributes.MOVEMENT_SPEED)));
                }
            }

        }
    }

    static class SparkslimeRandomDirectionGoal extends Goal {
        private final Sparkslime slime;
        private float chosenDegrees;
        private int nextRandomizeTime;

        public SparkslimeRandomDirectionGoal(Sparkslime slime) {
            this.slime = slime;
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        public boolean canUse() {
            return this.slime.getTarget() == null && (this.slime.onGround() || this.slime.isInWater() || this.slime.isInLava() || this.slime.hasEffect(MobEffects.LEVITATION)) && this.slime.getMoveControl() instanceof SparkslimeMoveControl;
        }

        public void tick() {
            if (--this.nextRandomizeTime <= 0) {
                this.nextRandomizeTime = this.adjustedTickDelay(40 + this.slime.getRandom().nextInt(60));
                this.chosenDegrees = (float)this.slime.getRandom().nextInt(360);
            }

            MoveControl var2 = this.slime.getMoveControl();
            if (var2 instanceof SparkslimeMoveControl slime$slimemovecontrol) {
                slime$slimemovecontrol.setDirection(this.chosenDegrees, false);
            }

        }
    }

    public EntityDimensions getDefaultDimensions(Pose pose) {
        return this.getType().getDimensions().scale(this.getAgeScale()).scale(((this.getSize()-1)/2f)+1);
    }
}