package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class RedstoneBudsBlock extends Block {
    public static final DirectionProperty FACE = STProperties.VERTICAL_FACE;
    public static final BooleanProperty PULSING = STProperties.PULSING;
    public RedstoneBudsBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACE, Direction.UP).setValue(PULSING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, PULSING);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return state.getValue(FACE) == Direction.UP ? Block.box(2, 0, 2, 14, 4, 14) : Block.box(2, 12, 2, 14, 16, 14);
    }

    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING)) {
            world.setBlockAndUpdate(pos, state.setValue(PULSING, false));
        } else {
            world.setBlockAndUpdate(pos, state.setValue(PULSING, true));
            world.scheduleTick(pos, this, world.random.nextIntBetweenInclusive(20, 30));
            if (world.getBlockState(pos.relative(state.getValue(FACE).getOpposite())).is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())) {
                if (world.random.nextFloat() < 0.5f) {
                    boolean hasPropagated = false;
                    for (int i = 0; i < 8; i++) {
                        BlockPos newPos = new BlockPos(pos.getX() + world.random.nextIntBetweenInclusive(-1, 1), pos.getY(), pos.getZ() + world.random.nextIntBetweenInclusive(-1, 1));
                        if (!newPos.equals(pos) && world.getBlockState(newPos).isAir()) {
                            if (world.getBlockState(newPos.below()).is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())) {
                                world.setBlockAndUpdate(newPos, state.setValue(FACE, Direction.UP).setValue(PULSING, true));
                                hasPropagated = true;
                                break;
                            } else if (world.getBlockState(newPos.above()).is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())) {
                                world.setBlockAndUpdate(newPos, state.setValue(FACE, Direction.DOWN).setValue(PULSING, true));
                                hasPropagated = true;
                                break;
                            }
                        }
                    }
                    if (hasPropagated) {
                        world.setBlockAndUpdate(pos, STBlocks.REDSTONE_CLUSTER.get().defaultBlockState().setValue(STProperties.VERTICAL_FACE, state.getValue(FACE)));
                    }
                }
            }
        }
        super.tick(state, world, pos, random);
    }

    @Override
    protected void onPlace(BlockState state, Level world, BlockPos pos, BlockState oldState, boolean notify) {
        if (oldState.getBlock() != state.getBlock()) {
            if (state.getValue(PULSING)) {
                ParticleUtils.spawnParticleInBlock(world, pos, world.random.nextIntBetweenInclusive(6, 12), STParticles.REDSTONE_SPARK.get());
                world.scheduleTick(pos, this, world.random.nextIntBetweenInclusive(20, 30));
            }
        }
        super.onPlace(state, world, pos, oldState, notify);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING) && random.nextBoolean() && Services.CONFIG.getBoolConfigValue("redstoneCrystalPulseParticles")) {
            ParticleUtils.spawnParticleInBlock(world, pos, random.nextIntBetweenInclusive(1, 2), STParticles.REDSTONE_SPARK.get());
        }
        super.animateTick(state, world, pos, random);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction dir = ctx.getClickedFace() == Direction.DOWN ? Direction.DOWN : Direction.UP;
        return this.defaultBlockState().setValue(FACE, dir);
    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        return !state.canSurvive(world, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        BlockState supportBlock = world.getBlockState(pos.relative(state.getValue(FACE).getOpposite()));
        return supportBlock.isFaceSturdy(world, pos, state.getValue(FACE));
    }

    @Override
    protected boolean isPathfindable(BlockState state, PathComputationType type) {
        return true;
    }
}