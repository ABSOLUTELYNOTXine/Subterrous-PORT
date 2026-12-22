package net.hecco.subterrous.definition.worldgen.feature.rootwood;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.definition.block.RootFruitBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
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
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.material.Fluids;

public class RootwoodFeature extends Feature<RootwoodFeatureConfig> {
    private static final TagKey<Block> ROOTWOOD_CANNOT_REPLACE = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation("subterrous", "rootwood_cannot_replace")
    );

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
        for (int i = 0; i < trunkHeight; i++) {
            placedAny |= placeLog(level, random, origin.relative(generationDirection, i), verticalLog);
        }

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (random.nextFloat() >= 0.6F) {
                continue;
            }

            int branchHeight = random.nextIntBetweenInclusive(1, trunkHeight - 4);
            BlockPos branchOrigin = origin.relative(generationDirection, branchHeight);
            int branchLength = random.nextIntBetweenInclusive(2, 3);
            BlockPos branchEnd = branchOrigin;

            for (int i = 1; i <= branchLength; i++) {
                BlockPos branchPos = branchOrigin.relative(direction, i);
                BlockState branchLog = verticalLog.setValue(BlockStateProperties.AXIS, direction.getAxis());
                placedAny |= placeLog(level, random, branchPos, branchLog);
                branchEnd = branchPos;
            }

            int upwardLength = random.nextIntBetweenInclusive(3, 5);
            for (int i = 1; i <= upwardLength; i++) {
                placedAny |= placeLog(
                        level,
                        random,
                        branchEnd.relative(generationDirection, i),
                        verticalLog
                );
            }

            if (random.nextFloat() < 0.6F) {
                Direction sideDirection = randomHorizontalExcept(direction.getOpposite(), random);
                BlockPos sideOrigin = branchEnd.relative(generationDirection, random.nextIntBetweenInclusive(1, upwardLength));
                int sideLength = random.nextIntBetweenInclusive(1, 2);
                for (int i = 1; i <= sideLength; i++) {
                    BlockPos sidePos = sideOrigin.relative(sideDirection, i);
                    BlockState sideLog = verticalLog.setValue(BlockStateProperties.AXIS, sideDirection.getAxis());
                    placedAny |= placeLog(level, random, sidePos, sideLog);
                }
            }
        }

        return placedAny;
    }

    private static Direction randomHorizontalExcept(Direction excluded, RandomSource random) {
        Direction selected;
        do {
            selected = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        } while (selected == excluded);
        return selected;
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
