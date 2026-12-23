package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A directional, waterloggable glass bulb toggled by redstone power.
 */
public class GlassBulbBlock extends Block implements SimpleWaterloggedBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    public GlassBulbBlock(Properties properties) {
        super(properties);
        registerDefaultState(getStateDefinition().any()
                .setValue(FACING, Direction.UP)
                .setValue(LIT, false)
                .setValue(WATERLOGGED, false)
                .setValue(POWERED, false)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, LIT, WATERLOGGED, POWERED);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);

        VoxelShape up = Shapes.join(Block.box(4, 2, 4, 12, 10, 12),
                Block.box(6, 0, 6, 10, 2, 10), BooleanOp.OR);
        VoxelShape down = Shapes.join(Block.box(4, 6, 4, 12, 14, 12),
                Block.box(6, 14, 6, 10, 16, 10), BooleanOp.OR);

        VoxelShape north = Shapes.join(Block.box(4, 4, 6, 12, 12, 14),
                Block.box(6, 6, 14, 10, 10, 16), BooleanOp.OR);
        VoxelShape south = Shapes.join(Block.box(4, 4, 2, 12, 12, 10),
                Block.box(6, 6, 0, 10, 10, 2), BooleanOp.OR);
        VoxelShape west = Shapes.join(Block.box(6, 4, 4, 14, 12, 12),
                Block.box(14, 6, 6, 16, 10, 10), BooleanOp.OR);
        VoxelShape east = Shapes.join(Block.box(2, 4, 4, 10, 12, 12),
                Block.box(0, 6, 6, 2, 10, 10), BooleanOp.OR);

        return switch (direction) {
            case DOWN -> down;
            case NORTH -> north;
            case SOUTH -> south;
            case WEST -> west;
            case EAST -> east;
            default -> up;
        };
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction direction = context.getClickedFace();
        return defaultBlockState().setValue(FACING, direction)
                .setValue(WATERLOGGED,
                        context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER);
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block,
                                BlockPos fromPos, boolean isMoving) {
        if (level instanceof ServerLevel serverLevel) {
            checkAndFlip(state, serverLevel, pos);
        }
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(LIT) && !level.hasNeighborSignal(pos)) {
            level.setBlock(pos, state.cycle(LIT), 2);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        super.animateTick(state, level, pos, random);
        if (state.getValue(LIT) && random.nextFloat() < 0.03F) {
            level.playLocalSound(pos, STSounds.GLASS_BULB_AMBIENT.get(), SoundSource.BLOCKS,
                    0.5F, Mth.lerp(level.random.nextFloat(), 0.95F, 1.05F), false);
        }
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState,
                                  LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (state.getValue(WATERLOGGED)) {
            world.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(world));
        }
        return super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (oldState.getBlock() != state.getBlock() && level instanceof ServerLevel serverLevel) {
            checkAndFlip(state, serverLevel, pos);
        }
    }

    public void checkAndFlip(BlockState state, ServerLevel level, BlockPos pos) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered != state.getValue(POWERED)) {
            BlockState updatedState = state;
            if (!state.getValue(POWERED)) {
                updatedState = state.cycle(LIT);
            }
            level.setBlock(pos, updatedState.setValue(POWERED, powered), 3);
            if (updatedState.getValue(LIT) && powered) {
                level.playSound(null, pos, STSounds.GLASS_BULB_ACTIVATE.get(), SoundSource.BLOCKS,
                        1.0F, Mth.lerp(level.random.nextFloat(), 0.9F, 1.1F));
            }
        }
    }
}
