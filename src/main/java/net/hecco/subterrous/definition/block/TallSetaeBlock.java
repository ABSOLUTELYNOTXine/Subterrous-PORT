package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.BlockState;

public class TallSetaeBlock extends DoublePlantBlock {
    public TallSetaeBlock(Properties settings) {
        super(settings);
    }

    @Override
    protected boolean mayPlaceOn(BlockState floor, BlockGetter world, BlockPos pos) {
        return floor.is(STTags.BlockTags.MOSS_SETAE_PLANTABLE_ON) || super.mayPlaceOn(floor, world, pos);
    }
}

