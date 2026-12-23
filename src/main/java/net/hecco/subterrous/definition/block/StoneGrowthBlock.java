package net.hecco.subterrous.definition.block;

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

public class StoneGrowthBlock extends Block {
    public static final DirectionProperty FACE = DirectionProperty.create("face", Direction.UP, Direction.DOWN);

    public StoneGrowthBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACE, Direction.UP));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace() == Direction.DOWN ? Direction.DOWN : Direction.UP;
        return defaultBlockState().setValue(FACE, face);
    }
}
