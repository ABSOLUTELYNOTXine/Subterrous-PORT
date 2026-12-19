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

public class LichenGrowthFeature extends Feature<LichenGrowthFeatureConfig> {
    public LichenGrowthFeature(Codec<LichenGrowthFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<LichenGrowthFeatureConfig> context) {
        WorldGenLevel worldgenlevel = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        LichenGrowthFeatureConfig config = context.config();

        if (!isAirOrWater(worldgenlevel.getBlockState(origin))) {
            return false;
        }

            List<Direction> list = config.getShuffledDirections(random);
            if (placeGrowthIfPossible(worldgenlevel, origin, worldgenlevel.getBlockState(origin), config, random, list)) {
                return true;
            } else {
                boolean placedAny = false;

                int size = random.nextIntBetweenInclusive(1, 3);
                for (int i = 0; i < size * 100; i++) {
                    BlockPos targetPos = origin.offset(random.nextIntBetweenInclusive(-size, size), random.nextIntBetweenInclusive(-size, size), random.nextIntBetweenInclusive(-size, size));
                    BlockState targetState = worldgenlevel.getBlockState(targetPos);
                    if (isAirOrWater(targetState)) {
                        List<Direction> dirs = config.getShuffledDirections(random);

                        if (placeGrowthIfPossible(worldgenlevel, targetPos, targetState, config, random, dirs)) {
                            placedAny = true;
                        }
                    }
                }

                return placedAny;

            }
    }

    public static boolean placeGrowthIfPossible(
            WorldGenLevel level,
            BlockPos pos,
            BlockState state,
            LichenGrowthFeatureConfig config,
            RandomSource random,
            List<Direction> directions
    ) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = pos.mutable();
        if (random.nextFloat() < 0.5) {
            for (Direction direction : directions) {
                BlockState blockstate = level.getBlockState(blockpos$mutableblockpos.setWithOffset(pos, direction));
                if (blockstate.is(config.canBePlacedOn)) {
                    BlockState blockstate1 = config.lichen.getStateForPlacement(state, level, pos, direction);
                    if (blockstate1 == null) {
                        return false;
                    }

                    level.setBlock(pos, blockstate1, 3);
                    level.getChunk(pos).markPosForPostprocessing(pos);
                    if (random.nextFloat() < config.chanceOfSpreading) {
                        config.lichen.getSpreader().spreadFromFaceTowardRandomDirection(blockstate1, level, pos, direction, random, true);
                    }

                    return true;
                }
            }
        }  else {
            for (Direction direction : directions) {
                BlockState blockstate = level.getBlockState(blockpos$mutableblockpos.setWithOffset(pos, direction));
                if (blockstate.is(config.canBePlacedOn)) {
                    level.setBlock(pos, config.isidia.getStateForPlacement(level, pos, direction.getOpposite()), 3);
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
