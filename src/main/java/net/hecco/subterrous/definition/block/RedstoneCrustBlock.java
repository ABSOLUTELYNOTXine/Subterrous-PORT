package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public final class RedstoneCrustBlock extends StoneGrowthBlock {
    public static final BooleanProperty PULSING = BooleanProperty.create("pulsing");

    public RedstoneCrustBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState()
                .setValue(FACE, Direction.UP)
                .setValue(PULSING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, PULSING);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(PULSING) || random.nextFloat() >= 0.2F) {
            return;
        }

        Direction face = state.getValue(FACE);
        BlockPos adjacent = pos.relative(face);
        if (level.getBlockState(adjacent).isSolidRender(level, adjacent)) {
            return;
        }

        Direction.Axis axis = face.getAxis();
        for (int i = 0; i < random.nextInt(3) + 1; i++) {
            double x = axis == Direction.Axis.X
                    ? 0.5D + 0.5625D * face.getStepX()
                    : random.nextFloat();
            double y = axis == Direction.Axis.Y
                    ? 0.5D + 0.5625D * face.getStepY()
                    : random.nextFloat();
            double z = axis == Direction.Axis.Z
                    ? 0.5D + 0.5625D * face.getStepZ()
                    : random.nextFloat();

            level.addParticle(
                    STParticles.REDSTONE_GLEAM.get(),
                    pos.getX() + x, pos.getY() + y, pos.getZ() + z,
                    0.0D, 0.0D, 0.0D
            );
        }
    }
}
