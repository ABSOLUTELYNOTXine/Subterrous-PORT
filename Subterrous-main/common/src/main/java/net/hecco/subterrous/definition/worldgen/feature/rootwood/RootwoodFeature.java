package net.hecco.subterrous.definition.worldgen.feature.rootwood;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.definition.block.RootFruitBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.material.Fluids;

import java.util.ArrayList;
import java.util.List;

public class RootwoodFeature extends Feature<RootwoodFeatureConfig> {
    public Direction GENERATION_DIRECTION;
    public RootwoodFeature(Codec<RootwoodFeatureConfig> codec) {
        super(codec);
        GENERATION_DIRECTION = Direction.UP;
    }

    private void generateTertiaryBranch(WorldGenLevel world, RandomSource random, BlockPos startPos, Direction direction) {
        if (random.nextFloat() < 0.6f) {
            List<Direction> directions = List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);
            List<Direction> branchDirs = new ArrayList<>(List.of());
            for (Direction dir : directions) {
                if (dir != direction.getOpposite()) {
                    branchDirs.add(dir);
                }
            }
            Direction dir = branchDirs.get(random.nextIntBetweenInclusive(0, 2));
            BlockPos offset = startPos;
            for (int x = 1; x < random.nextIntBetweenInclusive(2, 3); x++) {
                BlockPos branchPos = startPos.relative(dir, x);
                if (x > 2) {
                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {
                            for (int k = -1; k < 2; k++) {
                                if (world.isStateAtPosition(branchPos.relative(dir, 0).offset(i, j, k), BlockBehaviour.BlockStateBase::isAir)) {
                                    return;
                                }
                            }
                        }
                    }
                }
                BlockState branchState = STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState().setValue(BlockStateProperties.AXIS, dir.getAxis());
                if (!this.getAndSetState(world, branchPos, branchState)) {
                    return;
                }
                offset = startPos.relative(dir, x + 1);
            }
            for (int y = 0; y < random.nextIntBetweenInclusive(3, 5); y++) {
                if (y > 1) {
                    for (int i = -1; i < 2; i++) {
                        for (int j = -1; j < 2; j++) {
                            for (int k = -1; k < 2; k++) {
                                if (world.isStateAtPosition(offset.relative(GENERATION_DIRECTION, i).relative(GENERATION_DIRECTION, 1).offset(i, j, k), BlockBehaviour.BlockStateBase::isAir)) {
                                    return;
                                }
                            }
                        }
                    }
                }
                if (!this.getAndSetState(world, offset.relative(GENERATION_DIRECTION, y), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState())) {
                    return;
                }
            }
        }
    }

    protected boolean getAndSetState(WorldGenLevel world, BlockPos pos, BlockState state) {
        if (canReplace(world, pos)) {
            world.setBlock(pos, state, 2);
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                if (RandomSource.create().nextFloat() < 0.1f) {
                    if (canDecorReplace(world, pos.relative(direction))) {
                        world.setBlock(pos.relative(direction), STBlocks.ROOT_FRUIT.get().defaultBlockState().setValue(BlockStateProperties.FACING, direction).setValue(RootFruitBlock.AGE, RandomSource.create().nextIntBetweenInclusive(2, 3)), 2);
                    }
                }
            }
            if (RandomSource.create().nextFloat() < 0.5f && state.getValue(BlockStateProperties.AXIS) != Direction.Axis.Y) {
                if (canDecorReplace(world, pos.below())) {
                    world.setBlock(pos.below(), Blocks.HANGING_ROOTS.defaultBlockState(), 2);
                }
            }
            return true;
        }
        return false;
    }
    public static boolean canReplace(LevelSimulatedReader world, BlockPos pos) {
        return world.isStateAtPosition(pos, (state) -> state.isAir() || !state.is(STTags.BlockTags.ROOTWOOD_CANNOT_REPLACE));
    }

    public static boolean canDecorReplace(LevelSimulatedReader world, BlockPos pos) {
        return world.isStateAtPosition(pos, (state) -> state.isAir() || state.getFluidState().is(Fluids.WATER));
    }

    public boolean canReplaceOrIsLog(LevelSimulatedReader world, BlockPos pos) {
        return canReplace(world, pos) || world.isStateAtPosition(pos, (state) -> state.is(BlockTags.LOGS)) || world.isStateAtPosition(pos, (state) -> state.is(STBlocks.ROOT_FRUIT.get()));
    }

    public boolean generateRoots(FeaturePlaceContext<RootwoodFeatureConfig> context) {
        RandomSource random = context.random();
        WorldGenLevel world = context.level();
        BlockPos startPos = context.origin();
        int mainHeight = random.nextIntBetweenInclusive(8, context.config().height);
        int northBranchHeight = random.nextIntBetweenInclusive(1, mainHeight - 4);
        int eastBranchHeight = random.nextIntBetweenInclusive(1, mainHeight - 4);
        int southBranchHeight = random.nextIntBetweenInclusive(1, mainHeight - 4);
        int westBranchHeight = random.nextIntBetweenInclusive(1, mainHeight - 4);
//        for (int i = 0; i < mainHeight; i++) {
//            if (!canReplace(world, startPos.offset(GENERATION_DIRECTION, i))) {
//                return false;
//            }
//        }
        for (int i = 0; i < mainHeight; i++) {
            boolean b = this.getAndSetState(world, startPos.relative(GENERATION_DIRECTION, i), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
        }
        for (Direction dir : Direction.Plane.HORIZONTAL) {
            if (random.nextFloat() < 0.6f) {
                for (int i = 0; i < random.nextIntBetweenInclusive(1, 2); i++) {
                    boolean b = this.getAndSetState(world, startPos.relative(dir).relative(GENERATION_DIRECTION, i), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
//                    if (!b) {
//                        return false;
//                    }
                }
            }
        }

        BlockPos northOffset = startPos.relative(GENERATION_DIRECTION, northBranchHeight);
        for (int x = 1; x < random.nextIntBetweenInclusive(2, 3); x++) {
            BlockPos branchPos = startPos.relative(GENERATION_DIRECTION, northBranchHeight).relative(Direction.NORTH, x);
            BlockState branchState = STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.Z);
            boolean b = this.getAndSetState(world, branchPos, branchState);
//            if (!b) {
//                return false;
//            }
            northOffset = branchPos.north();
        }
        int northHeight = 0;
        for (int i = 0; i < random.nextIntBetweenInclusive(3, 5); i++) {
            boolean b = this.getAndSetState(world, northOffset.relative(GENERATION_DIRECTION, i), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
//            if (!b) {
//                return false;
//            }

            northHeight = i;
        }
        generateTertiaryBranch(world, random, northOffset.relative(GENERATION_DIRECTION, random.nextIntBetweenInclusive(0, northHeight-1)), Direction.NORTH);

        BlockPos eastOffset = startPos.relative(GENERATION_DIRECTION, eastBranchHeight);
        for (int x = 1; x < random.nextIntBetweenInclusive(2, 3); x++) {
            BlockPos branchPos = startPos.relative(GENERATION_DIRECTION, eastBranchHeight).relative(Direction.EAST, x);
            BlockState branchState = STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.X);
            boolean b = this.getAndSetState(world, branchPos, branchState);
//            if (!b) {
//                return false;
//            }
            eastOffset = branchPos.east();
        }
        int eastHeight = 0;
        for (int i = 0; i < random.nextIntBetweenInclusive(3, 5); i++) {
            boolean b = this.getAndSetState(world, eastOffset.relative(GENERATION_DIRECTION, i), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
//            if (!b) {
//                return false;
//            }

            eastHeight = i;
        }
        generateTertiaryBranch(world, random, eastOffset.relative(GENERATION_DIRECTION, random.nextIntBetweenInclusive(0, eastHeight-1)), Direction.EAST);


        BlockPos southOffset = startPos.relative(GENERATION_DIRECTION, southBranchHeight);
        for (int x = 1; x < random.nextIntBetweenInclusive(2, 3); x++) {
            BlockPos branchPos = startPos.relative(GENERATION_DIRECTION, southBranchHeight).relative(Direction.SOUTH, x);
            BlockState branchState = STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.Z);
            boolean b = this.getAndSetState(world, branchPos, branchState);
//            if (!b) {
//                return false;
//            }
            southOffset = branchPos.south();
        }
        int southHeight = 0;
        for (int i = 0; i < random.nextIntBetweenInclusive(3, 5); i++) {

            boolean b = this.getAndSetState(world, southOffset.relative(GENERATION_DIRECTION, i), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
//            if (!b) {
//                return false;
//            }
            southHeight = i;
        }
        generateTertiaryBranch(world, random, southOffset.relative(GENERATION_DIRECTION, random.nextIntBetweenInclusive(0, southHeight-1)), Direction.SOUTH);

        BlockPos westOffset = startPos.relative(GENERATION_DIRECTION, westBranchHeight);
        for (int x = 1; x < random.nextIntBetweenInclusive(2, 3); x++) {
            BlockPos branchPos = startPos.relative(GENERATION_DIRECTION, westBranchHeight).relative(Direction.WEST, x);
            BlockState branchState = STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState().setValue(BlockStateProperties.AXIS, Direction.Axis.X);
            boolean b = getAndSetState(world, branchPos, branchState);
//            if (!b) {
//                return false;
//            }
            westOffset = branchPos.west();
        }
        int westHeight = 0;
        for (int i = 0; i < random.nextIntBetweenInclusive(3, 5); i++) {
            boolean b = this.getAndSetState(world, westOffset.relative(GENERATION_DIRECTION, i), STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
//            if (!b) {
//                return false;
//            }
            westHeight = i;
        }
        generateTertiaryBranch(world, random, westOffset.relative(GENERATION_DIRECTION, random.nextIntBetweenInclusive(0, westHeight-1)), Direction.WEST);
        return true;
    }

    @Override
    public boolean place(FeaturePlaceContext<RootwoodFeatureConfig> context) {
        WorldGenLevel world = context.level();
        BlockPos startPos = context.origin();
        for (int x = -3; x <= 3; x++) {
            for (int y = 0; y < 9; y++) {
                for (int z = -3; z <= 3; z++) {
                    if (world.isStateAtPosition(startPos.offset(x, GENERATION_DIRECTION == Direction.UP ? y : -y, z), state -> state.is(STBlocks.ROOTWOOD.getBlock("rootwood_log").get()))) {
                        return false;
                    }
                }
            }
        }
        generateRoots(context);
        return true;
    }
}