package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.registry.STRegistries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.PlaceOnWaterBlockItem;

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

    public static final Supplier<Item> CONFERVA = STRegistries.registerItem(
            "conferva",
            () -> new PlaceOnWaterBlockItem(STBlocks.CONFERVA.get(), new Item.Properties())
    );

    public static final Supplier<Item> GOLDEN_ROOT_FRUIT = STRegistries.registerItem(
            "golden_root_fruit",
            () -> new Item(
                    new Item.Properties()
                            .rarity(Rarity.RARE)
                            .food(
                                    new FoodProperties.Builder()
                                            .nutrition(4)
                                            .saturationMod(1.2F)
                                            .effect(() -> new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 0), 1.0F)
                                            .effect(() -> new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0), 1.0F)
                                            .alwaysEat()
                                            .build()
                            )
            )
    );

    private STItems() {
    }

    public static void register() {
    }
}
