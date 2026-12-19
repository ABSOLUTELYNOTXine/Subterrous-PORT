package net.hecco.subterrous.definition.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AzaleaBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;

public class AzaleaVariantBlock extends AzaleaBlock {

    public final TreeGrower generator;
    public AzaleaVariantBlock(TreeGrower generator, Properties settings) {
        super(settings);
        this.generator = generator;
    }

    @Override
    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        this.generator.growTree(world, world.getChunkSource().getGenerator(), pos, state, random);
    }
}

