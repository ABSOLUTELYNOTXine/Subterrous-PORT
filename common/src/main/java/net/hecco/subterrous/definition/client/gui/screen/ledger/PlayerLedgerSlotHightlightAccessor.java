package net.hecco.subterrous.definition.client.gui.screen.ledger;

import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public interface PlayerLedgerSlotHightlightAccessor {
    @Nullable
    List<ItemStack> subterrous$getHighlightedStacks();
    void subterrous$setHighlightedStacks(List<ItemStack> stack);
}
