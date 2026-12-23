package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.STBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class TallSetaeBlock extends DoublePlantBlock {
    public TallSetaeBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState floor, BlockGetter level, BlockPos pos) {
        return floor.is(STBlockTags.MOSS_SETAE_PLANTABLE_ON) || super.mayPlaceOn(floor, level, pos);
    }
}
