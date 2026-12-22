package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.registry.STRegistries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public final class STItems {
    public static final Supplier<Item> ROOT_FRUIT = STRegistries.registerItem(
            "root_fruit",
            () -> new BlockItem(
                    STBlocks.ROOTWOOD_ROOTLET.get(),
                    new Item.Properties().food(
                            new FoodProperties.Builder()
                                    .nutrition(4)
                                    .saturationMod(0.2F)
                                    .build()
                    )
            )
    );

    private STItems() {
    }

    public static void register() {
    }
}
