package net.hecco.subterrous.definition.block;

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
    public static final int GROW_CHANCE = 5;

    public BuddingCitrineBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROW_CHANCE) != 0) {
            return;
        }

        Direction direction = UPDATE_SHAPE_ORDER[random.nextInt(UPDATE_SHAPE_ORDER.length)];
        BlockPos budPos = pos.relative(direction);
        BlockState existing = level.getBlockState(budPos);
        Block nextStage = null;

        if (canGrowIn(existing)) {
            nextStage = STBlocks.SMALL_CITRINE_BUD.get();
        } else if (existing.is(STBlocks.SMALL_CITRINE_BUD.get())
                && existing.getValue(CitrineClusterBlock.FACING) == direction) {
            nextStage = STBlocks.MEDIUM_CITRINE_BUD.get();
        } else if (existing.is(STBlocks.MEDIUM_CITRINE_BUD.get())
                && existing.getValue(CitrineClusterBlock.FACING) == direction) {
            nextStage = STBlocks.LARGE_CITRINE_BUD.get();
        } else if (existing.is(STBlocks.LARGE_CITRINE_BUD.get())
                && existing.getValue(CitrineClusterBlock.FACING) == direction) {
            nextStage = STBlocks.CITRINE_CLUSTER.get();
        }

        if (nextStage != null) {
            BlockState grown = nextStage.defaultBlockState()
                    .setValue(CitrineClusterBlock.FACING, direction)
                    .setValue(CitrineClusterBlock.WATERLOGGED, existing.getFluidState().getType() == Fluids.WATER);
            level.setBlockAndUpdate(budPos, grown);
        }
    }

    public static boolean canGrowIn(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().getAmount() == 8;
    }
}
