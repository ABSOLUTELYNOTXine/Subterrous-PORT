package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.definition.block.entity.LedgerLecternBlockEntity;
import net.hecco.subterrous.definition.client.gui.screen.ledger.PlayerLedgerSlotHightlightAccessor;
import net.hecco.subterrous.definition.item.LedgerItem;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.GlobalPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class LedgerLecternBlock extends LecternBlock {
    public LedgerLecternBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(HAS_BOOK) && level.getBlockEntity(pos) instanceof LedgerLecternBlockEntity entity) {
            if (entity.getBook().isItemEnabled(FeatureFlags.DEFAULT_FLAGS)) {
                if (player.isCrouching() && entity.isBookPowered()) {
                    entity.setBookPowered(false);
                    entity.getBook().remove(STComponents.QUERY_SELECTION.get());
                    LedgerItem.disableAllNodes(entity.getBook(), player);
                } else {
                    this.openScreen(level, pos, player);
                }
            } else {
                this.popBook(state, level, pos);
            }
            if (level.isClientSide()) {
                if (player.isCrouching() && Minecraft.getInstance().player != null && Minecraft.getInstance().player instanceof PlayerLedgerSlotHightlightAccessor data) {
                    data.subterrous$setHighlightedStacks(List.of());
                }
            }

            return InteractionResult.sidedSuccess(level.isClientSide);
        } else {
            return InteractionResult.CONSUME;
        }
    }

    private void openScreen(Level level, BlockPos pos, Player player) {
        BlockEntity blockentity = level.getBlockEntity(pos);
        if (blockentity instanceof LedgerLecternBlockEntity entity) {
            LedgerItem.pingAndOpen(level, player, entity.getBook(), Optional.of(new GlobalPos(level.dimension(), pos)));
            player.awardStat(Stats.INTERACT_WITH_LECTERN);
        }

    }

    public static boolean tryPlaceBook(@Nullable LivingEntity entity, Level level, BlockPos pos, BlockState state, ItemStack stack) {
        if (!(Boolean)state.getValue(HAS_BOOK)) {
            placeBook(entity, level, pos, state, stack);

            return true;
        } else {
            return false;
        }
    }

    private static void placeBook(@Nullable LivingEntity entity, Level level, BlockPos pos, BlockState state, ItemStack stack) {
        BlockEntity var6 = level.getBlockEntity(pos);
        if (var6 instanceof LedgerLecternBlockEntity lecternblockentity) {
            lecternblockentity.setBook(stack.consumeAndReturn(1, entity));
            resetBookState(entity, level, pos, state, true);
            level.playSound(null, pos, SoundEvents.BOOK_PUT, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        if (level.getBlockEntity(pos) instanceof LedgerLecternBlockEntity lect && state.getValue(HAS_BOOK)) {
            return lect.getBook().copy();
        }
        return Items.LECTERN.getDefaultInstance();
    }

    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (!state.is(newState.getBlock())) {
            if (state.getValue(HAS_BOOK)) {
                this.popBook(state, level, pos);
            }
            super.onRemove(state, level, pos, newState, isMoving);
            if (state.getValue(POWERED)) {
                level.updateNeighborsAt(pos.below(), this);
            }
        }

    }


    private void popBook(BlockState state, Level level, BlockPos pos) {
        BlockEntity var5 = level.getBlockEntity(pos);
        if (var5 instanceof LedgerLecternBlockEntity lecternblockentity) {
            Direction direction = state.getValue(FACING);
            ItemStack itemstack = lecternblockentity.getBook().copy();
            float f = 0.25F * (float)direction.getStepX();
            float f1 = 0.25F * (float)direction.getStepZ();
            ItemEntity itementity = new ItemEntity(level, (double)pos.getX() + (double)0.5F + (double)f, pos.getY() + 1, (double)pos.getZ() + (double)0.5F + (double)f1, itemstack);
            itementity.setDefaultPickUpDelay();
            level.addFreshEntity(itementity);
            lecternblockentity.clearContent();
        }

    }

    @Override
    protected int getAnalogOutputSignal(BlockState blockState, Level level, BlockPos pos) {
        return 0;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new LedgerLecternBlockEntity(pos, state);
    }
}
