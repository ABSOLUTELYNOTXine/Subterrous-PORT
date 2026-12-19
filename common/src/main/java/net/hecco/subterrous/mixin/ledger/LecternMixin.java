package net.hecco.subterrous.mixin.ledger;

import net.hecco.subterrous.definition.block.LedgerLecternBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.world.level.block.LecternBlock.*;

@Mixin(LecternBlock.class)
public abstract class LecternMixin {
    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void subterrous$ledgerBlockSwap(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult, CallbackInfoReturnable<ItemInteractionResult> cir) {
        if (stack.is(STTags.ItemTags.LEDGERS)) {
            if (state.getValue(HAS_BOOK)) {
                cir.setReturnValue(ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION);
            } else {
                BlockState state1 = STBlocks.LEDGER_LECTERN.get().defaultBlockState().setValue(HAS_BOOK, state.getValue(HAS_BOOK)).setValue(FACING, state.getValue(FACING)).setValue(POWERED, state.getValue(POWERED));
                level.setBlock(pos, state1, 2);
                cir.setReturnValue(LedgerLecternBlock.tryPlaceBook(player, level, pos, state1, stack) ? ItemInteractionResult.sidedSuccess(level.isClientSide) : ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION);
            }
            cir.cancel();
        }
    }
}
