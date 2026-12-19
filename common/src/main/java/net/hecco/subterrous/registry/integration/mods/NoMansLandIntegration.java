package net.hecco.subterrous.registry.integration.mods;

import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.registry.content.STBlocks;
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
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import static net.hecco.subterrous.registry.integration.STCompat.*;

public class NoMansLandIntegration implements ModIntegration {


    @Override
    public CompatManager getCompatManager() {
        return Subterrous.COMPAT_MANAGER;
    }

    @Override
    public List<String> modIds() {
        return List.of(NO_MANS_LAND_MOD_ID);
    }

    @Override
    public boolean shouldCreateDatapack() {
        return true;
    }

    @Override
    public @Nullable String getDatapackName() {
        return "NML x Subterrous";
    }

    public static Supplier<Block> VIRID_BOOKSHELF;
    public static Supplier<Block> ROOTWOOD_BOOKSHELF;
    public static Supplier<Block> TRIMMED_ROOTWOOD_PLANKS;
    public static Supplier<Block> TRIMMED_VIRID_PLANKS;

    @Override
    public void registerContent() {
        BlockBehaviour.Properties ROOTWOOD_PROPERTIES = BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0f, 5.0f).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY);
        BlockBehaviour.Properties VIRID_PROPERTIES = BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.LIME).sound(SoundType.CHERRY_WOOD);
        ROOTWOOD_BOOKSHELF = registerBlock("rootwood_bookshelf", () -> new Block(ROOTWOOD_PROPERTIES));
        VIRID_BOOKSHELF = registerBlock("virid_bookshelf", () -> new Block(VIRID_PROPERTIES));
        TRIMMED_ROOTWOOD_PLANKS = registerBlock("trimmed_rootwood_planks", () -> ReflectionUtils.reflectBlock("com.farcr.nomansland.common.block.TrimmedPlankBlock", () -> new Block(ROOTWOOD_PROPERTIES), ROOTWOOD_PROPERTIES));
        TRIMMED_VIRID_PLANKS = registerBlock("trimmed_virid_planks", () -> ReflectionUtils.reflectBlock("com.farcr.nomansland.common.block.TrimmedPlankBlock", () -> new Block(VIRID_PROPERTIES), VIRID_PROPERTIES));
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlock(String id, Supplier<Block> supplier) {
        Supplier<Block> block = (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(NO_MANS_LAND_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(NO_MANS_LAND_MOD_ID, id, supplier));
        registerContent(ResourceLocation.fromNamespaceAndPath(NO_MANS_LAND_MOD_ID, id), NLServices.REGISTRY.registerItem(NO_MANS_LAND_MOD_ID, id, () -> new BlockItem(block.get(), new Item.Properties())));
        return block;
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlockNoItem(String id, Supplier<Block> supplier) {
        return (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(NO_MANS_LAND_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(NO_MANS_LAND_MOD_ID, id, supplier));
    }

    private Item item(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(NO_MANS_LAND_MOD_ID, id));
    }

    private Criterion<InventoryChangeTrigger.TriggerInstance> has(Item item) {
        return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of(ItemPredicate.Builder.item().of(item).build())));
    }

    @Override
    public void recipeGeneration(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ROOTWOOD_BOOKSHELF.get())
                .define('#', STBlocks.ROOTWOOD.getBlock("rootwood_planks").get())
                .define('X', Items.BOOK)
                .pattern("###")
                .pattern("XXX")
                .pattern("###")
                .unlockedBy("has_book", has(Items.BOOK))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, VIRID_BOOKSHELF.get())
                .define('#', STBlocks.VIRID.getBlock("virid_planks").get())
                .define('X', Items.BOOK)
                .pattern("###")
                .pattern("XXX")
                .pattern("###")
                .unlockedBy("has_book", has(Items.BOOK))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, TRIMMED_ROOTWOOD_PLANKS.get())
                .define('#', STBlocks.ROOTWOOD.getBlock("rootwood_planks").get())
                .pattern("#")
                .pattern("#")
                .pattern("#")
                .unlockedBy("has_planks", has(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get().asItem()))
                .save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, TRIMMED_VIRID_PLANKS.get())
                .define('#', STBlocks.VIRID.getBlock("virid_planks").get())
                .pattern("#")
                .pattern("#")
                .pattern("#")
                .unlockedBy("has_planks", has(STBlocks.VIRID.getBlock("virid_planks").get().asItem()))
                .save(output);
    }
}
