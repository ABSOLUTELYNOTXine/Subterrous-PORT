package net.hecco.subterrous.definition.worldgen.feature.redstone_crystal;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STProperties;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

import java.util.List;

public class RedstoneCrystalFeature extends Feature<RedstoneCrystalFeatureConfig> {
    public RedstoneCrystalFeature(Codec<RedstoneCrystalFeatureConfig> codec) {
        super(codec);
    }

    protected boolean getAndSetState(FeaturePlaceContext<RedstoneCrystalFeatureConfig> context, WorldGenLevel world, BlockPos pos, boolean shouldTryClusters, BlockState state) {
        Direction generationDirection = context.config().surface == CaveSurface.FLOOR ? Direction.UP : Direction.DOWN;
        if (canReplace(world, pos)) {
            if (world.isStateAtPosition(pos, (blockState) -> !blockState.is(STBlocks.REDSTONE_HEART.get()))) {
                world.setBlock(pos, state, 2);
                if (shouldTryClusters && world.getRandom().nextBoolean() && canReplace(world, pos.relative(generationDirection))) {
                    world.setBlock(pos.relative(generationDirection), STBlocks.REDSTONE_CLUSTER.get().defaultBlockState().setValue(STProperties.VERTICAL_FACE, generationDirection), 2);
                }
                return true;
            }
        }
        return false;
    }
    public static boolean canReplace(LevelSimulatedReader world, BlockPos pos) {
        return world.isStateAtPosition(pos, (state) -> state.isAir() || state.is(STTags.BlockTags.REDSTONE_CRYSTALS_REPLACEABLE));
    }
    @Override
    public boolean place(FeaturePlaceContext<RedstoneCrystalFeatureConfig> context) {
        Direction generationDirection = context.config().surface == CaveSurface.FLOOR ? Direction.UP : Direction.DOWN;
        RandomSource random = context.random();
        WorldGenLevel world = context.level();
        BlockPos startPos = context.origin();
        int firstCrystalHeight = random.nextIntBetweenInclusive(Math.max(context.config().first_crystal_height - 2, 0), context.config().first_crystal_height + 2);
        Direction firstCrystalOffsetDirection = List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST).get(random.nextIntBetweenInclusive(0, 3));
        int secondCrystalHeight = random.nextIntBetweenInclusive(context.config().second_crystal_height, context.config().second_crystal_height + 2);

        world.setBlock(startPos, STBlocks.REDSTONE_HEART.get().defaultBlockState(), 2);
        world.setBlock(startPos.relative(generationDirection), STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection), 2);

        for (int k = -3; k <= firstCrystalHeight; k++) {
            BlockPos pos = startPos.relative(generationDirection, k);
            getAndSetState(context, world, pos, k == firstCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            getAndSetState(context, world, pos.relative(firstCrystalOffsetDirection), k == firstCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            getAndSetState(context, world, pos.relative(firstCrystalOffsetDirection.getClockWise(generationDirection.getAxis())), k == firstCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            getAndSetState(context, world, pos.relative(firstCrystalOffsetDirection).relative(firstCrystalOffsetDirection.getClockWise(generationDirection.getAxis())), k == firstCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
        }
        getAndSetState(context, world, startPos.relative(generationDirection, firstCrystalHeight + 1), true, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
        getAndSetState(context, world, startPos.relative(generationDirection, firstCrystalHeight + 1).relative(firstCrystalOffsetDirection), true, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));

        for (int k = -4; k <= (context.config().second_crystal_chance > random.nextFloat() ? 0 : secondCrystalHeight); k++) {
            BlockPos pos = startPos.relative(generationDirection, k);
            getAndSetState(context, world, pos, k == secondCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            getAndSetState(context, world, pos.relative(firstCrystalOffsetDirection.getOpposite()), k == secondCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            getAndSetState(context, world, pos.relative(firstCrystalOffsetDirection.getCounterClockWise(generationDirection.getAxis())), k == secondCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            getAndSetState(context, world, pos.relative(firstCrystalOffsetDirection.getOpposite()).relative(firstCrystalOffsetDirection.getCounterClockWise(generationDirection.getAxis())), k == secondCrystalHeight, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
        }

        world.scheduleTick(startPos, STBlocks.REDSTONE_HEART.get(), 2);

        return true;
    }
}