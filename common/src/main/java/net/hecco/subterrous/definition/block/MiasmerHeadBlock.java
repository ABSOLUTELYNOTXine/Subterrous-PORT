package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.definition.block.entity.MiasmerHeadBlockEntity;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STEntities;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.block.state.pattern.BlockPattern;
import net.minecraft.world.level.block.state.pattern.BlockPatternBuilder;
import net.minecraft.world.level.block.state.predicate.BlockStatePredicate;

public class MiasmerHeadBlock extends HorizontalDirectionalBlock implements Equipable, EntityBlock {
    private BlockPattern miasmerFull;

    public MiasmerHeadBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACING, Direction.NORTH));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.HEAD;
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(GlazedTerracottaBlock::new);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new MiasmerHeadBlockEntity(blockPos, blockState);
    }

    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return type == STBlockEntities.MIASMER_HEAD.get() ? (lvl, pos, blockState, blockEntity) -> MiasmerHeadBlockEntity.tick(lvl, pos, blockState, (MiasmerHeadBlockEntity) blockEntity) : null;
    }

    @Override
    public int getSignal(BlockState blockState, BlockGetter blockAccess, BlockPos pos, Direction side) {
        if (blockAccess.getBlockEntity(pos) instanceof MiasmerHeadBlockEntity blockEntity) {
            return blockEntity.getSignalStrength();
        }
        return 0;
    }

    private BlockPattern getOrCreateMiasmerFull() {
        if (this.miasmerFull == null) {
            this.miasmerFull = BlockPatternBuilder.start().aisle("^", "#", "#").where('^',
                    BlockInWorld.hasState(BlockStatePredicate.forBlock(STBlocks.MIASMER_HEAD.get()))).where('#',
                    BlockInWorld.hasState(BlockStatePredicate.forBlock(STBlocks.REDSTONE_CRYSTAL_BLOCK.get()))).build();
        }
        return this.miasmerFull;
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isMoving) {
        if (!oldState.is(state.getBlock())) {
            Direction direction = state.getValue(FACING);
            this.trySpawnMiasmer(level, pos, direction);
        }
    }

    private void trySpawnMiasmer(Level level, BlockPos pos, Direction direction) {
        if (level.getDifficulty() == Difficulty.PEACEFUL) return;
        BlockPattern.BlockPatternMatch miasmerBlockPattern = this.getOrCreateMiasmerFull().find(level, pos);
        if (miasmerBlockPattern != null) {
            Miasmer miasmer = STEntities.MIASMER.get().create(level);
            if (miasmer != null) {
                spawnMiasmerInWorld(level, miasmerBlockPattern, miasmer, miasmerBlockPattern.getBlock(0, 2, 0).getPos(), direction);
            }
        }
    }

    private static void spawnMiasmerInWorld(Level level, BlockPattern.BlockPatternMatch patternMatch, Entity miasmer, BlockPos pos, Direction direction) {
        clearPatternBlocks(level, patternMatch);
        miasmer.moveTo((double) pos.getX() + 0.5F, (double) pos.getY() + 0.05, (double) pos.getZ() + 0.5F, direction.toYRot(), 0.0F);
        level.addFreshEntity(miasmer);

        for (ServerPlayer serverplayer : level.getEntitiesOfClass(ServerPlayer.class, miasmer.getBoundingBox().inflate(5.0F))) {
            CriteriaTriggers.SUMMONED_ENTITY.trigger(serverplayer, miasmer);
        }
        updatePatternBlocks(level, patternMatch);
    }

    public static void clearPatternBlocks(Level level, BlockPattern.BlockPatternMatch patternMatch) {
        for (int i = 0; i < patternMatch.getWidth(); ++i) {
            for(int j = 0; j < patternMatch.getHeight(); ++j) {
                BlockInWorld blockinworld = patternMatch.getBlock(i, j, 0);
                level.setBlock(blockinworld.getPos(), Blocks.AIR.defaultBlockState(), 2);
                level.levelEvent(2001, blockinworld.getPos(), Block.getId(blockinworld.getState()));
            }
        }
    }

    public static void updatePatternBlocks(Level level, BlockPattern.BlockPatternMatch patternMatch) {
        for (int i = 0; i < patternMatch.getWidth(); ++i) {
            for (int j = 0; j < patternMatch.getHeight(); ++j) {
                BlockInWorld blockinworld = patternMatch.getBlock(i, j, 0);
                level.blockUpdated(blockinworld.getPos(), Blocks.AIR);
            }
        }
    }
}
