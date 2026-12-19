package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class RedstoneCrustBlock extends StoneGrowthBlock {
    public static final BooleanProperty PULSING = STProperties.PULSING;
    public RedstoneCrustBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACE, Direction.UP).setValue(PULSING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, PULSING);
    }

    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING)) {
            world.setBlockAndUpdate(pos, state.setValue(PULSING, false));
        } else {
            world.setBlockAndUpdate(pos, state.setValue(PULSING, true));
            world.scheduleTick(pos, this, random.nextIntBetweenInclusive(10, 15));
        }
        super.tick(state, world, pos, random);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING) && Services.CONFIG.getBoolConfigValue("redstoneCrystalPulseParticles")) {
            BlockPos blockPos = pos.relative(state.getValue(FACE));
            if (!world.getBlockState(blockPos).isSolidRender(world, blockPos)) {
                Direction.Axis axis = state.getValue(FACE).getAxis();
                for (int i = 0; i < random.nextIntBetweenInclusive(1, 3); i++) {
                    double e = random.nextFloat();
                    double f = axis == Direction.Axis.Y ? 0.5 + 0.5625 * (double) state.getValue(FACE).getStepY() : (double) random.nextFloat();
                    double g = random.nextFloat();
                    world.addParticle(STParticles.REDSTONE_GLEAM.get(), (double) pos.getX() + e, (double) pos.getY() + f, (double) pos.getZ() + g, world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1), 0.05f * world.random.nextFloat() * (state.getValue(FACE) == Direction.UP ? 1 : -1), world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1));
                }
            }
        }
        super.animateTick(state, world, pos, random);
    }
}
