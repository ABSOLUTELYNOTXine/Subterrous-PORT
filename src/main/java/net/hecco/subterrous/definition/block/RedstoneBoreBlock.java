package net.hecco.subterrous.definition.block;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.level.BoreExplosion;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

// You thought your favorite mods were programmed to run fast & efficiently? Think again :3 - Artyrian
public class RedstoneBoreBlock extends DirectionalBlock {
    public static final MapCodec<RedstoneBoreBlock> CODEC = simpleCodec(RedstoneBoreBlock::new);
    public static final int FIRST_LEVEL_USES = 16;
    public static final int SECOND_LEVEL_USES = 8;
    public static final int THIRD_LEVEL_USES = 4;
    public static final int MAX_CHARGES = FIRST_LEVEL_USES + SECOND_LEVEL_USES + THIRD_LEVEL_USES;
    public static final IntegerProperty CHARGES = IntegerProperty.create("charges", 0, MAX_CHARGES);
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    private static final Map<Direction, VoxelShape[]> SHAPES;
    private static final VoxelShape OUTER_SHAPE = Shapes.block();

    public RedstoneBoreBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACING, Direction.NORTH).setValue(CHARGES, 0).setValue(POWERED, false));
    }

    @Override
    protected MapCodec<RedstoneBoreBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, CHARGES, POWERED);
        super.createBlockStateDefinition(builder);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!isFullyCharged(state) && stack.is(STItems.SPARKGEL.get())) {
            chargeBore(player, level, pos, state);
            stack.consume(1, player);
            return ItemInteractionResult.SUCCESS;
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    private static boolean isFullyCharged(BlockState state) {
        return state.getValue(CHARGES) >= MAX_CHARGES;
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        int power = level.getBestNeighborSignal(pos);
        if (power > 0 != state.getValue(POWERED)) {
            if (power > 0 && state.getValue(CHARGES) > 0) {
                triggerBore(level, pos, state);
                level.setBlock(pos, state.setValue(CHARGES, state.getValue(CHARGES)-1), 3);
            } else if (!state.getValue(POWERED)) {
                level.playSound(null, pos, STSounds.REDSTONE_BORE_FAIL.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
                if (!level.isClientSide) {
                    ((ServerLevel) level).sendParticles(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 2, 0.0, 0.0, 0.0, 0.0);
                }
            }
            level.setBlock(pos, level.getBlockState(pos).cycle(POWERED), 3);
        }
        super.neighborChanged(level.getBlockState(pos), level, pos, neighborBlock, neighborPos, movedByPiston);
    }

    public static boolean chargeBore(@Nullable Entity entity, Level level, BlockPos pos, BlockState state) {
        boolean filled = false;
        int charges = state.getValue(CHARGES);
        if (charges != MAX_CHARGES && charges >= SECOND_LEVEL_USES + FIRST_LEVEL_USES) {
            level.setBlock(pos, state.setValue(CHARGES, MAX_CHARGES), 3);
            filled = true;
        } else if (charges >= FIRST_LEVEL_USES) {
            level.setBlock(pos, state.setValue(CHARGES, SECOND_LEVEL_USES + FIRST_LEVEL_USES), 3);
            filled = true;
        } else {
            level.setBlock(pos, state.setValue(CHARGES, FIRST_LEVEL_USES), 3);
            filled = true;
        }
        level.playSound(null, pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f, STSounds.REDSTONE_BORE_CHARGE.get(), SoundSource.BLOCKS, 1.0f, 0.8f + (state.getValue(CHARGES) + 1) / 4f);
        level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(entity, state));
        return filled;
    }

    private void triggerBore(Level level, BlockPos pos, BlockState state) {
        int charges = getSparkgelLevel(state);
        Direction facing = state.getValue(FACING);
        BlockPos targetStart = pos.relative(facing);
        RandomSource random = level.getRandom();

        if (charges == 0) {
            return;
        }
        level.gameEvent(null, GameEvent.EXPLODE, targetStart);
        BoreExplosion bore = new BoreExplosion(level, pos, facing, random, charges);
        bore.explode();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Player player = context.getPlayer();
        return super.getStateForPlacement(context).setValue(FACING, (player != null && player.isCrouching()) ? context.getNearestLookingDirection().getOpposite() : context.getNearestLookingDirection());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING))[getSparkgelLevel(state)];
    }

    @Override
    protected VoxelShape getInteractionShape(BlockState state, BlockGetter level, BlockPos pos) {
        return OUTER_SHAPE;
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING))[0];
    }

    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return List.of(
                0,
                RedstoneBoreBlock.FIRST_LEVEL_USES,
                RedstoneBoreBlock.FIRST_LEVEL_USES + RedstoneBoreBlock.SECOND_LEVEL_USES
        ).contains(state.getValue(CHARGES)) ? getSparkgelLevel(state) * 5 : 0;
    }

    public static int getSparkgelLevel(BlockState state) {
        return getSparkgelLevel(state.getValue(CHARGES));
    }

    public static int getSparkgelLevel(int charges) {
        if (charges > SECOND_LEVEL_USES + FIRST_LEVEL_USES) {
            return 3;
        } else if (charges > FIRST_LEVEL_USES) {
            return 2;
        } else if (charges > 0) {
            return 1;
        }
        return 0;
    }

    // All voxelshapes for bore rotations + vector patterns
    static { //what the fuck - yirmiri
        SHAPES = Maps.newEnumMap(
                ImmutableMap.of(
                        Direction.UP, Util.make(new VoxelShape[4], voxelShapes -> {
                            for (int i = 0; i < 3; i++) {
                                voxelShapes[i + 1] = Shapes.join(OUTER_SHAPE, Block.box(2.0, 6.0 + (4.0 * i), 2.0, 14.0, 16.0, 14.0), BooleanOp.ONLY_FIRST);
                            }
                            voxelShapes[0] = voxelShapes[1];
                        }),
                        Direction.DOWN, Util.make(new VoxelShape[4], voxelShapes -> {
                            for (int i = 0; i < 3; i++) {
                                voxelShapes[i + 1] = Shapes.join(OUTER_SHAPE, Block.box(2.0, 0.0, 2.0, 14.0, 10.0 - (4.0 * i), 14.0), BooleanOp.ONLY_FIRST);
                            }
                            voxelShapes[0] = voxelShapes[1];
                        }),
                        Direction.NORTH, Util.make(new VoxelShape[4], voxelShapes -> {
                            for (int i = 0; i < 3; i++) {
                                voxelShapes[i + 1] = Shapes.join(OUTER_SHAPE, Block.box(2.0, 2.0, 0.0, 14.0, 14.0, 10.0 - (4.0 * i)), BooleanOp.ONLY_FIRST);
                            }
                            voxelShapes[0] = voxelShapes[1];
                        }),
                        Direction.SOUTH, Util.make(new VoxelShape[4], voxelShapes -> {
                            for (int i = 0; i < 3; i++) {
                                voxelShapes[i + 1] = Shapes.join(OUTER_SHAPE, Block.box(2.0, 2.0, 6.0 + (4.0 * i), 14.0, 14.0, 16.0), BooleanOp.ONLY_FIRST);
                            }
                            voxelShapes[0] = voxelShapes[1];
                        }),
                        Direction.EAST, Util.make(new VoxelShape[4], voxelShapes -> {
                            for (int i = 0; i < 3; i++) {
                                voxelShapes[i + 1] = Shapes.join(OUTER_SHAPE, Block.box(6.0 + (4.0 * i), 2.0, 2.0, 16.0, 14.0, 14.0), BooleanOp.ONLY_FIRST);
                            }
                            voxelShapes[0] = voxelShapes[1];
                        }),
                        Direction.WEST, Util.make(new VoxelShape[4], voxelShapes -> {
                            for (int i = 0; i < 3; i++) {
                                voxelShapes[i + 1] = Shapes.join(OUTER_SHAPE, Block.box(0.0, 2.0, 2.0, 10.0 - (4.0 * i), 14.0, 14.0), BooleanOp.ONLY_FIRST);
                            }
                            voxelShapes[0] = voxelShapes[1];
                        })
                )
        );
    }
}
