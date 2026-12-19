package net.hecco.subterrous.registry.integration.mods;

import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.mixin.misc.BlockEntityAccessor;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.integration.STCompat;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

import static net.hecco.subterrous.registry.integration.STCompat.BOUNTIFUL_FARES_MOD_ID;

public class BountifulFaresIntegration implements ModIntegration {


    @Override
    public CompatManager getCompatManager() {
        return Subterrous.COMPAT_MANAGER;
    }

    @Override
    public List<String> modIds() {
        return List.of(BOUNTIFUL_FARES_MOD_ID);
    }

    @Override
    public boolean shouldCreateDatapack() {
        return true;
    }

    @Override
    public @Nullable String getDatapackName() {
        return "Bountiful Fares x Subterrous";
    }

    public static Supplier<Block> ROOTWOOD_TRELLIS;
    public static Supplier<Block> VIRID_TRELLIS;
    public static Supplier<Block> ROOTWOOD_PICKETS;
    public static Supplier<Block> VIRID_PICKETS;

    @Override
    public void registerContent() {
        Supplier<BlockBehaviour.Properties> TRELLIS_PROPERTIES = () -> BlockBehaviour.Properties.of().noOcclusion().strength(1.0f).sound(STSounds.LIGHT_WOOD.get()).mapColor(MapColor.NONE).instrument(NoteBlockInstrument.BASS).randomTicks().noOcclusion();
        Supplier<BlockBehaviour.Properties> PICKETS_PROPERTIES = () -> BlockBehaviour.Properties.of().ignitedByLava().mapColor(MapColor.NONE).strength(0.5F).sound(STSounds.LIGHT_WOOD.get()).instrument(NoteBlockInstrument.BASS).forceSolidOff().noOcclusion();
        ROOTWOOD_TRELLIS = registerTrellis("rootwood_trellis", () -> ReflectionUtils.reflectBlock("net.hecco.bountifulfares.definition.block.custom.TrellisBlock", () -> new Block(TRELLIS_PROPERTIES.get()), TRELLIS_PROPERTIES.get()));
        VIRID_TRELLIS = registerTrellis("virid_trellis", () -> ReflectionUtils.reflectBlock("net.hecco.bountifulfares.definition.block.custom.TrellisBlock", () -> new Block(TRELLIS_PROPERTIES.get()), TRELLIS_PROPERTIES.get()));
        ROOTWOOD_PICKETS = registerBlock("rootwood_pickets", () -> ReflectionUtils.reflectBlock("net.hecco.bountifulfares.definition.block.custom.PicketsBlock", () -> new Block(PICKETS_PROPERTIES.get()), PICKETS_PROPERTIES.get()));
        VIRID_PICKETS = registerBlock("virid_pickets", () -> ReflectionUtils.reflectBlock("net.hecco.bountifulfares.definition.block.custom.PicketsBlock", () -> new Block(PICKETS_PROPERTIES.get()), PICKETS_PROPERTIES.get()));
    }

    @Override
    public void onCommonSetup() {
        if (NLServices.PLATFORM.isModLoaded(STCompat.BOUNTIFUL_FARES_MOD_ID)) {
            try {
                ResourceLocation entityId = ResourceLocation.fromNamespaceAndPath(STCompat.BOUNTIFUL_FARES_MOD_ID, "trellis_block_entity");
                Set<Block> trellises = new HashSet<>(((BlockEntityAccessor) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(entityId)).getValidBlocks());
                trellises.add(BountifulFaresIntegration.ROOTWOOD_TRELLIS.get());
                trellises.add(BountifulFaresIntegration.VIRID_TRELLIS.get());
                ((BlockEntityAccessor) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(entityId)).setValidBlocks(trellises);
            } catch (Exception ignored) {
            }
        }
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlock(String id, Supplier<Block> supplier) {
        Supplier<Block> block = (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(BOUNTIFUL_FARES_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(BOUNTIFUL_FARES_MOD_ID, id, supplier));
        registerContent(ResourceLocation.fromNamespaceAndPath(BOUNTIFUL_FARES_MOD_ID, id), NLServices.REGISTRY.registerItem(BOUNTIFUL_FARES_MOD_ID, id, () -> new BlockItem(block.get(), new Item.Properties())));
        return block;
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerTrellis(String id, Supplier<Block> supplier) {
        Supplier<Block> block = (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(BOUNTIFUL_FARES_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(BOUNTIFUL_FARES_MOD_ID, id, supplier));
        registerContent(ResourceLocation.fromNamespaceAndPath(BOUNTIFUL_FARES_MOD_ID, id), NLServices.REGISTRY.registerItem(BOUNTIFUL_FARES_MOD_ID, id, () -> ReflectionUtils.reflectItem("net.hecco.bountifulfares.definition.item.custom.TrellisBlockItem", () -> new BlockItem(block.get(), new Item.Properties()), new Class<?>[] {Block.class, Item.Properties.class}, block.get(), new Item.Properties())));
        return block;
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlockNoItem(String id, Supplier<Block> supplier) {
        return (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(BOUNTIFUL_FARES_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(BOUNTIFUL_FARES_MOD_ID, id, supplier));
    }

    private Item item(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BOUNTIFUL_FARES_MOD_ID, id));
    }

    private Criterion<InventoryChangeTrigger.TriggerInstance> has(Item item) {
        return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of(ItemPredicate.Builder.item().of(item).build())));
    }

    @Override
    public void recipeGeneration(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ROOTWOOD_TRELLIS.get())
                .define('P', STBlocks.ROOTWOOD.getBlock("rootwood_planks").get())
                .define('#', Items.STICK)
                .pattern("# #")
                .pattern(" P ")
                .pattern("# #")
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_planks", has(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get().asItem()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, VIRID_TRELLIS.get())
                .define('P', STBlocks.VIRID.getBlock("virid_planks").get())
                .define('#', Items.STICK)
                .pattern("# #")
                .pattern(" P ")
                .pattern("# #")
                .unlockedBy("has_stick", has(Items.STICK))
                .unlockedBy("has_planks", has(STBlocks.VIRID.getBlock("virid_planks").get().asItem()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ROOTWOOD_PICKETS.get(), 4)
                .define('#', STBlocks.ROOTWOOD.getBlock("rootwood_planks").get())
                .define('S', Items.STICK)
                .pattern("#S#")
                .unlockedBy("has_planks", has(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get().asItem()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, VIRID_PICKETS.get(), 4)
                .define('#', STBlocks.VIRID.getBlock("virid_planks").get())
                .define('S', Items.STICK)
                .pattern("#S#")
                .unlockedBy("has_planks", has(STBlocks.VIRID.getBlock("virid_planks").get().asItem()))
                .save(output);
    }
}
