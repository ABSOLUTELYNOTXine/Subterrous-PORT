package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.registry.content.STBiomes;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import static net.hecco.subterrous.definition.block.RedstoneHeartBlock.RADIUS;

public class ErythmiteEggsBlock extends DirectionalBlock {
    public static final MapCodec<ErythmiteEggsBlock> CODEC = simpleCodec(ErythmiteEggsBlock::new);
    public static final IntegerProperty AGE = IntegerProperty.create("age", 0, 3);
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    private static final VoxelShape DOWN = Block.box(0.0F, 15.0F, 0.0F, 16.0F, 16.0F, 16.0F);
    private static final VoxelShape UP = Block.box(0.0F, 0.0F, 0.0F, 16.0F, 1.0F, 16.0F);
    private static final VoxelShape EAST = Block.box(0.0F, 0.0F, 0.0F, 1.0F, 16.0F, 16.0F);
    private static final VoxelShape WEST = Block.box(15.0F, 0.0F, 0.0F, 16.0F, 16.0F, 16.0F);
    private static final VoxelShape SOUTH = Block.box(0.0F, 0.0F, 0.0F, 16.0F, 16.0F, 1.0F);
    private static final VoxelShape NORTH = Block.box(0.0F, 0.0F, 15.0F, 16.0F, 16.0F, 16.0F);

    public ErythmiteEggsBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(FACING, Direction.UP)
                .setValue(AGE, 0)
                .setValue(POWERED, false)
        );
    }

    @Override
    protected MapCodec<? extends DirectionalBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, AGE, POWERED);
        super.createBlockStateDefinition(builder);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.random.nextInt(10) == 0 && !state.getValue(ErythmiteEggsBlock.POWERED) && level.getBlockState(pos.relative(state.getValue(ErythmiteEggsBlock.FACING).getOpposite())).is(STTags.BlockTags.ERYTHMITES_BASK_ON)) {
            if (state.getValue(ErythmiteEggsBlock.AGE) != 3) {
                level.setBlock(pos, level.getBlockState(pos).setValue(ErythmiteEggsBlock.POWERED, true).setValue(ErythmiteEggsBlock.AGE, state.getValue(ErythmiteEggsBlock.AGE) + 1), 2);

                level.playSeededSound(null, (double) pos.getX() + (double) 0.5F, pos.getY(), (double) pos.getZ() + (double) 0.5F, STSounds.ERYTHMITE_EGGS_GROW.get(), SoundSource.BLOCKS, 0.7F, 1.9F + random.nextFloat() * 0.2F, 0);
            } else {
                Erythmite babyErythmite = STEntities.ERYTHMITE.get().create(level);
                babyErythmite.moveTo((double) pos.getX() + (double) 0.5F, pos.getY(), (double) pos.getZ() + (double) 0.5F, 0.0F, 0.0F);
                level.addFreshEntity(babyErythmite);
                babyErythmite.setBaby(true);
                babyErythmite.spawnAnim();

                level.playSeededSound(null, (double) pos.getX() + (double) 0.5F, pos.getY(), (double) pos.getZ() + (double) 0.5F, STSounds.ERYTHMITE_EGGS_HATCH.get(), SoundSource.BLOCKS, 0.7F, 0.9F + random.nextFloat() * 0.2F, 0);
                level.removeBlock(pos, false);
            }
        }
        super.tick(state, level, pos, random);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (placer instanceof ServerPlayer player) {
            if (!level.getBiome(pos).is(STBiomes.REDSTONE_CAVES) && level.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).is(STTags.BlockTags.ERYTHMITES_BASK_ON)) {
                for (int i = -RADIUS; i <= RADIUS; i++) {
                    for (int j = -RADIUS; j <= RADIUS; j++) {
                        for (int k = -RADIUS; k <= RADIUS; k++) {
                            BlockState other = level.getBlockState(pos.offset(i, j, k));
                            if (other.is(STBlocks.REDSTONE_HEART.get())) {
                                STDataRegistries.CriteriaTriggers.RELOCATE_ERYTHMITE_EGGS.get().trigger(player);
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return state.getValue(AGE) * 5;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        BlockState state = defaultBlockState().setValue(FACING, ctx.getClickedFace());

        if (state.canSurvive(ctx.getLevel(), ctx.getClickedPos())) {
            return state;
        }

        for (Direction direction : ctx.getNearestLookingDirections()) {
            state = defaultBlockState().setValue(FACING, direction);
            if (state.canSurvive(ctx.getLevel(), ctx.getClickedPos())) {
                return state;
            }
        }
        return null;
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    private boolean canAttachTo(BlockGetter level, BlockPos pos, Direction direction) {
        return level.getBlockState(pos).isFaceSturdy(level, pos, direction);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
        }
        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return this.canAttachTo(level, pos.relative(state.getValue(FACING).getOpposite()), state.getValue(FACING));
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide() && level.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).is(STTags.BlockTags.ERYTHMITES_BASK_ON)) {
            Vec3i facing = state.getValue(FACING).getNormal();
            for (int i = -RADIUS; i <= RADIUS; i++) {
                for (int j = -RADIUS; j <= RADIUS; j++) {
                    for (int k = -RADIUS; k <= RADIUS; k++) {
                        BlockState other = level.getBlockState(pos.offset(i, j, k));
                        if (other.is(STBlocks.REDSTONE_HEART.get())) {
                            ((ServerLevel)level).sendParticles(ParticleTypes.EGG_CRACK, pos.getX() + 0.5f - (facing.getX() / 3f), pos.getY() + 0.5f - (facing.getY()/3f), pos.getZ() + 0.5f - (facing.getZ()/3f), level.random.nextIntBetweenInclusive(3, 6), (1-Math.abs(facing.getX()))/4f, (1-Math.abs(facing.getY()))/4f, (1-Math.abs(facing.getZ()))/4f, 0);
                            super.onPlace(state, level, pos, oldState, movedByPiston);
                            return;
                        }
                    }
                }
            }
        }
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(POWERED)) {
            level.setBlock(pos, state.setValue(POWERED, false), 3);
        }

        if (!level.getBlockState(pos.relative(state.getValue(FACING).getOpposite())).is(STTags.BlockTags.ERYTHMITES_BASK_ON) && level.random.nextInt(2) == 0) {
            if (state.getValue(AGE) != 0) {
                level.setBlock(pos, state.setValue(AGE, state.getValue(AGE) - 1), 3);
            }
        }
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext ctx) {
        return switch (state.getValue(FACING)) {
            case UP -> UP;
            case DOWN -> DOWN;
            case WEST -> WEST;
            case EAST -> EAST;
            case NORTH -> NORTH;
            case SOUTH -> SOUTH;
        };
    }
}
