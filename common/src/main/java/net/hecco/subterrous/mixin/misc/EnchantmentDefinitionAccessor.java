package net.hecco.subterrous.mixin.misc;

import net.minecraft.core.HolderSet;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Optional;

@Mixin(Enchantment.EnchantmentDefinition.class)
public interface EnchantmentDefinitionAccessor {
    @Mutable
    @Accessor("supportedItems")
    void subterrous$setSupportedItems(HolderSet<Item> items);

    @Mutable
    @Accessor("primaryItems")
    void subterrous$setPrimaryItems(Optional<HolderSet<Item>> items);
}
