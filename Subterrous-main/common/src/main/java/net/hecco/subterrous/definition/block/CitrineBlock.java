package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CitrineBlock extends HalfTransparentBlock {
    public CitrineBlock(Properties properties) {
        super(properties);
    }

    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        RandomSource randomsource = level.random;
        if (randomsource.nextFloat() < 0.2f) {
            for (Direction direction : Direction.values()) {
                BlockPos blockpos = pos.relative(direction);
                if (!level.getBlockState(blockpos).isSolidRender(level, blockpos)) {
                    Direction.Axis direction$axis = direction.getAxis();
                    double d1 = direction$axis == Direction.Axis.X ? (double) 0.5F + (double) 0.5625F * (double) direction.getStepX() : (double) randomsource.nextFloat();
                    double d2 = direction$axis == Direction.Axis.Y ? (double) 0.5F + (double) 0.5625F * (double) direction.getStepY() : (double) randomsource.nextFloat();
                    double d3 = direction$axis == Direction.Axis.Z ? (double) 0.5F + (double) 0.5625F * (double) direction.getStepZ() : (double) randomsource.nextFloat();
                    level.addParticle(STParticles.CITRINE_GLIMMER.get(), (double) pos.getX() + d1, (double) pos.getY() + d2, (double) pos.getZ() + d3, 0.0F, 0.0F, 0.0F);
                }
            }
        }
    }
}
