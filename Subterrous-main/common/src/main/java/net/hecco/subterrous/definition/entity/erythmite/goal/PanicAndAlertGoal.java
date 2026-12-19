package net.hecco.subterrous.definition.entity.erythmite.goal;

import net.hecco.subterrous.definition.entity.UndergroundLandRandomPos;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;
import java.util.List;
import java.util.function.Function;

public class PanicAndAlertGoal extends Goal {
    protected final PathfinderMob mob;
    protected final double speedModifier;
    protected double posX;
    protected double posY;
    protected double posZ;
    protected boolean isRunning;
    private final Function<PathfinderMob, TagKey<DamageType>> panicCausingDamageTypes;

    private int maxPosResets;
    private int posResets = 0;

    public PanicAndAlertGoal(PathfinderMob mob, double speedModifier) {
        this(mob, speedModifier, DamageTypeTags.PANIC_CAUSES);
        this.maxPosResets = mob.level().random.nextIntBetweenInclusive(2, 4);
    }

    public PanicAndAlertGoal(PathfinderMob mob, double speedModifier, TagKey<DamageType> panicCausingDamageTypes) {
        this(mob, speedModifier, (Function)((p_350055_) -> panicCausingDamageTypes));
        this.maxPosResets = mob.level().random.nextIntBetweenInclusive(2, 4);
    }

    public PanicAndAlertGoal(PathfinderMob mob, double speedModifier, Function<PathfinderMob, TagKey<DamageType>> panicCausingDamageTypes) {
        this.mob = mob;
        this.speedModifier = speedModifier;
        this.panicCausingDamageTypes = panicCausingDamageTypes;
        this.setFlags(EnumSet.of(Flag.MOVE));
        this.maxPosResets = mob.level().random.nextIntBetweenInclusive(2, 4);
    }

    public boolean canUse() {
        if (!this.shouldPanic()) {
            return false;
        } else {
            if (this.mob.isOnFire()) {
                BlockPos blockpos = this.lookForWater(this.mob.level(), this.mob);
                if (blockpos != null) {
                    this.posX = blockpos.getX();
                    this.posY = blockpos.getY();
                    this.posZ = blockpos.getZ();
                    return true;
                }
            }

            return this.findRandomPosition(this.mob.getLastHurtByMob());
        }
    }

    protected boolean shouldPanic() {
        return (this.mob instanceof Erythmite erythmite && erythmite.getLastHurtByMob() != null) || (this.mob.getLastDamageSource() != null && this.mob.getLastDamageSource().is(this.panicCausingDamageTypes.apply(this.mob)));
    }

    protected boolean findRandomPosition(@Nullable LivingEntity attacker) {
        Vec3 vec3;
        if (attacker != null) {
            if (attacker.distanceTo(this.mob) < 30) {
                vec3 = UndergroundLandRandomPos.getPosAway(this.mob, 40, 10, attacker.position());
            } else {
                vec3 = UndergroundLandRandomPos.getPos(this.mob, 10, 4);
            }
        } else {
            vec3 = UndergroundLandRandomPos.getPos(this.mob, 10, 4);
        }
        if (vec3 == null) {
            return false;
        } else {
            this.posX = vec3.x;
            this.posY = vec3.y;
            this.posZ = vec3.z;
            return true;
        }
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    public void start() {
        this.mob.getNavigation().moveTo(this.posX, this.posY, this.posZ, this.speedModifier);
        this.isRunning = true;
        if (mob instanceof Erythmite erythmite) {
            erythmite.setEmittingSignal(true);
            erythmite.setEmittingTimer(40);
        }
        alertOthers();
    }

    @Override
    public void tick() {
        if (this.mob.getNavigation().isDone()) {
            alertOthers();
            findRandomPosition(this.mob.getLastHurtByMob());
            this.mob.getNavigation().moveTo(this.posX, this.posY, this.posZ, this.speedModifier);
            this.posResets++;
        }
        super.tick();
    }

    private void alertOthers() {
        if (!(this.mob instanceof Erythmite erythmite && erythmite.isEnervated())) {
            if (this.mob.getLastHurtByMob() != null && this.mob instanceof Erythmite erythmite && erythmite.isEmittingSignal() && erythmite.hasAntennae()) {
                AABB box = AABB.unitCubeFromLowerCorner(this.mob.position()).inflate(16.0, 10.0, 16.0);
                List<? extends Mob> list = this.mob.level().getEntitiesOfClass(this.mob.getClass(), box, EntitySelector.NO_SPECTATORS);
                for (Mob entity : list) {
                    if (entity != this.mob && entity instanceof Erythmite other && !other.isEmittingSignal() && other.getSignalCooldown() <= 0 && !other.isEnervated() && other.hasAntennae()) {
                        if (mob.getLastHurtByMob() != null && entity.distanceTo(this.mob.getLastHurtByMob()) < 30) {
                            entity.setLastHurtByMob(this.mob.getLastHurtByMob());
                        }
                    }
                }
            }
        }
    }

    public void stop() {
        if (this.posResets >= this.maxPosResets) {
            this.isRunning = false;
            this.maxPosResets = mob.level().random.nextIntBetweenInclusive(2, 4);
            this.posResets = 0;
            this.mob.setLastHurtByMob(null);
        }
    }

    public boolean canContinueToUse() {
        return this.posResets < this.maxPosResets;
    }

    @Nullable
    protected BlockPos lookForWater(BlockGetter level, Entity entity) {
        BlockPos blockpos = entity.blockPosition();
        return !level.getBlockState(blockpos).getCollisionShape(level, blockpos).isEmpty() ? null : BlockPos.findClosestMatch(entity.blockPosition(), 15, 1, (p_196649_) -> level.getFluidState(p_196649_).is(FluidTags.WATER)).orElse(null);
    }
}
