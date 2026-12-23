package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.definition.block.entity.CalibratedDaylightDetectorBlockEntity;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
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
    private static final int DAY_LENGTH_TICKS = 24_000;
    private static final int TIME_SLOTS = 12;

    public static final IntegerProperty TIME = IntegerProperty.create("time", 0, TIME_SLOTS - 1);
    public static final BooleanProperty INVERTED = BlockStateProperties.INVERTED;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    private static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 6.0D, 16.0D);

    public CalibratedDaylightDetectorBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any()
                .setValue(TIME, 0).setValue(INVERTED, false).setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(TIME, INVERTED, POWERED);
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    @Override
    public boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (oldState.getBlock() != state.getBlock()) {
            updateSignalStrength(state, level, pos);
        }
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hitResult) {
        if (!player.mayBuild()) return InteractionResult.PASS;
        if (level.isClientSide) return InteractionResult.SUCCESS;

        BlockState updatedState;
        Direction face = hitResult.getDirection();
        if (face == Direction.NORTH || face == Direction.SOUTH) {
            double localX = hitResult.getLocation().x - pos.getX();
            double scaled = 16.0D * (face == Direction.NORTH ? 1.0D - localX : localX);
            updatedState = state.setValue(TIME, Mth.clamp((int) (scaled - 2.0D), 0, TIME_SLOTS - 1));
        } else {
            updatedState = state.cycle(INVERTED);
        }

        level.setBlock(pos, updatedState, Block.UPDATE_CLIENTS);
        level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, updatedState));
        updateSignalStrength(updatedState, level, pos);
        return InteractionResult.CONSUME;
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(
            Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (level.isClientSide || blockEntityType != STBlockEntities.CALIBRATED_DAYLIGHT_DETECTOR.get()) {
            return null;
        }
        return (tickLevel, tickPos, tickState, blockEntity) ->
                CalibratedDaylightDetectorBlockEntity.tick(
                        tickLevel, tickPos, tickState, (CalibratedDaylightDetectorBlockEntity) blockEntity);
    }

    @Override
    public int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction side) {
        return state.getValue(POWERED) ? 15 - getSkyLightDifference(level, pos) : 0;
    }

    private static int getSkyLightDifference(BlockGetter level, BlockPos pos) {
        if (level.getBlockEntity(pos) instanceof CalibratedDaylightDetectorBlockEntity blockEntity) {
            Level blockLevel = blockEntity.getLevel();
            if (blockLevel != null) {
                return 15 - blockLevel.getBrightness(LightLayer.SKY, pos) - blockLevel.getSkyDarken();
            }
        }
        return 0;
    }

    public static void updateSignalStrength(BlockState state, Level level, BlockPos pos) {
        int currentTimeSlot = (int) Math.floor((level.getDayTime() % DAY_LENGTH_TICKS) / 1_000.0D);
        if (state.getValue(INVERTED)) currentTimeSlot -= TIME_SLOTS;
        boolean shouldBePowered = state.getValue(TIME) == currentTimeSlot;
        if (state.getValue(POWERED) != shouldBePowered) {
            level.setBlock(pos, state.setValue(POWERED, shouldBePowered), Block.UPDATE_ALL);
        }
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CalibratedDaylightDetectorBlockEntity(pos, state);
    }
}
