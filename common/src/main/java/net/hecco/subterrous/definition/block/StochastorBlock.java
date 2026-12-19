package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.StochastorBlockEntity;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.ComparatorMode;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StochastorBlock extends DiodeBlock implements EntityBlock {
    public static final BooleanProperty FRONT = BooleanProperty.create("front");
    public static final BooleanProperty LEFT = BooleanProperty.create("left");
    public static final BooleanProperty RIGHT = BooleanProperty.create("right");

    public StochastorBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(FACING, Direction.NORTH)
                .setValue(POWERED, false)
                .setValue(FRONT, true)
                .setValue(LEFT, true)
                .setValue(RIGHT, true)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, POWERED, FRONT, LEFT, RIGHT);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        float f;
        Direction facing = state.getValue(FACING);
        Direction hitDirection = hit.getDirection();
        if (hitDirection == Direction.UP || hitDirection == Direction.DOWN) {
            Vec3 hitLocation = hit.getLocation().subtract(pos.getX(), pos.getY(), pos.getZ());
            double front = switch (facing) {
                case NORTH -> hitLocation.z;
                case SOUTH -> 1.0D - hitLocation.z;
                case WEST -> hitLocation.x;
                case EAST -> 1.0D - hitLocation.x;
                default -> 0.0D;
            };

            double left = switch (facing) {
                case NORTH -> hitLocation.x;
                case SOUTH -> 1.0D - hitLocation.x;
                case WEST -> 1.0D - hitLocation.z;
                case EAST -> hitLocation.z;
                default -> 0.0D;
            };

            if (front > 0.66D) {
                state = state.setValue(FRONT, !state.getValue(FRONT));
                f = state.getValue(FRONT) ? 0.55f : 0.5f;
            } else if (left < 0.5D) {
                state = state.setValue(RIGHT, !state.getValue(RIGHT));
                f = state.getValue(RIGHT) ? 0.55f : 0.5f;
            } else {
                state = state.setValue(LEFT, !state.getValue(LEFT));
                f = state.getValue(LEFT) ? 0.55f : 0.5f;
            }
        } else if (hitDirection == facing) {
            state = state.setValue(FRONT, !state.getValue(FRONT));
            f = state.getValue(FRONT) ? 0.55f : 0.5f;
        } else if (hitDirection == facing.getCounterClockWise()) {
            state = state.setValue(LEFT, !state.getValue(LEFT));
            f = state.getValue(LEFT) ? 0.55f : 0.5f;
        } else if (hitDirection == facing.getClockWise()) {
            state = state.setValue(RIGHT, !state.getValue(RIGHT));
            f = state.getValue(RIGHT) ? 0.55f : 0.5f;
        } else {
            return InteractionResult.PASS;
        }
        evalSignals(level, pos, state);
        level.playSound(player, pos, STSounds.STOCHASTOR_CLICK.get(), SoundSource.BLOCKS, 0.3F, f);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter blockAccess, BlockPos pos, Direction side) {
        if (!(Boolean) state.getValue(POWERED)) return 0;
        if (!(blockAccess.getBlockEntity(pos) instanceof StochastorBlockEntity entity)) return 0;
        Direction facing = state.getValue(FACING);
        if (state.getValue(LEFT) && side == facing.getCounterClockWise()) {
            return entity.leftPowerOutput;
        }
        if (state.getValue(FRONT) && side == facing) {
            return entity.centerPowerOutput;
        }
        if (state.getValue(RIGHT) && side == facing.getClockWise()) {
            return entity.rightPowerOutput;
        }
        return 0;
    }

    @Override
    protected void checkTickOnNeighbor(Level level, BlockPos pos, BlockState state) {
        if (state.getValue(POWERED) != shouldTurnOn(level, pos, state)) {
            evalSignals(level, pos, state);
        }
    }

    private void evalSignals(Level level, BlockPos pos, BlockState state) {
        if (shouldTurnOn(level, pos, state)) {
            List<Direction> selectedFaces = new ArrayList<>();

            if (state.getValue(FRONT)) selectedFaces.add(Direction.NORTH);
            if (state.getValue(LEFT)) selectedFaces.add(Direction.NORTH.getCounterClockWise());
            if (state.getValue(RIGHT)) selectedFaces.add(Direction.NORTH.getClockWise());

            BlockState newState = state;

            Collections.shuffle(selectedFaces);

            if (level.getBlockEntity(pos) instanceof StochastorBlockEntity entity && !selectedFaces.isEmpty()) {
                int signal = this.getInputSignal(level, pos, state);
                int parts = selectedFaces.size();
                int[] weights = new int[parts];
                float sum = 0;

                int signalLeft = signal;

                for (int i = 0; i < parts; i++) {
                    weights[i] = level.random.nextIntBetweenInclusive(0, 100);
                    sum += weights[i];
                }

                for (int i = 0; i < parts; i++) {
                    if (i == parts - 1) {
                        entity.setValueFromName(selectedFaces.get(i), signalLeft);
                    } else {
                        int dirSignal = Math.round(signal * (weights[i] / sum));
                        entity.setValueFromName(selectedFaces.get(i), dirSignal);
                        signalLeft -= dirSignal;
                    }
                }
                entity.setChanged();
            }
            newState = newState.setValue(POWERED, true);
            level.setBlock(pos, newState, 3);
        } else {
            BlockState newState = state.setValue(POWERED, false);
            level.setBlock(pos, newState, 3);
            this.updateNeighborsInFront(level, pos, newState);
        }
    }

    @Override
    protected MapCodec<? extends DiodeBlock> codec() {
        return simpleCodec(StochastorBlock::new);
    }

    @Override
    protected int getDelay(BlockState blockState) {
        return 2;
    }

    public BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        return direction == Direction.DOWN && !this.canSurviveOn(level, neighborPos, neighborState) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, level, pos, neighborPos);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new StochastorBlockEntity(blockPos, blockState);
    }
}
