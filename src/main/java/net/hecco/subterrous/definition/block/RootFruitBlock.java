package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class RootFruitBlock extends BushBlock implements BonemealableBlock {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
    public static final DirectionProperty FACING = BlockStateProperties.FACING;

    private static final VoxelShape[] UP_SHAPES = {
            Block.box(6, 0, 6, 10, 4, 10),
            Block.box(6, 0, 6, 10, 6, 10),
            Block.box(5, 0, 5, 11, 8, 11),
            Block.box(4, 0, 4, 12, 9, 12)
    };
    private static final VoxelShape[] DOWN_SHAPES = {
            Block.box(6, 12, 6, 10, 16, 10),
            Block.box(6, 10, 6, 10, 16, 10),
            Block.box(5, 8, 5, 11, 16, 11),
            Block.box(4, 7, 4, 12, 16, 12)
    };
    private static final VoxelShape[] NORTH_SHAPES = {
            Block.box(6, 6, 12, 10, 10, 16),
            Block.box(6, 6, 10, 10, 10, 16),
            Block.box(5, 5, 8, 11, 11, 16),
            Block.box(4, 4, 7, 12, 12, 16)
    };
    private static final VoxelShape[] EAST_SHAPES = {
            Block.box(0, 6, 6, 4, 10, 10),
            Block.box(0, 6, 6, 6, 10, 10),
            Block.box(0, 5, 5, 8, 11, 11),
            Block.box(0, 4, 4, 9, 12, 12)
    };
    private static final VoxelShape[] SOUTH_SHAPES = {
            Block.box(6, 6, 0, 10, 10, 4),
            Block.box(6, 6, 0, 10, 10, 6),
            Block.box(5, 5, 0, 11, 11, 8),
            Block.box(4, 4, 0, 12, 12, 9)
    };
    private static final VoxelShape[] WEST_SHAPES = {
            Block.box(12, 6, 6, 16, 10, 10),
            Block.box(10, 6, 6, 16, 10, 10),
            Block.box(8, 5, 5, 16, 11, 11),
            Block.box(7, 4, 4, 16, 12, 12)
    };

    public RootFruitBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(AGE, 0).setValue(FACING, Direction.UP));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int age = state.getValue(AGE);
        return switch (state.getValue(FACING)) {
            case UP -> UP_SHAPES[age];
            case DOWN -> DOWN_SHAPES[age];
            case NORTH -> NORTH_SHAPES[age];
            case EAST -> EAST_SHAPES[age];
            case SOUTH -> SOUTH_SHAPES[age];
            case WEST -> WEST_SHAPES[age];
        };
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AGE, FACING);
    }

    @Override
    public BlockState updateShape(
            BlockState state,
            Direction direction,
            BlockState neighborState,
            LevelAccessor level,
            BlockPos pos,
            BlockPos neighborPos
    ) {
        Direction supportDirection = state.getValue(FACING).getOpposite();
        if (direction == supportDirection
                && !neighborState.isFaceSturdy(level, neighborPos, state.getValue(FACING))) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction facing = state.getValue(FACING);
        BlockPos supportPos = pos.relative(facing.getOpposite());
        return level.getBlockState(supportPos).isFaceSturdy(level, supportPos, facing);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!isFullyGrown(state) && random.nextFloat() < 0.2F) {
            level.setBlock(pos, state.cycle(AGE), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean isClient) {
        return !isFullyGrown(state);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return !isFullyGrown(state);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (!isFullyGrown(state)) {
            level.setBlock(pos, state.cycle(AGE), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public ItemStack getCloneItemStack(BlockGetter level, BlockPos pos, BlockState state) {
        return new ItemStack(STItems.ROOT_FRUIT.get());
    }

    private static boolean isFullyGrown(BlockState state) {
        return state.getValue(AGE) == 3;
    }
}
