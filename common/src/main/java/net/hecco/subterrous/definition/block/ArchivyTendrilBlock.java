package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ArchivyTendrilBlock extends BushBlock {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty END = BooleanProperty.create("end");

    public static final MapCodec<ArchivyTendrilBlock> CODEC = ArchivyTendrilBlock.simpleCodec(ArchivyTendrilBlock::new);

    public ArchivyTendrilBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(END, true));
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return CODEC;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return Block.box(0, 6, 0, 16, 10, 16);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (context.isAbove(Block.box(0, 6, 0, 16, 10, 16), pos, false)) {
            return Block.box(0, 6, 0, 16, 10, 16);
        } else {
            return Shapes.empty();
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING, END);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState blockState = this.defaultBlockState();
        LevelReader worldView = ctx.getLevel();
        BlockPos blockPos = ctx.getClickedPos();
        Direction[] directions = ctx.getNearestLookingDirections();
        Direction[] var7 = directions;
        int var8 = directions.length;

        for(int var9 = 0; var9 < var8; ++var9) {
            Direction direction = var7[var9];
            if (direction.getAxis().isHorizontal()) {
                Direction direction2 = direction.getOpposite();
                blockState = blockState.setValue(FACING, direction2);
                if (blockState.canSurvive(worldView, blockPos)) {
                    if (worldView.getBlockState(blockPos.relative(blockState.getValue(FACING))).getBlock() == this && worldView.getBlockState(blockPos.relative(blockState.getValue(FACING))).getValue(FACING) == blockState.getValue(FACING)) {
                        blockState = blockState.setValue(END, false);
                    }
                    return blockState;
                }
            }
        }

        return null;
    }

//    @Override
//    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
//        return world.getBlockState(pos.relative((state.getValue(FACING)).getOpposite())).isSolid() ||
//                (world.getBlockState(pos.relative((state.getValue(FACING)).getOpposite())) == STBlocks.ARCHIVY_TENDRIL.get().defaultBlockState().setValue(END, true).setValue(FACING, state.getValue(FACING)));
//    }
//
//    @Override
//    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
//        if (direction == state.getValue(FACING).getOpposite() && !state.canSurvive(world, pos)) {
//            return Blocks.AIR.defaultBlockState();
//        } else if (world.getBlockState(pos.relative(state.getValue(FACING))).getBlock() == STBlocks.ARCHIVY_TENDRIL) {
//            return state.setValue(END, false);
//        } else if (!state.getValue(END)) {
//            return state.setValue(END, true);
//        }
//        return direction == state.getValue(FACING).getOpposite() && !state.canSurvive(world, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, world, pos, neighborPos);
//    }
}

