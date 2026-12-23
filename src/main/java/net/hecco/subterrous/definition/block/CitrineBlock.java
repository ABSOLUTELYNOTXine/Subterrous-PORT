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

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        RandomSource levelRandom = level.random;
        if (levelRandom.nextFloat() >= 0.2F) {
            return;
        }

        for (Direction direction : Direction.values()) {
            BlockPos adjacent = pos.relative(direction);
            if (level.getBlockState(adjacent).isSolidRender(level, adjacent)) {
                continue;
            }

            Direction.Axis axis = direction.getAxis();
            double x = axis == Direction.Axis.X
                    ? 0.5D + 0.5625D * direction.getStepX()
                    : levelRandom.nextFloat();
            double y = axis == Direction.Axis.Y
                    ? 0.5D + 0.5625D * direction.getStepY()
                    : levelRandom.nextFloat();
            double z = axis == Direction.Axis.Z
                    ? 0.5D + 0.5625D * direction.getStepZ()
                    : levelRandom.nextFloat();

            level.addParticle(
                    STParticles.CITRINE_GLIMMER.get(),
                    pos.getX() + x,
                    pos.getY() + y,
                    pos.getZ() + z,
                    0.0D, 0.0D, 0.0D
            );
        }
    }
}
