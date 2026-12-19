package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FaceAttachedHorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class InventoryNodeBlock extends FaceAttachedHorizontalDirectionalBlock {
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final BooleanProperty LOWER = BooleanProperty.create("lower");
    private final String color;

    public InventoryNodeBlock(Properties properties, String color) {
        super(properties);
        this.color = color;
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(POWERED, false).setValue(FACE, AttachFace.WALL).setValue(LOWER, false));
    }

    public String getColor() {
        return this.color;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos blockpos = pos.relative(getConnectedDirection(state).getOpposite());
        return !level.getBlockState(blockpos).getCollisionShape(level, blockpos).isEmpty();
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean lower = false;
        BlockState state = super.getStateForPlacement(context);
        if (state != null) {
            if (state.getValue(FACE) == AttachFace.WALL && context.getLevel().getBlockState(context.getClickedPos().relative(context.getClickedFace().getOpposite())).getBlock() instanceof AbstractChestBlock<?>) {
                lower = true;
            }
            return state.setValue(LOWER, lower);
        }
        return null;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        BlockPos container = tryGetContainer(pos, level);
        if (container != null) {
            BlockState containerState = level.getBlockState(container);
            BlockHitResult redirectedHit = new BlockHitResult(hitResult.getLocation(), hitResult.getDirection(), container, hitResult.isInside());
            return containerState.useWithoutItem(level, player, redirectedHit);
        }

        return super.useWithoutItem(state, level, pos, player, hitResult);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        this.updateNeighbours(state, level, pos);
        if (state.getValue(POWERED)) {
            level.scheduleTick(pos, this, 20 * 30);
        }
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWERED)) {
            level.setBlock(pos, state.setValue(POWERED, false), 3);
        }
        super.tick(state, level, pos, random);
    }

    private static BlockPos tryGetContainer(BlockPos pos, Level level) {
        BlockState state = level.getBlockState(pos);
        Direction dir;
        if (state.getValue(InventoryNodeBlock.FACE) == AttachFace.FLOOR) {
            dir = Direction.DOWN;
        } else if (state.getValue(InventoryNodeBlock.FACE) == AttachFace.WALL) {
            dir = state.getValue(InventoryNodeBlock.FACING).getOpposite();
        } else {
            dir = Direction.UP;
        }
        BlockPos containerPos = pos.relative(dir);
        BlockState containerState = level.getBlockState(containerPos);
        if (!containerState.is(STTags.BlockTags.INVENTORY_NODE_BLACKLIST) && level.getBlockEntity(containerPos) instanceof Container container) {
            return containerPos;
        }
        return null;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        switch (state.getValue(FACE)) {
            case FLOOR:
                return Block.box(3, 0, 3, 13, 2, 13);
            case WALL:
                if (state.getValue(LOWER)) {
                    return switch (state.getValue(FACING)) {
                        case EAST -> Block.box(-1, 2, 3, 1, 12, 13);
                        case WEST -> Block.box(15, 2, 3, 17, 12, 13);
                        case SOUTH -> Block.box(3, 2, -1, 13, 12, 1);
                        default -> Block.box(3, 2, 15, 13, 12, 17);
                    };
                } else {
                    return switch (state.getValue(FACING)) {
                        case EAST -> Block.box(0, 3, 3, 2, 13, 13);
                        case WEST -> Block.box(14, 3, 3, 16, 13, 13);
                        case SOUTH -> Block.box(3, 3, 0, 13, 13, 2);
                        default -> Block.box(3, 3, 14, 13, 13, 16);
                    };
                }
            case CEILING:
            default:
                return Block.box(3, 14, 3, 13, 16, 13);
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWERED)) {
            Vec3 particlePos;
            Vec3 particlePos2;
            Direction facing = state.getValue(FACING);
            boolean ew = facing == Direction.EAST || facing == Direction.WEST;
            switch (state.getValue(FACE)) {
                case CEILING -> {
                    if (ew) {
                        particlePos = new Vec3(pos.getX() + (12/16f), pos.getY() + (14/16f), pos.getZ() + (8/16f));
                        particlePos2 = new Vec3(pos.getX() + (4/16f), pos.getY() + (14/16f), pos.getZ() + (8/16f));
                    } else {
                        particlePos = new Vec3(pos.getX() + (8/16f), pos.getY() + (14/16f), pos.getZ() + (12/16f));
                        particlePos2 = new Vec3(pos.getX() + (8/16f), pos.getY() + (14/16f), pos.getZ() + (4/16f));
                    }
                }
                case WALL -> {
                    switch (facing) {
                        case EAST -> {
                            particlePos = new Vec3(pos.getX() + (2/16f), pos.getY() + (4/16f), pos.getZ() + (8/16f));
                            particlePos2 = new Vec3(pos.getX() + (2/16f), pos.getY() + (12/16f), pos.getZ() + (8/16f));
                        }
                        case WEST -> {
                            particlePos = new Vec3(pos.getX() + (14/16f), pos.getY() + (4/16f), pos.getZ() + (8/16f));
                            particlePos2 = new Vec3(pos.getX() + (14/16f), pos.getY() + (12/16f), pos.getZ() + (8/16f));
                        }
                        case SOUTH -> {
                            particlePos = new Vec3(pos.getX() + (8/16f), pos.getY() + (4/16f), pos.getZ() + (2/16f));
                            particlePos2 = new Vec3(pos.getX() + (8/16f), pos.getY() + (12/16f), pos.getZ() + (2/16f));
                        }
                        default -> {
                            particlePos = new Vec3(pos.getX() + (8/16f), pos.getY() + (4/16f), pos.getZ() + (14/16f));
                            particlePos2 = new Vec3(pos.getX() + (8/16f), pos.getY() + (12/16f), pos.getZ() + (14/16f));
                        }
                    }
                }
                default -> {
                    if (ew) {
                        particlePos = new Vec3(pos.getX() + (12/16f), pos.getY() + (2/16f), pos.getZ() + (8/16f));
                        particlePos2 = new Vec3(pos.getX() + (4/16f), pos.getY() + (2/16f), pos.getZ() + (8/16f));
                    } else {
                        particlePos = new Vec3(pos.getX() + (8/16f), pos.getY() + (2/16f), pos.getZ() + (12/16f));
                        particlePos2 = new Vec3(pos.getX() + (8/16f), pos.getY() + (2/16f), pos.getZ() + (4/16f));
                    }
                }
            }
            level.addParticle(STParticles.REDSTONE_GLEAM.get(), particlePos.x + ((random.nextFloat()/4)-0.125),particlePos.y + ((random.nextFloat()/4)-0.125), particlePos.z + ((random.nextFloat()/4)-0.125), (random.nextFloat()-0.5)/20, (random.nextFloat()-0.5)/20, (random.nextFloat()-0.5)/20);
            level.addParticle(STParticles.REDSTONE_GLEAM.get(), particlePos2.x + ((random.nextFloat()/4)-0.125),particlePos2.y + ((random.nextFloat()/4)-0.125), particlePos2.z + ((random.nextFloat()/4)-0.125), (random.nextFloat()-0.5)/20, (random.nextFloat()-0.5)/20, (random.nextFloat()-0.5)/20);
        }
        super.animateTick(state, level, pos, random);
    }

    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!isMoving && !state.is(newState.getBlock())) {
            if (state.getValue(POWERED)) {
                this.updateNeighbours(state, level, pos);
            }

            super.onRemove(state, level, pos, newState, isMoving);
        }

    }

    protected int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return blockState.getValue(POWERED) ? 15 : 0;
    }

    protected int getDirectSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        return blockState.getValue(POWERED) && getConnectedDirection(blockState) == side ? 15 : 0;
    }

    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    private void updateNeighbours(BlockState state, Level level, BlockPos pos) {
        level.updateNeighborsAt(pos, this);
        level.updateNeighborsAt(pos.relative(getConnectedDirection(state).getOpposite()), this);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, FACING, POWERED, LOWER);
    }

    @Override
    protected MapCodec<? extends FaceAttachedHorizontalDirectionalBlock> codec() {
        return null;
    }
}
