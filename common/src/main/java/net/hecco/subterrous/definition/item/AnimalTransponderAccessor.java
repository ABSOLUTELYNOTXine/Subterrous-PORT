package net.hecco.subterrous.definition.item;

import net.minecraft.world.item.ItemStack;

public interface AnimalTransponderAccessor {
    ItemStack subterrous$getTransponderFrequency();

    void subterrous$setTransponderFrequency(ItemStack stack);
}
