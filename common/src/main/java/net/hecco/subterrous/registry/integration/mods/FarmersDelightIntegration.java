package net.hecco.subterrous.registry.integration.mods;

import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.mixin.misc.BlockEntityAccessor;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.misc.STAttributes;
import net.hecco.subterrous.registry.misc.STTiers;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

import static net.hecco.subterrous.registry.integration.STCompat.FARMERS_DELIGHT_MOD_ID;
import static net.hecco.subterrous.registry.integration.STCompat.NO_MANS_LAND_MOD_ID;

public class FarmersDelightIntegration implements ModIntegration {
    @Override
    public CompatManager getCompatManager() {
        return Subterrous.COMPAT_MANAGER;
    }

    @Override
    public List<String> modIds() {
        return List.of(FARMERS_DELIGHT_MOD_ID);
    }

    @Override
    public boolean shouldCreateDatapack() {
        return true;
    }

    @Override
    public @Nullable String getDatapackName() {
        return "Farmer's Delight x Subterrous";
    }

    public static Supplier<Block> ROOTWOOD_CABINET;
    public static Supplier<Block> VIRID_CABINET;
    public static Supplier<Item> WOLFRAM_KNIFE;

    @Override
    public void registerContent() {
        ROOTWOOD_CABINET = registerBlock("rootwood_cabinet", () -> ReflectionUtils.reflectBlock("vectorwing.farmersdelight.common.block.CabinetBlock", () -> new Block(Block.Properties.ofFullCopy(Blocks.BARREL)), Block.Properties.ofFullCopy(Blocks.BARREL)));
        VIRID_CABINET = registerBlock("virid_cabinet", () -> ReflectionUtils.reflectBlock("vectorwing.farmersdelight.common.block.CabinetBlock", () -> new Block(Block.Properties.ofFullCopy(Blocks.BARREL)), Block.Properties.ofFullCopy(Blocks.BARREL)));
        WOLFRAM_KNIFE = registerItem("wolfram_knife", () -> ReflectionUtils.reflectItem("vectorwing.farmersdelight.common.item.KnifeItem", () -> new Item(new Item.Properties()), new Class<?>[]{Tier.class, Item.Properties.class}, STTiers.WOLFRAM, new Item.Properties().attributes(createKnifeAttributes(STTiers.WOLFRAM, 0.5f, -2.5f))));
    }

    @Override
    public void onCommonSetup() {
        if (NLServices.PLATFORM.isModLoaded(STCompat.FARMERS_DELIGHT_MOD_ID)) {
            try {
                BlockEntityType<?> entity = BuiltInRegistries.BLOCK_ENTITY_TYPE.get(ResourceLocation.fromNamespaceAndPath(STCompat.FARMERS_DELIGHT_MOD_ID, "cabinet"));
                Set<Block> cabinets = new HashSet<>(((BlockEntityAccessor) entity).getValidBlocks());
                cabinets.add(FarmersDelightIntegration.ROOTWOOD_CABINET.get());
                cabinets.add(FarmersDelightIntegration.VIRID_CABINET.get());
                ((BlockEntityAccessor) entity).setValidBlocks(cabinets);
            } catch (Exception ignored) {
            }
        }
    }

    public static ItemAttributeModifiers createKnifeAttributes(Tier tier, float attackDamage, float attackSpeed) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, attackDamage + tier.getAttackDamageBonus(), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(STAttributes.GENERIC_HEALTH_NEGATION, new AttributeModifier(STItems.HEALTH_NEGATION_ID, 0.06F, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlockNoItem(String id, Supplier<Block> supplier) {
        return (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(FARMERS_DELIGHT_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(FARMERS_DELIGHT_MOD_ID, id, supplier));
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlock(String id, Supplier<Block> supplier) {
        Supplier<Block> block = (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(FARMERS_DELIGHT_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(FARMERS_DELIGHT_MOD_ID, id, supplier));
        registerContent(ResourceLocation.fromNamespaceAndPath(FARMERS_DELIGHT_MOD_ID, id), NLServices.REGISTRY.registerItem(FARMERS_DELIGHT_MOD_ID, id, () -> new BlockItem(block.get(), new Item.Properties())));
        return block;
    }

    @SuppressWarnings("unchecked")
    private Supplier<Item> registerItem(String id, Supplier<Item> supplier) {
        return (Supplier<Item>) registerContent(ResourceLocation.fromNamespaceAndPath(FARMERS_DELIGHT_MOD_ID, id), NLServices.REGISTRY.registerItem(FARMERS_DELIGHT_MOD_ID, id, supplier));
    }

    private Item getItem(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(NO_MANS_LAND_MOD_ID, id));
    }

    private Criterion<InventoryChangeTrigger.TriggerInstance> hasItemCriterion(Item item) {
        return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of(ItemPredicate.Builder.item().of(item).build())));
    }

    @Override
    public void recipeGeneration(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, WOLFRAM_KNIFE.get())
                .define('#', STItems.WOLFRAM_INGOT.get())
                .define('/', Items.STICK)
                .pattern("#")
                .pattern("/")
                .unlockedBy("has_wolfram", hasItemCriterion(STItems.WOLFRAM_INGOT.get()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ROOTWOOD_CABINET.get())
                .define('#', STBlocks.ROOTWOOD.getBlock("rootwood_slab").get())
                .define('_', STBlocks.ROOTWOOD.getBlock("rootwood_trapdoor").get())
                .pattern("###")
                .pattern("_ _")
                .pattern("###")
                .unlockedBy("has_planks", hasItemCriterion(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get().asItem()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, VIRID_CABINET.get())
                .define('#', STBlocks.VIRID.getBlock("virid_slab").get())
                .define('_', STBlocks.VIRID.getBlock("virid_trapdoor").get())
                .pattern("###")
                .pattern("_ _")
                .pattern("###")
                .unlockedBy("has_planks", hasItemCriterion(STBlocks.VIRID.getBlock("virid_planks").get().asItem()))
                .save(output);
    }
}
