package net.hecco.subterrous.definition.worldgen.feature.rootwood;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.definition.block.RootFruitBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;

import java.util.ArrayList;
import java.util.List;

public class RootwoodFeature extends Feature<RootwoodFeatureConfig> {
    private static final TagKey<Block> ROOTWOOD_CANNOT_REPLACE = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation("subterrous", "rootwood_cannot_replace")
    );
    private static final Direction[] HORIZONTAL_DIRECTIONS = {
            Direction.NORTH,
            Direction.EAST,
            Direction.SOUTH,
            Direction.WEST
    };

    private final Direction generationDirection;

    public RootwoodFeature(Codec<RootwoodFeatureConfig> codec) {
        this(codec, Direction.UP);
    }

    protected RootwoodFeature(Codec<RootwoodFeatureConfig> codec, Direction generationDirection) {
        super(codec);
        this.generationDirection = generationDirection;
    }

    @Override
    public boolean place(FeaturePlaceContext<RootwoodFeatureConfig> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();

        for (int x = -3; x <= 3; x++) {
            for (int y = 0; y < 9; y++) {
                for (int z = -3; z <= 3; z++) {
                    BlockPos checkPos = origin.offset(
                            x,
                            generationDirection == Direction.UP ? y : -y,
                            z
                    );
                    if (level.getBlockState(checkPos).is(rootwoodLog())) {
                        return false;
                    }
                }
            }
        }

        return generateRoots(context);
    }

    private boolean generateRoots(FeaturePlaceContext<RootwoodFeatureConfig> context) {
        RandomSource random = context.random();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        int trunkHeight = random.nextIntBetweenInclusive(8, context.config().height);
        BlockState verticalLog = rootwoodLog().defaultBlockState();
        boolean placedAny = false;

        int[] branchHeights = new int[HORIZONTAL_DIRECTIONS.length];
        for (int i = 0; i < branchHeights.length; i++) {
            branchHeights[i] = random.nextIntBetweenInclusive(1, trunkHeight - 4);
        }

        for (int i = 0; i < trunkHeight; i++) {
            placedAny |= placeLog(level, random, origin.relative(generationDirection, i), verticalLog);
        }

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (random.nextFloat() < 0.6F) {
                int sideLength = random.nextIntBetweenInclusive(1, 2);
                for (int i = 0; i < sideLength; i++) {
                    placedAny |= placeLog(
                            level,
                            random,
                            origin.relative(direction).relative(generationDirection, i),
                            verticalLog
                    );
                }
            }
        }

        for (int i = 0; i < HORIZONTAL_DIRECTIONS.length; i++) {
            Direction direction = HORIZONTAL_DIRECTIONS[i];
            BlockPos branchOrigin = origin.relative(generationDirection, branchHeights[i]);
            int horizontalLength = random.nextIntBetweenInclusive(2, 3);
            BlockPos branchEnd = branchOrigin;

            for (int x = 1; x < horizontalLength; x++) {
                BlockPos branchPos = branchOrigin.relative(direction, x);
                BlockState branchLog = verticalLog.setValue(BlockStateProperties.AXIS, direction.getAxis());
                placedAny |= placeLog(level, random, branchPos, branchLog);
                branchEnd = branchPos.relative(direction);
            }

            int verticalLength = random.nextIntBetweenInclusive(3, 5);
            int lastVerticalIndex = 0;
            for (int y = 0; y < verticalLength; y++) {
                placedAny |= placeLog(
                        level,
                        random,
                        branchEnd.relative(generationDirection, y),
                        verticalLog
                );
                lastVerticalIndex = y;
            }

            int tertiaryOffset = random.nextIntBetweenInclusive(0, lastVerticalIndex - 1);
            placedAny |= generateTertiaryBranch(
                    level,
                    random,
                    branchEnd.relative(generationDirection, tertiaryOffset),
                    direction
            );
        }

        return placedAny;
    }

    private boolean generateTertiaryBranch(
            WorldGenLevel level,
            RandomSource random,
            BlockPos startPos,
            Direction primaryDirection
    ) {
        if (random.nextFloat() >= 0.6F) {
            return false;
        }

        List<Direction> branchDirections = new ArrayList<>(3);
        for (Direction direction : HORIZONTAL_DIRECTIONS) {
            if (direction != primaryDirection.getOpposite()) {
                branchDirections.add(direction);
            }
        }

        Direction direction = branchDirections.get(random.nextInt(branchDirections.size()));
        int horizontalLength = random.nextIntBetweenInclusive(2, 3);
        BlockPos branchEnd = startPos;
        BlockState branchLog = rootwoodLog().defaultBlockState()
                .setValue(BlockStateProperties.AXIS, direction.getAxis());
        boolean placedAny = false;

        for (int x = 1; x < horizontalLength; x++) {
            BlockPos branchPos = startPos.relative(direction, x);
            placedAny |= placeLog(level, random, branchPos, branchLog);
            branchEnd = startPos.relative(direction, x + 1);
        }

        int verticalLength = random.nextIntBetweenInclusive(3, 5);
        BlockState verticalLog = rootwoodLog().defaultBlockState();
        for (int y = 0; y < verticalLength; y++) {
            placedAny |= placeLog(
                    level,
                    random,
                    branchEnd.relative(generationDirection, y),
                    verticalLog
            );
        }

        return placedAny;
    }

    private boolean placeLog(WorldGenLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (!canReplace(level, pos)) {
            return false;
        }

        level.setBlock(pos, state, 2);

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (random.nextFloat() < 0.1F) {
                BlockPos fruitPos = pos.relative(direction);
                if (canDecorReplace(level, fruitPos)) {
                    BlockState fruit = STBlocks.ROOT_FRUIT.get().defaultBlockState()
                            .setValue(BlockStateProperties.FACING, direction)
                            .setValue(RootFruitBlock.AGE, random.nextIntBetweenInclusive(2, 3));
                    level.setBlock(fruitPos, fruit, 2);
                }
            }
        }

        if (state.getValue(BlockStateProperties.AXIS) != Direction.Axis.Y
                && random.nextFloat() < 0.5F
                && canDecorReplace(level, pos.below())) {
            level.setBlock(pos.below(), Blocks.HANGING_ROOTS.defaultBlockState(), 2);
        }

        return true;
    }

    private static boolean canReplace(LevelSimulatedReader level, BlockPos pos) {
        return level.isStateAtPosition(pos, state -> state.isAir() || !state.is(ROOTWOOD_CANNOT_REPLACE));
    }

    private static boolean canDecorReplace(LevelSimulatedReader level, BlockPos pos) {
        return level.isStateAtPosition(pos, state -> state.isAir() || state.getFluidState().is(Fluids.WATER));
    }

    private static Block rootwoodLog() {
        return STBlocks.ROOTWOOD.getBlock("rootwood_log").get();
    }
}
