package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.STBlockTags;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class SetaeBlock extends TallGrassBlock {
    public SetaeBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState floor, BlockGetter level, BlockPos pos) {
        return floor.is(STBlockTags.MOSS_SETAE_PLANTABLE_ON) || super.mayPlaceOn(floor, level, pos);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        DoublePlantBlock tallPlant = (DoublePlantBlock) STBlocks.TALL_MOSS_SETAE.get();
        if (tallPlant.defaultBlockState().canSurvive(level, pos) && level.isEmptyBlock(pos.above())) {
            DoublePlantBlock.placeAt(level, tallPlant.defaultBlockState(), pos, 2);
        }
    }
}
