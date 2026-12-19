package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.definition.block.entity.CalibratedDaylightDetectorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class CalibratedDaylightDetectorBlock extends BaseEntityBlock {
    private static final int DAY = 24000;

    public static final IntegerProperty TIME = IntegerProperty.create("time", 0, 11);
    public static final BooleanProperty INVERTED = BlockStateProperties.INVERTED;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public CalibratedDaylightDetectorBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(TIME, 0).setValue(INVERTED, false).setValue(POWERED, false));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(CalibratedDaylightDetectorBlock::new);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TIME, INVERTED, POWERED);
    }

    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        updateSignalStrength(state, level, pos);
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Block.box(0.0F, 0.0F, 0.0F, 16.0F, 6.0F, 16.0F);
    }

    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (player.mayBuild()) {
            if (level.isClientSide) {
                return InteractionResult.SUCCESS;
            } else {
                if (hitResult.getDirection() == Direction.NORTH || hitResult.getDirection() == Direction.SOUTH) {
                    double x = 16 * (hitResult.getDirection() == Direction.NORTH ? 1-(hitResult.getLocation().x - pos.getX()) : (hitResult.getLocation().x - pos.getX()));
                    BlockState blockstate = state.setValue(TIME, (int) Math.clamp(x - 2, 0, 11));
                    level.setBlock(pos, blockstate, 2);
                    level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockstate));
                    updateSignalStrength(blockstate, level, pos);
                    return InteractionResult.SUCCESS;
                } else {
                    BlockState blockstate = state.cycle(INVERTED);
                    level.setBlock(pos, blockstate, 2);
                    level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, blockstate));
                    updateSignalStrength(blockstate, level, pos);
                    return InteractionResult.SUCCESS;
                }
            }
        } else {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return !level.isClientSide ? (level1, pos, state1, type1)
                -> CalibratedDaylightDetectorBlockEntity.tick(level1, pos, state1, (CalibratedDaylightDetectorBlockEntity) type1) : null;
    }

    protected int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return blockState.getValue(POWERED) ? 15 - checkSkyZoning(blockAccess, pos, blockState) : 0;
    }

    private static int checkSkyZoning(BlockGetter getter, BlockPos pos, BlockState state) {
        if (getter.getBlockEntity(pos) instanceof CalibratedDaylightDetectorBlockEntity entity) {
            Level level = entity.getLevel();
            if (level != null) return (15 - level.getBrightness(LightLayer.SKY, pos) - level.getSkyDarken());
        }
        return 0;
    }

    public static void updateSignalStrength(BlockState state, Level level, BlockPos pos) {
        int time = (int) Math.floor((level.getDayTime() % DAY) / 1000d); //should be how many total units there are, for 12 settings there should be 24 for example so divide 24000 by 1000
        if (state.getValue(INVERTED)) time -= 12;

        if (state.getValue(TIME) == time) {
            if (!state.getValue(POWERED)) {
                level.setBlock(pos, state.setValue(POWERED, true), Block.UPDATE_ALL);
            }
        } else {
            level.setBlock(pos, state.setValue(POWERED, false), Block.UPDATE_ALL);
        }
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new CalibratedDaylightDetectorBlockEntity(blockPos, blockState);
    }
}
