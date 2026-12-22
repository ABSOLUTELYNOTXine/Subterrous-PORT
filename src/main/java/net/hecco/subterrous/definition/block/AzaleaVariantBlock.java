package net.hecco.subterrous.definition.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AzaleaBlock;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.block.state.BlockState;

public final class AzaleaVariantBlock extends AzaleaBlock {
    private final AbstractTreeGrower generator;

    public AzaleaVariantBlock(AbstractTreeGrower generator, Properties properties) {
        super(properties);
        this.generator = generator;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        generator.growTree(level, level.getChunkSource().getGenerator(), pos, state, random);
    }
}
