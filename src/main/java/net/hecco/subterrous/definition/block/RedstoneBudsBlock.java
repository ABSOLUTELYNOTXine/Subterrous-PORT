package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class RedstoneBudsBlock extends Block {
    public static final BooleanProperty PULSING = BooleanProperty.create("pulsing");
    public static final net.minecraft.world.level.block.state.properties.DirectionProperty FACE =
            StoneGrowthBlock.FACE;
    private static final VoxelShape UP_SHAPE = Block.box(2, 0, 2, 14, 4, 14);
    private static final VoxelShape DOWN_SHAPE = Block.box(2, 12, 2, 14, 16, 14);

    public RedstoneBudsBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACE, Direction.UP).setValue(PULSING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, PULSING);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(FACE) == Direction.UP ? UP_SHAPE : DOWN_SHAPE;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction face = state.getValue(FACE);
        BlockPos supportPos = pos.relative(face.getOpposite());
        return level.getBlockState(supportPos).isFaceSturdy(level, supportPos, face);
    }

    @Override
    public BlockState updateShape(
            BlockState state, Direction direction, BlockState neighborState,
            net.minecraft.world.level.LevelAccessor level, BlockPos pos, BlockPos neighborPos
    ) {
        Direction supportDirection = state.getValue(FACE).getOpposite();
        if (direction == supportDirection && !neighborState.isFaceSturdy(level, neighborPos, state.getValue(FACE))) {
            return net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
        }
        return super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING) && random.nextBoolean()) {
            level.addParticle(
                    STParticles.REDSTONE_SPARK.get(),
                    pos.getX() + 0.2D + random.nextFloat() * 0.6D,
                    pos.getY() + 0.2D + random.nextFloat() * 0.6D,
                    pos.getZ() + 0.2D + random.nextFloat() * 0.6D,
                    0.0D, 0.0D, 0.0D
            );
        }
    }
}
