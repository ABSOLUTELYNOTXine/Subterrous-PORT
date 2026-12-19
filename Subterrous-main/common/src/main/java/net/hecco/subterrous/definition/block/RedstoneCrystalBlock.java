package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class RedstoneCrystalBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final IntegerProperty PULSE_POWER = IntegerProperty.create("pulse_power", 0, 3);
    public RedstoneCrystalBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACING, Direction.UP).setValue(PULSE_POWER, 0));
    }

    @Override
    protected MapCodec<? extends DirectionalBlock> codec() {
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PULSE_POWER);
    }

    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getClickedFace());
    }
    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSE_POWER) == 2) {
            BlockState blockState = world.getBlockState(pos.relative(state.getValue(FACING)));
            if (blockState.is(STBlocks.REDSTONE_CLUSTER.get()) || blockState.is(STBlocks.REDSTONE_BUDS.get())) {
                if (world.getBlockState(pos.relative(state.getValue(FACING))).getValue(STProperties.VERTICAL_FACE) == state.getValue(FACING) && !blockState.getValue(STProperties.PULSING)) {
                    world.scheduleTick(pos.relative(state.getValue(FACING)), blockState.getBlock(), 1);
                }
            }
        }
        if (state.getValue(PULSE_POWER) == 0) {
            BlockState blockState = world.getBlockState(pos.relative(state.getValue(FACING)));
            if (blockState.is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get()) && blockState.getValue(FACING) == state.getValue(BlockStateProperties.FACING)) {
                world.scheduleTick(pos.relative(state.getValue(FACING)), this, 4);
            }
            world.scheduleTick(pos, this, 6);

            world.setBlockAndUpdate(pos, state.setValue(PULSE_POWER, nextPower(world, pos)));
        } else {
            if (state.getValue(PULSE_POWER) - 1 != 0) {
                world.scheduleTick(pos, this, 8);
            }
            world.setBlockAndUpdate(pos, state.setValue(PULSE_POWER, Math.max(state.getValue(PULSE_POWER) - 1, 0)));
        }
        super.tick(state, world, pos, random);
    }

    public static int nextPower(Level world, BlockPos pos) {
        int power = 3;
        BlockState state = world.getBlockState(pos);
        if (world.getBlockState(pos.relative(state.getValue(BlockStateProperties.FACING).getOpposite())).is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get()) && world.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).getValue(BlockStateProperties.FACING) == state.getValue(BlockStateProperties.FACING)) {
            int lastPower = world.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).getValue(PULSE_POWER);
            power = world.random.nextFloat() < 0.3f ? lastPower - 1 : lastPower;
        }
        return Math.max(power, 0);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSE_POWER) > 0 && Services.CONFIG.getBoolConfigValue("redstoneCrystalPulseParticles")) {
            for (Direction direction : UPDATE_SHAPE_ORDER) {
                if (random.nextFloat() < (float) state.getValue(PULSE_POWER) / 4) {
                    BlockPos blockPos = pos.relative(direction);
                    if (!world.getBlockState(blockPos).isSolidRender(world, blockPos)) {
                        Direction.Axis axis = direction.getAxis();
                        double e = axis == Direction.Axis.X ? 0.5 + 0.5625 * (double) direction.getStepX() : (double) random.nextFloat();
                        double f = axis == Direction.Axis.Y ? 0.5 + 0.5625 * (double) direction.getStepY() : (double) random.nextFloat();
                        double g = axis == Direction.Axis.Z ? 0.5 + 0.5625 * (double) direction.getStepZ() : (double) random.nextFloat();
                        world.addParticle(STParticles.REDSTONE_GLEAM.get(), (double) pos.getX() + e, (double) pos.getY() + f, (double) pos.getZ() + g, world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1), state.getValue(FACING) == Direction.DOWN ? -0.1f : 0.1f * world.random.nextFloat(), world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1));
                    }
                }
            }
        }
        super.animateTick(state, world, pos, random);
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter world, BlockPos pos, Direction direction) {
        return direction == state.getValue(FACING) || direction == state.getValue(FACING).getOpposite() ? 8 : 0;
    }
}
