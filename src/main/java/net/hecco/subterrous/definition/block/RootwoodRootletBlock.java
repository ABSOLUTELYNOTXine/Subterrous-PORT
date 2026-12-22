package net.hecco.subterrous.definition.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import javax.annotation.Nullable;

public final class RootwoodRootletBlock extends BushBlock implements BonemealableBlock {
    public static final BooleanProperty CEILING = BooleanProperty.create("ceiling");

    private final net.minecraft.world.level.block.grower.AbstractTreeGrower generator;
    private final net.minecraft.world.level.block.grower.AbstractTreeGrower ceilingGenerator;

    public RootwoodRootletBlock(
            net.minecraft.world.level.block.grower.AbstractTreeGrower generator,
            net.minecraft.world.level.block.grower.AbstractTreeGrower ceilingGenerator,
            Properties properties
    ) {
        super(properties);
        this.generator = generator;
        this.ceilingGenerator = ceilingGenerator;
        registerDefaultState(stateDefinition.any().setValue(CEILING, false));
    }

    public void generate(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
        if (state.getValue(CEILING)) {
            if (ceilingGenerator.growTree(level, level.getChunkSource().getGenerator(), pos, state, random)) {
                level.setBlockAndUpdate(pos, net.hecco.subterrous.registry.content.STBlocks.ROOTWOOD
                        .getBlock("rootwood_log").get().defaultBlockState());
            }
            return;
        }

        generator.growTree(level, level.getChunkSource().getGenerator(), pos, state, random);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return state.getValue(CEILING)
                ? Block.box(2.0D, 4.0D, 2.0D, 14.0D, 16.0D, 14.0D)
                : Block.box(2.0D, 0.0D, 2.0D, 14.0D, 12.0D, 14.0D);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CEILING);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        BlockPos floorSupport = pos.below();
        if (!level.getBlockState(floorSupport).isFaceSturdy(level, floorSupport, Direction.UP)) {
            level.setBlockAndUpdate(pos, state.setValue(CEILING, true));
        }
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction clickedFace = context.getClickedFace();
        BlockPos clickedPos = context.getClickedPos();
        boolean ceiling = clickedFace == Direction.DOWN
                || (clickedFace != Direction.UP
                && context.getClickLocation().y - clickedPos.getY() > 0.5D);
        return defaultBlockState().setValue(CEILING, ceiling);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        Direction supportFace = state.getValue(CEILING) ? Direction.DOWN : Direction.UP;
        BlockPos supportPos = pos.relative(supportFace.getOpposite());
        return level.getBlockState(supportPos).isFaceSturdy(level, supportPos, supportFace);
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
        Direction supportFace = state.getValue(CEILING) ? Direction.DOWN : Direction.UP;
        if (direction == supportFace.getOpposite()
                && !neighborState.isFaceSturdy(level, neighborPos, supportFace)) {
            return Blocks.AIR.defaultBlockState();
        }
        return state;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean isClient) {
        return true;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return random.nextFloat() < 0.2F;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        generate(level, pos, state, random);
    }
}
