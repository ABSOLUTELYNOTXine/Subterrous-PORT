package net.hecco.subterrous.definition.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class RodBlock extends Block {
    public static final BooleanProperty X = BooleanProperty.create("x");
    public static final BooleanProperty Y = BooleanProperty.create("y");
    public static final BooleanProperty Z = BooleanProperty.create("z");
    public static final Map<Direction.Axis, BooleanProperty> AXIS_TO_PROPERTY = new HashMap<>();
    public RodBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(X, false).setValue(Y, true).setValue(Z, false));
        AXIS_TO_PROPERTY.put(Direction.Axis.X, X);
        AXIS_TO_PROPERTY.put(Direction.Axis.Y, Y);
        AXIS_TO_PROPERTY.put(Direction.Axis.Z, Z);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        VoxelShape shape = Shapes.empty();
        if (state.getValue(Y)) {
            shape = Shapes.or(shape, Block.box(6.5, 0, 6.5, 9.5, 16, 9.5));
        }
        if (state.getValue(X)) {
            shape = Shapes.or(shape, Block.box(0, 6.5, 6.5, 16, 9.5, 9.5));
        }
        if (state.getValue(Z)) {
            shape = Shapes.or(shape, Block.box(6.5, 6.5, 0, 9.5, 9.5, 16));
        }
        if (shape.isEmpty()) {
            shape = Shapes.block();
        }
        return shape;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(X, Y, Z);
    }

    @Override
    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return !context.isSecondaryUseActive() && context.getItemInHand().is(this.asItem()) && !state.getValue(AXIS_TO_PROPERTY.get(context.getClickedFace().getAxis()));
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction.Axis side = ctx.getClickedFace().getAxis();
        BlockState blockState = ctx.getLevel().getBlockState(ctx.getClickedPos());
        if (blockState.is(this)) {
            return blockState.setValue(AXIS_TO_PROPERTY.get(side), true);
        } else {
            return this.defaultBlockState().setValue(X, side == Direction.Axis.X).setValue(Y, side == Direction.Axis.Y).setValue(Z, side == Direction.Axis.Z);
        }
    }
}
