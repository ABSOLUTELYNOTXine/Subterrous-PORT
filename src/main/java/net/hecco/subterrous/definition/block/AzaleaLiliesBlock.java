package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class AzaleaLiliesBlock extends PinkPetalsBlock {
    public AzaleaLiliesBlock(Properties properties) {
        super(properties);
    }

    public static boolean floorStates(BlockState state) {
        return state.is(BlockTags.DIRT)
                || state.is(Blocks.FARMLAND)
                || state.is(Blocks.CLAY)
                || state.is(STBlocks.MARL.get());
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Block.box(0.0D, 0.0D, 0.0D, 16.0D, 3.0D, 16.0D);
    }

    @Override
    protected boolean mayPlaceOn(BlockState floor, BlockGetter level, BlockPos pos) {
        FluidState fluid = level.getFluidState(pos);
        FluidState above = level.getFluidState(pos.above());
        if (floor.is(Blocks.WATER)) {
            return (fluid.getType() == Fluids.WATER || floor.getBlock() instanceof IceBlock)
                    && above.getType() == Fluids.EMPTY;
        }
        return floorStates(floor);
    }
}
