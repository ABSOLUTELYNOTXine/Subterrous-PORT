package net.hecco.subterrous.definition.block;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.function.Function;

public class RedstoneCrystallitesBlock extends Block {
    private static final VoxelShape UP_SHAPE = Block.box(0.0, 15.0, 0.0, 16.0, 16.0, 16.0);
    private static final VoxelShape DOWN_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
    private static final VoxelShape EAST_SHAPE = Block.box(0.0, 0.0, 0.0, 1.0, 16.0, 16.0);
    private static final VoxelShape WEST_SHAPE = Block.box(15.0, 0.0, 0.0, 16.0, 16.0, 16.0);
    private static final VoxelShape SOUTH_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 1.0);
    private static final VoxelShape NORTH_SHAPE = Block.box(0.0, 0.0, 15.0, 16.0, 16.0, 16.0);
    private static final Map<Direction, BooleanProperty> FACING_PROPERTIES;
    private static final Map SHAPES_FOR_DIRECTIONS;
    protected static final Direction[] DIRECTIONS;
    private final ImmutableMap<BlockState, VoxelShape> SHAPES;
    private final boolean hasAllHorizontalDirections;
    private final boolean canMirrorX;
    private final boolean canMirrorZ;
    public RedstoneCrystallitesBlock(BlockBehaviour.Properties settings) {
        super(settings);
        this.registerDefaultState(withAllDirections(this.stateDefinition));
        this.SHAPES = this.getShapeForEachState(RedstoneCrystallitesBlock::getShapeForState);
        this.hasAllHorizontalDirections = Direction.Plane.HORIZONTAL.stream().allMatch(this::canHaveDirection);
        this.canMirrorX = Direction.Plane.HORIZONTAL.stream().filter(Direction.Axis.X).filter(this::canHaveDirection).count() % 2L == 0L;
        this.canMirrorZ = Direction.Plane.HORIZONTAL.stream().filter(Direction.Axis.Z).filter(this::canHaveDirection).count() % 2L == 0L;
    }

    public static Set<Direction> collectDirections(BlockState state) {
        if (!(state.getBlock() instanceof RedstoneCrystallitesBlock)) {
            return Set.of();
        } else {
            Set<Direction> set = EnumSet.noneOf(Direction.class);
            Direction[] var2 = Direction.values();
            int var3 = var2.length;

            for (int var4 = 0; var4 < var3; ++var4) {
                Direction direction = var2[var4];
                if (hasDirection(state, direction)) {
                    set.add(direction);
                }
            }

            return set;
        }
    }

    public static Set<Direction> flagToDirections(byte flag) {
        Set<Direction> set = EnumSet.noneOf(Direction.class);
        Direction[] var2 = Direction.values();
        int var3 = var2.length;

        for (int var4 = 0; var4 < var3; ++var4) {
            Direction direction = var2[var4];
            if ((flag & (byte) (1 << direction.ordinal())) > 0) {
                set.add(direction);
            }
        }

        return set;
    }

    public static byte directionsToFlag(Collection<Direction> directions) {
        byte b = 0;

        Direction direction;
        for (Iterator var2 = directions.iterator(); var2.hasNext(); b = (byte) (b | 1 << direction.ordinal())) {
            direction = (Direction) var2.next();
        }

        return b;
    }

    protected boolean canHaveDirection(Direction direction) {
        return true;
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        Direction[] var2 = DIRECTIONS;
        int var3 = var2.length;

        for (int var4 = 0; var4 < var3; ++var4) {
            Direction direction = var2[var4];
            if (this.canHaveDirection(direction)) {
                builder.add(getProperty(direction));
            }
        }

    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (!hasAnyDirection(state)) {
            return Blocks.AIR.defaultBlockState();
        } else {
            return hasDirection(state, direction) && !canGrowOn(world, direction, neighborPos, neighborState) ? disableDirection(state, getProperty(direction)) : state;
        }
    }

    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return this.SHAPES.get(state);
    }

    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        boolean bl = false;
        Direction[] var5 = UPDATE_SHAPE_ORDER;
        int var6 = var5.length;

        for (int var7 = 0; var7 < var6; ++var7) {
            Direction direction = var5[var7];
            if (hasDirection(state, direction)) {
                if (!canGrowOn(world, pos, direction)) {
                    return false;
                }

                bl = true;
            }
        }

        return bl;
    }

    protected boolean canBeReplaced(BlockState state, BlockPlaceContext context) {
        return isNotFullBlock(state);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Level world = ctx.getLevel();
        BlockPos blockPos = ctx.getClickedPos();
        BlockState blockState = world.getBlockState(blockPos);
        return Arrays.stream(ctx.getNearestLookingDirections()).map((direction) -> this.getStateForPlacement(blockState, world, blockPos, direction)).filter(Objects::nonNull).findFirst().orElse(null);
    }

    public boolean canGrowWithDirection(BlockGetter world, BlockState state, BlockPos pos, Direction direction) {
        if (this.canHaveDirection(direction) && (!state.is(this) || !hasDirection(state, direction))) {
            BlockPos blockPos = pos.relative(direction);
            return canGrowOn(world, direction, blockPos, world.getBlockState(blockPos));
        } else {
            return false;
        }
    }

    @Nullable
    public BlockState getStateForPlacement(BlockState state, BlockGetter world, BlockPos pos, Direction direction) {
        if (!this.canGrowWithDirection(world, state, pos, direction)) {
            return null;
        } else {
            BlockState blockState;
            if (state.is(this)) {
                blockState = state;
            } else if (this.isWaterlogged() && state.getFluidState().isSourceOfType(Fluids.WATER)) {
                blockState = this.defaultBlockState().setValue(BlockStateProperties.WATERLOGGED, true);
            } else {
                blockState = this.defaultBlockState();
            }

            return blockState.setValue(getProperty(direction), true);
        }
    }

    protected BlockState rotate(BlockState state, Rotation rotation) {
        if (!this.hasAllHorizontalDirections) {
            return state;
        } else {
            Objects.requireNonNull(rotation);
            return this.mirror(state, rotation::rotate);
        }
    }

    protected BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.FRONT_BACK && !this.canMirrorX) {
            return state;
        } else if (mirror == Mirror.LEFT_RIGHT && !this.canMirrorZ) {
            return state;
        } else {
            Objects.requireNonNull(mirror);
            return this.mirror(state, mirror::mirror);
        }
    }

    private BlockState mirror(BlockState state, Function<Direction, Direction> mirror) {
        BlockState blockState = state;
        Direction[] var4 = UPDATE_SHAPE_ORDER;
        int var5 = var4.length;

        for (int var6 = 0; var6 < var5; ++var6) {
            Direction direction = var4[var6];
            if (this.canHaveDirection(direction)) {
                blockState = blockState.setValue(getProperty(mirror.apply(direction)), state.getValue(getProperty(direction)));
            }
        }

        return blockState;
    }

    public static boolean hasDirection(BlockState state, Direction direction) {
        BooleanProperty booleanProperty = getProperty(direction);
        return state.getValue(booleanProperty);
    }

    public static boolean canGrowOn(BlockGetter world, BlockPos pos, Direction direction) {
        BlockPos blockPos = pos.relative(direction);
        BlockState blockState = world.getBlockState(blockPos);
        return canGrowOn(world, direction, blockPos, blockState);
    }

    public static boolean canGrowOn(BlockGetter world, Direction direction, BlockPos pos, BlockState state) {
        return Block.isFaceFull(state.getBlockSupportShape(world, pos), direction.getOpposite()) || Block.isFaceFull(state.getCollisionShape(world, pos), direction.getOpposite());
    }

    private boolean isWaterlogged() {
        return this.stateDefinition.getProperties().contains(BlockStateProperties.WATERLOGGED);
    }

    private static BlockState disableDirection(BlockState state, BooleanProperty direction) {
        BlockState blockState = state.setValue(direction, false);
        return hasAnyDirection(blockState) ? blockState : Blocks.AIR.defaultBlockState();
    }

    public static BooleanProperty getProperty(Direction direction) {
        return FACING_PROPERTIES.get(direction);
    }

    private static BlockState withAllDirections(StateDefinition<Block, BlockState> stateManager) {
        BlockState blockState = stateManager.any();

        BooleanProperty booleanProperty;
        for (Iterator var2 = FACING_PROPERTIES.values().iterator(); var2.hasNext(); blockState = blockState.trySetValue(booleanProperty, false)) {
            booleanProperty = (BooleanProperty) var2.next();
        }

        return blockState;
    }

    private static VoxelShape getShapeForState(BlockState state) {
        VoxelShape voxelShape = Shapes.empty();
        Direction[] var2 = UPDATE_SHAPE_ORDER;
        int var3 = var2.length;

        for (int var4 = 0; var4 < var3; ++var4) {
            Direction direction = var2[var4];
            if (hasDirection(state, direction)) {
                voxelShape = Shapes.or(voxelShape, (VoxelShape) SHAPES_FOR_DIRECTIONS.get(direction));
            }
        }

        return voxelShape.isEmpty() ? Shapes.block() : voxelShape;
    }

    protected static boolean hasAnyDirection(BlockState state) {
        Direction[] var1 = UPDATE_SHAPE_ORDER;
        int var2 = var1.length;

        for (int var3 = 0; var3 < var2; ++var3) {
            Direction direction = var1[var3];
            if (hasDirection(state, direction)) {
                return true;
            }
        }

        return false;
    }

    private static boolean isNotFullBlock(BlockState state) {
        Direction[] var1 = UPDATE_SHAPE_ORDER;
        int var2 = var1.length;

        for (int var3 = 0; var3 < var2; ++var3) {
            Direction direction = var1[var3];
            if (!hasDirection(state, direction)) {
                return true;
            }
        }

        return false;
    }

    static {
        FACING_PROPERTIES = PipeBlock.PROPERTY_BY_DIRECTION;
        SHAPES_FOR_DIRECTIONS = Util.make(Maps.newEnumMap(Direction.class), (shapes) -> {
            shapes.put(Direction.NORTH, SOUTH_SHAPE);
            shapes.put(Direction.EAST, WEST_SHAPE);
            shapes.put(Direction.SOUTH, NORTH_SHAPE);
            shapes.put(Direction.WEST, EAST_SHAPE);
            shapes.put(Direction.UP, UP_SHAPE);
            shapes.put(Direction.DOWN, DOWN_SHAPE);
        });
        DIRECTIONS = Direction.values();
    }
}