package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.definition.block.state.NodeState;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntSupplier;

public class RedstoneNodeBlock extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final IntegerProperty POWER = BlockStateProperties.POWER;
    public static final EnumProperty<NodeState> NODE_STATE = EnumProperty.create("node_state", NodeState.class);

    public static final IntSupplier RANGE = () -> Services.CONFIG.getIntConfigValue("redstoneNodeRange");

    public RedstoneNodeBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACING, Direction.UP).setValue(POWER, 0).setValue(NODE_STATE, NodeState.RECEIVING));
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case DOWN -> Block.box(4, 6, 4, 12, 16, 12);
            case UP -> Block.box(4, 0, 4, 12, 10, 12);
            case NORTH -> Block.box(4, 4, 6, 12, 12, 16);
            case SOUTH -> Block.box(4, 4, 0, 12, 12, 10);
            case WEST -> Block.box(6, 4, 4, 16, 12, 12);
            case EAST -> Block.box(0, 4, 4, 10, 12, 12);
        };
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(FACING)) {
            case DOWN -> Block.box(4, 13, 4, 12, 16, 12);
            case UP -> Block.box(4, 0, 4, 12, 3, 12);
            case NORTH -> Block.box(4, 4, 13, 12, 12, 16);
            case SOUTH -> Block.box(4, 4, 0, 12, 12, 3);
            case WEST -> Block.box(13, 4, 4, 16, 12, 12);
            case EAST -> Block.box(0, 4, 4, 3, 12, 12);
        };
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos from, boolean moved) {
        if (!level.isClientSide() && !level.getBlockTicks().hasScheduledTick(pos, this)) {
            level.scheduleTick(pos, this, 2);
        }
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState old, boolean moved) {
        if (!level.isClientSide() && !old.is(this)) {
            level.scheduleTick(pos, this, 2);
            if (level instanceof ServerLevel level1) {
                BlockPos other = locateOtherNode(level, pos, state);
                if (other != null) {
                    for (int i = 0; i < 20; i++) {
                        double gaussian = Math.pow(level.random.nextGaussian(), 2)/4f;
                        Vec3 centerPos = pos.getCenter();
                        Direction direction = state.getValue(FACING);
                        level1.sendParticles(STParticles.REDSTONE_GLEAM.get(), centerPos.x() + Math.clamp(gaussian * direction.getStepX(), Math.min(direction.getStepX() * 4, 0), Math.max(direction.getStepX() * 4, 0)), centerPos.y() + Math.clamp(gaussian * direction.getStepY(), Math.min(direction.getStepY() * 4, 0), Math.max(direction.getStepY() * 4, 0)), centerPos.z() + Math.clamp(gaussian * direction.getStepZ(), Math.min(direction.getStepZ() * 4, 0), Math.max(direction.getStepZ() * 4, 0)), 1, 0.1f, 0.1f, 0.1f, 0.01f);
                    }
                }
            }
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWER) > 0 && state.getValue(NODE_STATE) != NodeState.LOCKED) {
            Vec3 position = pos.getCenter();
            level.addParticle(STParticles.TINTED_REDSTONE_GLEAM.get(), position.x + Mth.lerp(random.nextFloat(), -0.3f, 0.3f), position.y + Mth.lerp(random.nextFloat(), -0.3f, 0.3f), position.z + Mth.lerp(random.nextFloat(), -0.3f, 0.3f), state.getValue(POWER) / 15f, 0, 0);
        }
        super.animateTick(state, level, pos, random);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (placer instanceof ServerPlayer player) {
            BlockPos other = locateOtherNode(level, pos, state);
            if (other != null) {
                STDataRegistries.CriteriaTriggers.PLACE_REDSTONE_NODES.get().trigger(player);
            }
        }
    }

    private BlockPos locateOtherNode(Level level, BlockPos pos, BlockState state) {
        for (int i = 1; i <= RANGE.getAsInt(); i++) {
            BlockPos otherPos = pos.relative(state.getValue(FACING), i);
            if (level.hasChunkAt(otherPos)) {
                BlockState otherState = level.getBlockState(otherPos);
                if (!otherState.is(this)) continue;
                return otherState.is(this) && otherState.getValue(FACING) == state.getValue(FACING).getOpposite() ? otherPos : null;
            }
        }
        return null;
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        BlockPos otherPos = locateOtherNode(level, pos, state);
        BlockState otherState = otherPos != null ? level.getBlockState(otherPos) : null;
        int power = getInputPower(level, pos, state);
        int otherPower = otherState != null ? getInputPower(level, otherPos, otherState) : 0;

        resolveNodeState(level, pos, state, power, otherPower);
        if (otherPos != null) {
            resolveNodeState(level, otherPos, otherState, otherPower, power);
        }
    }

    private void resolveNodeState(ServerLevel level, BlockPos pos, BlockState state, int power, int otherPower) {
        NodeState nodeState;
        int newPower;

        if (power > 0 && otherPower > 0) {
            nodeState = NodeState.LOCKED;
            newPower = power;
        } else if (power > 0) {
            nodeState = NodeState.SENDING;
            newPower = power;
        } else {
            nodeState = NodeState.RECEIVING;
            newPower = otherPower;
        }

        if (!(state.getValue(NODE_STATE) == nodeState && state.getValue(POWER) == newPower)) {
            int oOutput = getSignalOutput(state);
            BlockState newState = state.setValue(NODE_STATE, nodeState).setValue(POWER, newPower);
            level.setBlock(pos, newState, 2);
            if (oOutput != getSignalOutput(newState)) {
                level.updateNeighborsAt(pos, this);
                for (Direction direction : Direction.values()) {
                    level.updateNeighborsAt(pos.relative(direction), this);
                }
            }
        }
        if (state.getValue(NODE_STATE) == NodeState.RECEIVING && state.getValue(POWER) > 0 && newPower == 0) {
            level.scheduleTick(pos, this, 2);
        }
        if (newPower > 0) {
            level.scheduleTick(pos, this, 2);
        }
    }

    private int getInputPower(Level level, BlockPos pos, BlockState state) {
        if (state.getValue(NODE_STATE) == NodeState.RECEIVING && state.getValue(POWER) > 0) return 0;
        return level.getBestNeighborSignal(pos);
    }

    private static int getSignalOutput(BlockState state) {
        return state.getValue(NODE_STATE) == NodeState.RECEIVING ? state.getValue(POWER) : 0;
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return direction == state.getValue(FACING).getOpposite() ? 0 : getSignalOutput(state);
    }

    @Override
    protected int getDirectSignal(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return direction == state.getValue(FACING) ? getSignalOutput(state) : 0;
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.is(newState.getBlock()) && !level.isClientSide) {
            BlockPos other = locateOtherNode(level, pos, state);
            if (other != null) {
                level.scheduleTick(other, this, 2);
            }
        }
        super.onRemove(state, level, pos, newState, moved);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, POWER, NODE_STATE);
        super.createBlockStateDefinition(builder);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return this.defaultBlockState().setValue(FACING, ctx.getClickedFace());
    }
}
