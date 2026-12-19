package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.definition.item.*;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.misc.STArmorMaterials;
import net.hecco.subterrous.registry.misc.STAttributes;
import net.hecco.subterrous.registry.misc.STTiers;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class STItems {

    public static final Supplier<Item> ROOT_FRUIT = registerItem("root_fruit", () -> new BlockItem(STBlocks.ROOTWOOD_ROOTLET.get(), new Item.Properties().food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.2f).build())));
    public static final Supplier<Item> GOLDEN_ROOT_FRUIT = registerItem("golden_root_fruit", () -> new Item(new Item.Properties().rarity(Rarity.RARE).food(new FoodProperties.Builder()
            .nutrition(4).saturationModifier(1.2F)
            .effect(new MobEffectInstance(MobEffects.DIG_SPEED, 2400, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.NIGHT_VISION, 2400, 0), 1.0F)
            .alwaysEdible().build())));

    public static final Supplier<Item> MARL_BALL = registerItem("marl_ball", () -> new Item(new Item.Properties()));
    public static final Supplier<Item> GRAY_BRICK = registerItem("gray_brick", () -> {
        if (NLServices.PLATFORM.isModLoaded(STCompat.CAVERNS_AND_CHASMS_MOD_ID)) {
            return new BlockItem(CavernsAndChasmsIntegration.GRAY_BRICK.get(), new Item.Properties());
        } else {
            return new Item(new Item.Properties());
        }
    });

    //REDSTONE
    public static final Supplier<Item> ANTENNA = registerItem("antenna", () -> new Item(new Item.Properties()));
    public static final Map<DyeColor, Supplier<Item>> LEDGERS = new HashMap<>();
    private static void registerLedgers() {
        for (DyeColor color : Arrays.stream(DyeColor.values()).limit(16).toList()) {
            LEDGERS.put(color, registerItem(color.getName() + "_ledger", () -> new LedgerItem(new Item.Properties().stacksTo(1), color.getName())));
        }
    }
    public static final Supplier<Item> SPARKGEL = registerItem("sparkgel", () -> new Item(new Item.Properties()));
    public static final Supplier<Item> REDRIFT_BOTTLE = registerItem("redrift_bottle", () -> new RedriftBottleItem(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));
//    public static final Supplier<Item> SPLASH_REDRIFT_BOTTLE = registerItem("splash_redrift_bottle", () -> new Item(new Item.Properties().craftRemainder(Items.GLASS_BOTTLE)));
    public static final Supplier<Item> BILLOWING_POTION = registerItem("billowing_potion", () -> new BillowingPotionItem(new Item.Properties().stacksTo(1).component(DataComponents.POTION_CONTENTS, PotionContents.EMPTY)));
    public static final Supplier<Item> TRANSPONDER_COMPASS = registerItem("transponder_compass", () -> new TransponderCompassItem(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> SPARKGEL_ARROW = registerItem("sparkgel_arrow", () -> new SparkgelArrowItem(new Item.Properties()));
    public static final Supplier<Item> DNT_MINECART = registerItem("dnt_minecart", () -> new DNTMinecartItem(new Item.Properties().stacksTo(1)));

//    public static final Supplier<Item> REDSTONE_SPECTACLES = registerItem("redstone_spectacles", () -> new RedstoneSpectaclesItem(new Item.Properties().stacksTo(1)));

    //MISC
    public static final Supplier<Item> PINK_AZALEA_LILIES = registerItem("pink_azalea_lilies", () -> new AzaleaLilyItem(STBlocks.PINK_AZALEA_LILIES.get(), new Item.Properties()));
    public static final Supplier<Item> YELLOW_AZALEA_LILIES = registerItem("yellow_azalea_lilies", () -> new AzaleaLilyItem(STBlocks.YELLOW_AZALEA_LILIES.get(), new Item.Properties()));
    public static final Supplier<Item> WHITE_AZALEA_LILIES = registerItem("white_azalea_lilies", () -> new AzaleaLilyItem(STBlocks.WHITE_AZALEA_LILIES.get(), new Item.Properties()));
    public static final Supplier<Item> TOOL_CLADDING_SMITHING_TEMPLATE = registerItem("tool_cladding_smithing_template", () -> new CladdingTemplateItem(
            Component.translatable(Util.makeDescriptionId("item", Subterrous.id("smithing_template.tool_cladding.applies_to"))).withStyle(ChatFormatting.BLUE),
            Component.translatable(Util.makeDescriptionId("item", Subterrous.id("smithing_template.tool_cladding.ingredients"))).withStyle(ChatFormatting.BLUE),
            Component.translatable(Util.makeDescriptionId("tooltip", Subterrous.id("tool_cladding"))).withStyle(ChatFormatting.GRAY),
            Component.translatable(Util.makeDescriptionId("item", Subterrous.id("smithing_template.tool_cladding.base_slot_description"))),
            Component.translatable(Util.makeDescriptionId("item", Subterrous.id("smithing_template.tool_cladding.additions_slot_description"))),
            List.of(ResourceLocation.withDefaultNamespace("item/empty_slot_sword"), ResourceLocation.withDefaultNamespace("item/empty_slot_pickaxe"), ResourceLocation.withDefaultNamespace("item/empty_slot_axe"), ResourceLocation.withDefaultNamespace("item/empty_slot_hoe"), ResourceLocation.withDefaultNamespace("item/empty_slot_shovel")),
            List.of(ResourceLocation.withDefaultNamespace("item/empty_slot_quartz"), ResourceLocation.withDefaultNamespace("item/empty_slot_amethyst_shard"), ResourceLocation.withDefaultNamespace("item/empty_slot_emerald"), ResourceLocation.withDefaultNamespace("item/empty_slot_lapis_lazuli"), ResourceLocation.withDefaultNamespace("item/empty_slot_redstone_dust"), Subterrous.id("item/empty_slot_citrine_shard"), Subterrous.id("item/empty_slot_echo_shard"))
    ));
    public static final Supplier<Item> THROWING_PICK = registerItem("throwing_pick", () -> new ThrowingPickItem(new Item.Properties()));
    public static final Supplier<Item> STOPWATCH = registerItem("stopwatch", () -> new StopwatchItem(new Item.Properties().stacksTo(1)));
//    public static final Supplier<Item> RECOVERY_CLOCK = registerItem("recovery_clock", () -> new RecoveryClockItem(new Item.Properties()));
    public static final Supplier<Item> MUSIC_DISC_JELJAMSTRA = registerItem("music_disc_jeljamstra", () -> new Item(new Item.Properties().jukeboxPlayable(STSounds.JELJAMSTRA_KEY).stacksTo(1).rarity(Rarity.RARE)));
    public static final Supplier<Item> MUSIC_DISC_CHALCOGEN = registerItem("music_disc_chalcogen", () -> new Item(new Item.Properties().jukeboxPlayable(STSounds.CHALCOGEN_KEY).stacksTo(1).rarity(Rarity.RARE)));
    public static final Supplier<Item> MUSIC_DISC_KRYSTELLE = registerItem("music_disc_krystelle", () -> new Item(new Item.Properties().jukeboxPlayable(STSounds.KRYSTELLE_KEY).stacksTo(1).rarity(Rarity.RARE)));
    public static final Supplier<Item> CONFERVA = registerItem("conferva", () -> new PlaceOnWaterBlockItem(STBlocks.CONFERVA.get(), new Item.Properties()));
    public static final Supplier<Item> PINK_AZALEA_CROWN = registerItem("pink_azalea_crown", () -> new FlowerCrownItem(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> YELLOW_AZALEA_CROWN = registerItem("yellow_azalea_crown", () -> new FlowerCrownItem(new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> WHITE_AZALEA_CROWN = registerItem("white_azalea_crown", () -> new FlowerCrownItem(new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> ROOTWOOD_BOAT = registerItem("rootwood_boat", () -> new BoatItem(false, STBoats.ROOTWOOD, new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> ROOTWOOD_CHEST_BOAT = registerItem("rootwood_chest_boat", () -> new BoatItem(true, STBoats.ROOTWOOD, new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> VIRID_BOAT = registerItem("virid_boat", () -> new BoatItem(false, STBoats.VIRID, new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> VIRID_CHEST_BOAT = registerItem("virid_chest_boat", () -> new BoatItem(true, STBoats.VIRID, new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> ROOTWOOD_SIGN = registerItem("rootwood_sign", () -> new SignItem(new Item.Properties().stacksTo(16), STBlocks.ROOTWOOD_SIGN.get(), STBlocks.ROOTWOOD_WALL_SIGN.get()));
    public static final Supplier<Item> ROOTWOOD_HANGING_SIGN = registerItem("rootwood_hanging_sign", () -> new HangingSignItem(STBlocks.ROOTWOOD_HANGING_SIGN.get(), STBlocks.ROOTWOOD_WALL_HANGING_SIGN.get(), new Item.Properties().stacksTo(16)));

    public static final Supplier<Item> VIRID_SIGN = registerItem("virid_sign", () -> new SignItem(new Item.Properties().stacksTo(16), STBlocks.VIRID_SIGN.get(), STBlocks.VIRID_WALL_SIGN.get()));
    public static final Supplier<Item> VIRID_HANGING_SIGN = registerItem("virid_hanging_sign", () -> new HangingSignItem(STBlocks.VIRID_HANGING_SIGN.get(), STBlocks.VIRID_WALL_HANGING_SIGN.get(), new Item.Properties().stacksTo(16)));

    //AMETHYST & CITRINE
    public static final Supplier<Item> CITRINE_SHARD = registerItem("citrine_shard", () -> new Item(new Item.Properties()));
    public static final Supplier<Item> CITRINE_SPECTACLES = registerItem("citrine_spectacles", () -> new CitrineSpectaclesItem(new Item.Properties().stacksTo(1)));
//    public static final Supplier<Item> DEALMAKER = registerItem("dealmaker", () -> new DealmakerItem(new Item.Properties().stacksTo(1)));

    public static final Supplier<Item> AMETHYST_TORCH = registerItem("amethyst_torch", () -> new StandingAndWallBlockItem(STBlocks.AMETHYST_TORCH.get(), STBlocks.AMETHYST_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));
    public static final Supplier<Item> CITRINE_TORCH = registerItem("citrine_torch", () -> new StandingAndWallBlockItem(STBlocks.CITRINE_TORCH.get(), STBlocks.CITRINE_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));
    public static final Supplier<Item> QUARTZ_TORCH = registerItem("quartz_torch", () -> new StandingAndWallBlockItem(STBlocks.QUARTZ_TORCH.get(), STBlocks.QUARTZ_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));
    public static final Supplier<Item> EMERALD_TORCH = registerItem("emerald_torch", () -> new StandingAndWallBlockItem(STBlocks.EMERALD_TORCH.get(), STBlocks.EMERALD_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));
    public static final Supplier<Item> DIAMOND_TORCH = registerItem("diamond_torch", () -> new StandingAndWallBlockItem(STBlocks.DIAMOND_TORCH.get(), STBlocks.DIAMOND_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));
    public static final Supplier<Item> LAPIS_TORCH = registerItem("lapis_torch", () -> new StandingAndWallBlockItem(STBlocks.LAPIS_TORCH.get(), STBlocks.LAPIS_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));
    //WOLFRAM
    public static final Supplier<Item> RAW_WOLFRAM = registerItem("raw_wolfram", () -> new Item(new Item.Properties()));
    public static final Supplier<Item> WOLFRAM_INGOT = registerItem("wolfram_ingot", () -> {
        if (NLServices.PLATFORM.isModLoaded(STCompat.CAVERNS_AND_CHASMS_MOD_ID)) {
            return new BlockItem(CavernsAndChasmsIntegration.WOLFRAM_INGOT.get(), new Item.Properties());
        } else {
            return new Item(new Item.Properties());
        }
    });
    public static final Supplier<Item> WOLFRAM_NUGGET = registerItem("wolfram_nugget", () -> new Item(new Item.Properties()));
    public static Supplier<Item> WOLFRAM_ROD = registerItem("wolfram_rod", () -> new WolframRodItem(STBlocks.WOLFRAM_ROD.get(), new Item.Properties()
            .attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ATTACK_KNOCKBACK,
                            new AttributeModifier(ResourceLocation.withDefaultNamespace("generic_attack_knockback"),
                                    2.5f, AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .build())));
    public static final ResourceLocation HEALTH_NEGATION_ID = Subterrous.id("generic_health_negation");
    public static final Supplier<Item> WOLFRAM_SWORD = registerItem("wolfram_sword", () -> new SwordItem(STTiers.WOLFRAM, new Item.Properties().attributes(
            ItemAttributeModifiers.builder()
                    .add(STAttributes.GENERIC_HEALTH_NEGATION,
                            new AttributeModifier(HEALTH_NEGATION_ID,
                                    0.04F,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                                    3 + STTiers.WOLFRAM.getAttackDamageBonus(),
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                    -2.8f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_KNOCKBACK,
                            new AttributeModifier(ResourceLocation.withDefaultNamespace("generic_attack_knockback"),
                                    0.5,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .build()
    )));
    public static final Supplier<Item> WOLFRAM_PICKAXE = registerItem("wolfram_pickaxe", () -> new WolframPickaxeItem(STTiers.WOLFRAM, new Item.Properties().attributes(
            ItemAttributeModifiers.builder()
                    .add(STAttributes.GENERIC_HARDNESS_NEGATION,
                            new AttributeModifier(HEALTH_NEGATION_ID,
                                    0.5F,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                                    1 + STTiers.WOLFRAM.getAttackDamageBonus(),
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                    -3.2f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_KNOCKBACK,
                            new AttributeModifier(ResourceLocation.withDefaultNamespace("generic_attack_knockback"),
                                    1,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .build()
    )));
    public static final Supplier<Item> WOLFRAM_AXE = registerItem("wolfram_axe", () -> new WolframAxeItem(STTiers.WOLFRAM, new Item.Properties().attributes(
            ItemAttributeModifiers.builder()
                    .add(STAttributes.GENERIC_HEALTH_NEGATION,
                            new AttributeModifier(Subterrous.id("generic_health_negation"),
                                    0.05F,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(STAttributes.GENERIC_HARDNESS_NEGATION,
                            new AttributeModifier(HEALTH_NEGATION_ID,
                                    0.2F,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                                    5 + STTiers.WOLFRAM.getAttackDamageBonus(),
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                    -3.2f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_KNOCKBACK,
                            new AttributeModifier(ResourceLocation.withDefaultNamespace("generic_attack_knockback"),
                                    1,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .build()
    )));
    public static final Supplier<Item> WOLFRAM_SHOVEL = registerItem("wolfram_shovel", () -> new WolframShovelItem(STTiers.WOLFRAM, new Item.Properties().attributes(
            ItemAttributeModifiers.builder()
                    .add(STAttributes.GENERIC_HARDNESS_NEGATION,
                            new AttributeModifier(HEALTH_NEGATION_ID,
                                    0.5F,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                                    1.5 + STTiers.WOLFRAM.getAttackDamageBonus(),
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                    -3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_KNOCKBACK,
                            new AttributeModifier(ResourceLocation.withDefaultNamespace("generic_attack_knockback"),
                                    1,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .build()
    )));
    public static final Supplier<Item> WOLFRAM_HOE = registerItem("wolfram_hoe", () -> new WolframHoeItem(STTiers.WOLFRAM, new Item.Properties().attributes(
            ItemAttributeModifiers.builder()
                    .add(STAttributes.GENERIC_HARDNESS_NEGATION,
                            new AttributeModifier(HEALTH_NEGATION_ID,
                                    0.5F,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_DAMAGE,
                            new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID,
                         4 - STTiers.WOLFRAM.getAttackDamageBonus(),
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_SPEED,
                            new AttributeModifier(Item.BASE_ATTACK_SPEED_ID,
                                    -3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .add(Attributes.ATTACK_KNOCKBACK,
                            new AttributeModifier(ResourceLocation.withDefaultNamespace("generic_attack_knockback"),
                                    1,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.MAINHAND)
                    .build()
    )));

    public static final Supplier<ArmorItem> WOLFRAM_HELMET = registerItem("wolfram_helmet", () -> new WolframArmorItem(EquipmentSlot.HEAD, "helmet", STArmorMaterials.WOLFRAM, ArmorItem.Type.HELMET, new Item.Properties().stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(37)).attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ARMOR,
                            new AttributeModifier(Subterrous.id("wolfram_helmet_armor"),
                                    3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD)
                    .add(Attributes.ARMOR_TOUGHNESS,
                            new AttributeModifier(Subterrous.id("wolfram_helmet_armor_toughness"),
                                    3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD)
                    .add(Attributes.KNOCKBACK_RESISTANCE,
                            new AttributeModifier(Subterrous.id("wolfram_helmet_knockback_resistance"),
                                    0.25f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD)
                    .add(STAttributes.GENERIC_BUOYANCY,
                            new AttributeModifier(Subterrous.id("wolfram_helmet_buoyancy"),
                                    -1.4f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD)
                    .add(STAttributes.GENERIC_SPRINT_SPEED,
                            new AttributeModifier(Subterrous.id("wolfram_helmet_sprint_speed"),
                                    -0.08f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.HEAD)
                    .build()
    )));
    public static final Supplier<ArmorItem> WOLFRAM_CHESTPLATE = registerItem("wolfram_chestplate", () -> new WolframArmorItem(EquipmentSlot.CHEST, "chestplate", STArmorMaterials.WOLFRAM, ArmorItem.Type.CHESTPLATE, new Item.Properties().stacksTo(1)
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(37)).attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ARMOR,
                            new AttributeModifier(Subterrous.id("wolfram_chestplate_armor"),
                                    8.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST)
                    .add(Attributes.ARMOR_TOUGHNESS,
                            new AttributeModifier(Subterrous.id("wolfram_chestplate_armor_toughness"),
                                    3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST)
                    .add(Attributes.KNOCKBACK_RESISTANCE,
                            new AttributeModifier(Subterrous.id("wolfram_chestplate_knockback_resistance"),
                                    0.25f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST)
                    .add(STAttributes.GENERIC_BUOYANCY,
                            new AttributeModifier(Subterrous.id("wolfram_chestplate_buoyancy"),
                                    -1.8f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST)
                    .add(STAttributes.GENERIC_SPRINT_SPEED,
                            new AttributeModifier(Subterrous.id("wolfram_chestplate_sprint_speed"),
                                    -0.08f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.CHEST)
                    .build()
    )));
    public static final Supplier<ArmorItem> WOLFRAM_LEGGINGS = registerItem("wolfram_leggings", () -> new WolframArmorItem(EquipmentSlot.LEGS, "leggings", STArmorMaterials.WOLFRAM, ArmorItem.Type.LEGGINGS, new Item.Properties().stacksTo(1)
            .durability(ArmorItem.Type.LEGGINGS.getDurability(37)).attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ARMOR,
                            new AttributeModifier(Subterrous.id("wolfram_leggings_armor"),
                                    6.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS)
                    .add(Attributes.ARMOR_TOUGHNESS,
                            new AttributeModifier(Subterrous.id("wolfram_leggings_armor_toughness"),
                                    3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS)
                    .add(Attributes.KNOCKBACK_RESISTANCE,
                            new AttributeModifier(Subterrous.id("wolfram_leggings_knockback_resistance"),
                                    0.25f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS)
                    .add(STAttributes.GENERIC_BUOYANCY,
                            new AttributeModifier(Subterrous.id("wolfram_leggings_buoyancy"),
                                    -1.6f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS)
                    .add(STAttributes.GENERIC_SPRINT_SPEED,
                            new AttributeModifier(Subterrous.id("wolfram_leggings_sprint_speed"),
                                    -0.08f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.LEGS)
                    .build()
    )));
    public static final Supplier<ArmorItem> WOLFRAM_BOOTS = registerItem("wolfram_boots", () -> new WolframArmorItem(EquipmentSlot.FEET, "boots", STArmorMaterials.WOLFRAM, ArmorItem.Type.BOOTS, new Item.Properties().stacksTo(1)
            .durability(ArmorItem.Type.BOOTS.getDurability(37)).attributes(ItemAttributeModifiers.builder()
                    .add(Attributes.ARMOR,
                            new AttributeModifier(Subterrous.id("wolfram_boots_armor"),
                                    3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET)
                    .add(Attributes.ARMOR_TOUGHNESS,
                            new AttributeModifier(Subterrous.id("wolfram_boots_armor_toughness"),
                                    3.0f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET)
                    .add(Attributes.KNOCKBACK_RESISTANCE,
                            new AttributeModifier(Subterrous.id("wolfram_boots_knockback_resistance"),
                                    0.25f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET)
                    .add(STAttributes.GENERIC_BUOYANCY,
                            new AttributeModifier(Subterrous.id("wolfram_boots_buoyancy"),
                                    -1.4f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET)
                    .add(STAttributes.GENERIC_SPRINT_SPEED,
                            new AttributeModifier(Subterrous.id("wolfram_boots_sprint_speed"),
                                    -0.08f,
                                    AttributeModifier.Operation.ADD_VALUE),
                            EquipmentSlotGroup.FEET)
                    .build()
    )));
    public static final Supplier<Item> BULWARK = registerItem("bulwark", () -> tryGetItemClass("net.hecco.subterrous.item.SidedBulwarkItem", new Item.Properties().durability(1600)));

//    public static final Supplier<Item> WOLFRAM_BOLT = registerItem("wolfram_bolt", () -> new WolframBoltItem(new Item.Properties()));

//    public static final Supplier<Item> SUSPICIOUS_SCRAP = registerItem("suspicious_scrap", () -> new Item(new Item.Properties()));
//    public static final Supplier<Item> BRONZE_INGOT = registerItem("bronze_ingot", () -> new Item(new Item.Properties()));


    //SPAWN EGGS
    public static final Supplier<Item> ERYTHMITE_SPAWN_EGG = registerItem("erythmite_spawn_egg", () -> new SpawnEggItem(STEntities.ERYTHMITE.get(), 12984832, 8786944, new Item.Properties()));
    public static final Supplier<Item> SPARKSLIME_SPAWN_EGG = registerItem("sparkslime_spawn_egg", () -> new SpawnEggItem(STEntities.SPARKSLIME.get(), 11141135, 13500420, new Item.Properties()));
    public static final Supplier<Item> MIASMER_SPAWN_EGG = registerItem("miasmer_spawn_egg", () -> new SpawnEggItem(STEntities.MIASMER.get(), 16719904, 3211264, new Item.Properties()));
//    public static final Supplier<Item> CITRINE_GOLEM_SPAWN_EGG = registerItem("citrine_golem_spawn_egg", () -> new SpawnEggItem(STEntities.CITRINE_GOLEM.get(), 0xba5a00, 0xffc236, new Item.Properties()));


    //CREATIVE ONLY
    public static final Supplier<Item> AMBIENCE_DISC_ENDLESS_CITRINE = registerItem("ambience_disc_endless_citrine", () -> new Item(new Item.Properties().jukeboxPlayable(STSounds.AMBIENCE_ENDLESS_CITRINE_KEY).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Supplier<Item> AMBIENCE_DISC_REDSUN = registerItem("ambience_disc_redsun", () -> new Item(new Item.Properties().jukeboxPlayable(STSounds.AMBIENCE_REDSUN_KEY).stacksTo(1).rarity(Rarity.EPIC)));
    public static final Supplier<Item> AMBIENCE_DISC_SCARLET_ASPHYXIATION = registerItem("ambience_disc_scarlet_asphyxiation", () -> new Item(new Item.Properties().jukeboxPlayable(STSounds.AMBIENCE_SCARLET_ASPHYXIATION_KEY).stacksTo(1).rarity(Rarity.EPIC)));


    public static <T extends Item> T tryGetItemClass(String path, Item.Properties properties) {
        try {
            return ReflectionUtils.createReflection(path, new Class<?>[]{Item.Properties.class}, properties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <T extends Item> Supplier<T> registerItem(String id, Supplier<T> item) {
        return NLServices.REGISTRY.registerItem(Subterrous.MOD_ID, id, item);
    }

    public static void register() {
        registerLedgers();
    }
}
