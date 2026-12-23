package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.registry.STRegistries;
import net.hecco.subterrous.definition.item.AzaleaLilyItem;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.PlaceOnWaterBlockItem;
import net.minecraft.core.Direction;
import net.minecraft.world.item.StandingAndWallBlockItem;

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

    public static final Supplier<Item> PINK_AZALEA_LILIES = STRegistries.registerItem(
            "pink_azalea_lilies",
            () -> new AzaleaLilyItem((net.hecco.subterrous.definition.block.AzaleaLiliesBlock) STBlocks.PINK_AZALEA_LILIES.get(), new Item.Properties())
    );
    public static final Supplier<Item> WHITE_AZALEA_LILIES = STRegistries.registerItem(
            "white_azalea_lilies",
            () -> new AzaleaLilyItem((net.hecco.subterrous.definition.block.AzaleaLiliesBlock) STBlocks.WHITE_AZALEA_LILIES.get(), new Item.Properties())
    );
    public static final Supplier<Item> YELLOW_AZALEA_LILIES = STRegistries.registerItem(
            "yellow_azalea_lilies",
            () -> new AzaleaLilyItem((net.hecco.subterrous.definition.block.AzaleaLiliesBlock) STBlocks.YELLOW_AZALEA_LILIES.get(), new Item.Properties())
    );

    public static final Supplier<Item> CITRINE_SHARD = STRegistries.registerItem(
            "citrine_shard",
            () -> new Item(new Item.Properties())
    );

    public static final Supplier<Item> AMETHYST_TORCH = STRegistries.registerItem(
            "amethyst_torch",
            () -> new StandingAndWallBlockItem(STBlocks.AMETHYST_TORCH.get(),
                    STBlocks.AMETHYST_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN)
    );
    public static final Supplier<Item> CITRINE_TORCH = STRegistries.registerItem(
            "citrine_torch",
            () -> new StandingAndWallBlockItem(STBlocks.CITRINE_TORCH.get(),
                    STBlocks.CITRINE_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN)
    );
    public static final Supplier<Item> QUARTZ_TORCH = STRegistries.registerItem(
            "quartz_torch",
            () -> new StandingAndWallBlockItem(STBlocks.QUARTZ_TORCH.get(),
                    STBlocks.QUARTZ_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN)
    );
    public static final Supplier<Item> EMERALD_TORCH = STRegistries.registerItem(
            "emerald_torch",
            () -> new StandingAndWallBlockItem(STBlocks.EMERALD_TORCH.get(),
                    STBlocks.EMERALD_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN)
    );
    public static final Supplier<Item> DIAMOND_TORCH = STRegistries.registerItem(
            "diamond_torch",
            () -> new StandingAndWallBlockItem(STBlocks.DIAMOND_TORCH.get(),
                    STBlocks.DIAMOND_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN)
    );
    public static final Supplier<Item> LAPIS_TORCH = STRegistries.registerItem(
            "lapis_torch",
            () -> new StandingAndWallBlockItem(STBlocks.LAPIS_TORCH.get(),
                    STBlocks.LAPIS_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN)
    );

    public static final Supplier<Item> MARL_BALL = STRegistries.registerItem(
            "marl_ball",
            () -> new Item(new Item.Properties())
    );
    public static final Supplier<Item> GRAY_BRICK = STRegistries.registerItem(
            "gray_brick",
            () -> new Item(new Item.Properties())
    );
    public static final Supplier<Item> RAW_WOLFRAM = STRegistries.registerItem(
            "raw_wolfram",
            () -> new Item(new Item.Properties())
    );
    public static final Supplier<Item> WOLFRAM_INGOT = STRegistries.registerItem(
            "wolfram_ingot",
            () -> new Item(new Item.Properties())
    );
    public static final Supplier<Item> WOLFRAM_NUGGET = STRegistries.registerItem(
            "wolfram_nugget",
            () -> new Item(new Item.Properties())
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
