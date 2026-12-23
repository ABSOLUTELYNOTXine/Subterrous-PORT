package net.hecco.subterrous.definition.worldgen.feature.lichen_growth;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

import java.util.List;

public final class LichenGrowthFeature extends Feature<LichenGrowthFeatureConfig> {
    public LichenGrowthFeature(Codec<LichenGrowthFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<LichenGrowthFeatureConfig> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        LichenGrowthFeatureConfig config = context.config();

        if (!isAirOrWater(level.getBlockState(origin))) {
            return false;
        }

        List<Direction> directions = config.getShuffledDirections(random);
        if (placeGrowthIfPossible(level, origin, level.getBlockState(origin), config, random, directions)) {
            return true;
        }

        boolean placedAny = false;
        int size = random.nextIntBetweenInclusive(1, 3);
        for (int i = 0; i < size * 100; i++) {
            BlockPos targetPos = origin.offset(
                    random.nextIntBetweenInclusive(-size, size),
                    random.nextIntBetweenInclusive(-size, size),
                    random.nextIntBetweenInclusive(-size, size)
            );
            BlockState targetState = level.getBlockState(targetPos);
            if (isAirOrWater(targetState)) {
                List<Direction> targetDirections = config.getShuffledDirections(random);
                if (placeGrowthIfPossible(level, targetPos, targetState, config, random, targetDirections)) {
                    placedAny = true;
                }
            }
        }

        return placedAny;
    }

    public static boolean placeGrowthIfPossible(
            WorldGenLevel level,
            BlockPos pos,
            BlockState state,
            LichenGrowthFeatureConfig config,
            RandomSource random,
            List<Direction> directions
    ) {
        BlockPos.MutableBlockPos mutablePos = pos.mutable();
        if (random.nextFloat() < 0.5F) {
            for (Direction direction : directions) {
                BlockState supportState = level.getBlockState(mutablePos.setWithOffset(pos, direction));
                if (supportState.is(config.canBePlacedOn)) {
                    BlockState lichenState = config.lichen.getStateForPlacement(
                            state, level, pos, direction);
                    if (lichenState == null) {
                        return false;
                    }

                    level.setBlock(pos, lichenState, 3);
                    level.getChunk(pos).markPosForPostprocessing(pos);
                    if (random.nextFloat() < config.chanceOfSpreading) {
                        config.lichen.getSpreader().spreadFromFaceTowardRandomDirection(
                                lichenState, level, pos, direction, random, true);
                    }
                    return true;
                }
            }
        } else {
            for (Direction direction : directions) {
                BlockState supportState = level.getBlockState(mutablePos.setWithOffset(pos, direction));
                if (supportState.is(config.canBePlacedOn)) {
                    BlockState isidiaState = config.isidia.getStateForPlacement(
                            level, pos, direction.getOpposite());
                    level.setBlock(pos, isidiaState, 3);
                    level.getChunk(pos).markPosForPostprocessing(pos);
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isAirOrWater(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER);
    }
}
