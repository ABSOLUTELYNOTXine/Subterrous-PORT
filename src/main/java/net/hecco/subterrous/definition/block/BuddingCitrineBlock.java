package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingCitrineBlock extends CitrineBlock {
    public static final MapCodec<BuddingCitrineBlock> CODEC = simpleCodec(BuddingCitrineBlock::new);
    public static final int GROW_CHANCE = 5;
    private static final Direction[] DIRECTIONS = Direction.values();

    public MapCodec<BuddingCitrineBlock> codec() {
        return CODEC;
    }
    public BuddingCitrineBlock(Properties settings) {
        super(settings);
    }

    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction direction = UPDATE_SHAPE_ORDER[random.nextInt(UPDATE_SHAPE_ORDER.length)];
            BlockPos blockPos = pos.relative(direction);
            BlockState blockState = world.getBlockState(blockPos);
            Block block = null;
            if (canGrowIn(blockState)) {
                block = STBlocks.SMALL_CITRINE_BUD.get();
            } else if (blockState.is(STBlocks.SMALL_CITRINE_BUD.get()) && blockState.getValue(CitrineClusterBlock.FACING) == direction) {
                block = STBlocks.MEDIUM_CITRINE_BUD.get();
            } else if (blockState.is(STBlocks.MEDIUM_CITRINE_BUD.get()) && blockState.getValue(CitrineClusterBlock.FACING) == direction) {
                block = STBlocks.LARGE_CITRINE_BUD.get();
            } else if (blockState.is(STBlocks.LARGE_CITRINE_BUD.get()) && blockState.getValue(CitrineClusterBlock.FACING) == direction) {
                block = STBlocks.CITRINE_CLUSTER.get();
            }

            if (block != null) {
                BlockState blockState2 = block.defaultBlockState().setValue(CitrineClusterBlock.FACING, direction).setValue(CitrineClusterBlock.WATERLOGGED, blockState.getFluidState().getType() == Fluids.WATER);
                world.setBlockAndUpdate(blockPos, blockState2);
            }

        }
    }

    public static boolean canGrowIn(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().getAmount() == 8;
    }
}
