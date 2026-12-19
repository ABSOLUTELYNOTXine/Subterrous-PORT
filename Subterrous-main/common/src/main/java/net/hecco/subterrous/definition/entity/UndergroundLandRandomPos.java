package net.hecco.subterrous.definition.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.util.GoalUtils;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.entity.ai.util.RandomPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import oshi.util.tuples.Pair;

import java.util.Objects;
import java.util.function.ToDoubleFunction;

public class UndergroundLandRandomPos extends LandRandomPos {

    public static Vec3 getPos(PathfinderMob mob, int radius, int verticalRange) {
        Objects.requireNonNull(mob);
        return getPos(mob, radius, verticalRange, mob::getWalkTargetValue);
    }

    public static Vec3 getPos(PathfinderMob mob, int radius, int yRange, ToDoubleFunction<BlockPos> toDoubleFunction) {
        boolean flag = GoalUtils.mobRestricted(mob, radius);
        return RandomPos.generateRandomPos(() -> {
            BlockPos blockpos = generateRandomDirection(mob.getRandom(), radius, yRange);
            Pair<Boolean, BlockPos> blockpos1 = generateRandomPos(mob, radius, flag, blockpos);
            return !blockpos1.getA() ? tryMovePosDownToSolid(mob, blockpos1.getB()) : mob.level().random.nextFloat() < 0.75 ? null : movePosUpOutOfSolid(mob, blockpos1.getB());
        }, toDoubleFunction);
    }

    public static BlockPos generateRandomDirection(RandomSource random, int horizontalDistance, int verticalDistance) {
        int i = random.nextInt(2 * horizontalDistance + 1) - horizontalDistance;
        int j = Math.round(random.nextInt(2 * verticalDistance + 1) - (verticalDistance * 1.6f));
        int k = random.nextInt(2 * horizontalDistance + 1) - horizontalDistance;
        return new BlockPos(i, j, k);
    }

    @Nullable
    public static BlockPos movePosUpOutOfSolid(PathfinderMob mob, BlockPos pos) {
        pos = RandomPos.moveUpOutOfSolid(pos, mob.level().getMaxBuildHeight(), (p_148534_) -> GoalUtils.isSolid(mob, p_148534_));
        return !GoalUtils.isWater(mob, pos) && !GoalUtils.hasMalus(mob, pos) ? pos : null;
    }

    @Nullable
    public static BlockPos tryMovePosDownToSolid(PathfinderMob mob, BlockPos pos) {
        BlockPos top = RandomPos.moveUpOutOfSolid(pos, mob.level().getMaxBuildHeight(), p -> GoalUtils.isSolid(mob, p));
        if (top == null) return null;

        BlockPos.MutableBlockPos cursor = top.mutable();
        int minY = mob.level().getMinBuildHeight();

        while (cursor.getY() > minY + 1) {
            BlockPos below = cursor.below();
            if (GoalUtils.isSolid(mob, below)) break;
            cursor.move(Direction.DOWN);
        }

        BlockPos finalPos = cursor.immutable();
        return (!GoalUtils.isWater(mob, finalPos) && !GoalUtils.hasMalus(mob, finalPos)) ? finalPos : null;
    }

    public static Pair<Boolean, BlockPos> generateRandomPos(PathfinderMob mob, int radius, boolean shortCircuit, BlockPos pos) {
        BlockPos blockpos = RandomPos.generateRandomPosTowardDirection(mob, radius, mob.getRandom(), pos);
        return !GoalUtils.isOutsideLimits(blockpos, mob) && !GoalUtils.isRestricted(shortCircuit, mob, blockpos) && !GoalUtils.isNotStable(mob.getNavigation(), blockpos) ? new Pair<>(true, blockpos) : new Pair<>(false, blockpos);
    }
}
