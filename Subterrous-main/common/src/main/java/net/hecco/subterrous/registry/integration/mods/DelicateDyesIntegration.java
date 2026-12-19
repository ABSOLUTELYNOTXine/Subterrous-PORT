package net.hecco.subterrous.registry.integration.mods;

import net.hecco.nexuslib.lib.blockFamilyCreator.BlockFamilyCreator;
import net.hecco.nexuslib.lib.blockFamilyCreator.Mineables;
import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.GlassBulbBlock;
import net.hecco.subterrous.definition.block.InventoryNodeBlock;
import net.hecco.subterrous.definition.compat.util.CompatBlockFamilyCreator;
import net.hecco.subterrous.definition.item.LedgerItem;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.Nullable;
import oshi.util.tuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static net.hecco.subterrous.registry.integration.STCompat.DELICATE_DYES_MOD_ID;

public class DelicateDyesIntegration implements ModIntegration {
    public static final ArrayList<String> DYES = new ArrayList<>(List.of("coral", "umber", "canary", "wasabi", "sacramento", "sky", "blurple", "lavender", "sangria", "rose"));

    @Override
    public CompatManager getCompatManager() {
        return Subterrous.COMPAT_MANAGER;
    }

    @Override
    public List<String> modIds() {
        return List.of(DELICATE_DYES_MOD_ID);
    }

    public static final Map<String, Supplier<Block>> GLASS_BULBS = new HashMap<>();
    public static final Map<String, Supplier<Block>> INVENTORY_NODES = new HashMap<>();
    public static final Map<String, Supplier<Item>> LEDGERS = new HashMap<>();
    public static final Map<String, CompatBlockFamilyCreator> MARLSTONES = new HashMap<>();

    @Override
    @SuppressWarnings("unchecked")
    public void registerContent() {
        for (String color : DYES) {
            if (NLServices.PLATFORM.isDatagen()) {
                NLServices.REGISTRY.registerItem(DELICATE_DYES_MOD_ID, color + "_dye", () -> new Item(new Item.Properties()));
                NLServices.REGISTRY.registerItem(DELICATE_DYES_MOD_ID, color + "_stained_glass", () -> new Item(new Item.Properties()));
            }

            GLASS_BULBS.put(color, registerBlock(color + "_glass_bulb", () -> new GlassBulbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).mapColor(MapColor.NONE).lightLevel((state) -> state.getValue(BlockStateProperties.LIT) ? 12 : 0))));

            INVENTORY_NODES.put(color, (Supplier<Block>)registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_inventory_node"), NLServices.REGISTRY.registerBlockNoItem(DELICATE_DYES_MOD_ID, color + "_inventory_node", () -> new InventoryNodeBlock(BlockBehaviour.Properties.ofFullCopy(STBlocks.INVENTORY_NODES.get(DyeColor.WHITE).get()), color))));
            registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_inventory_node"), NLServices.REGISTRY.registerItem(DELICATE_DYES_MOD_ID, color + "_inventory_node", () -> new BlockItem(INVENTORY_NODES.get(color).get(), new Item.Properties())));


            LEDGERS.put(color, (Supplier<Item>)registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_ledger"), NLServices.REGISTRY.registerItem(DELICATE_DYES_MOD_ID,color + "_ledger", () -> new LedgerItem(new Item.Properties().stacksTo(1), color))));

            MARLSTONES.put(color, (CompatBlockFamilyCreator) new CompatBlockFamilyCreator(DELICATE_DYES_MOD_ID, color + "_marlstone", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE), this.getCompatManager(), this)
                    .block("", "", color + "_marlstone", Mineables.PICKAXE, true).setRecipeGroup("marlstone_stairs").stairs().setRecipeGroup("marlstone_slab").slab().setRecipeGroup("marlstone_wall").wall().resetRecipeGroup()
                    .resetRecipeGroup().block("", "bricks", color + "_marlstone", Mineables.PICKAXE, true).updateAffixes("", "brick").setRecipeGroup("marlstone_brick_stairs").stairs().setRecipeGroup("marlstone_brick_slab").slab().setRecipeGroup("marlstone_brick_wall").wall().resetRecipeGroup()
            );
        }
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlockNoItem(String id, Supplier<Block> supplier) {
        return (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(DELICATE_DYES_MOD_ID, id, supplier));
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlock(String id, Supplier<Block> supplier) {
        Supplier<Block> block = (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(DELICATE_DYES_MOD_ID, id, supplier));
        registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, id), NLServices.REGISTRY.registerItem(DELICATE_DYES_MOD_ID, id, () -> new BlockItem(block.get(), new Item.Properties())));
        return block;
    }

    @SuppressWarnings("unchecked")
    private Supplier<Item> registerItem(String id, Supplier<Item> supplier) {
        return (Supplier<Item>) registerContent(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, id), NLServices.REGISTRY.registerItem(DELICATE_DYES_MOD_ID, id, supplier));
    }



    private Item item(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, id));
    }

    @Override
    public boolean shouldCreateDatapack() {
        return true;
    }

    @Override
    public @Nullable String getDatapackName() {
        return "Delicate Dyes x Subterrous";
    }

    @Override
    public void recipeGeneration(RecipeOutput exporter) {
        for (String color : DYES) {
            ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, INVENTORY_NODES.get(color).get(), 1)
                    .pattern("SAS")
                    .pattern("S#S")
                    .pattern("SRS")
                    .define('#', BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_dye")))
                    .define('A', STItems.ANTENNA.get())
                    .define('R', Items.REDSTONE)
                    .define('S', Items.STICK)
                    .unlockedBy("has_antenna", has(Subterrous.id("antenna")))
                    .unlockedBy("has_ledger", has(STTags.ItemTags.LEDGERS))
                    .group("inventory_node")
                    .save(exporter);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, LEDGERS.get(color).get())
                    .requires(Items.WRITABLE_BOOK)
                    .requires(STItems.ANTENNA.get(), 2)
                    .requires(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_dye")))
                    .unlockedBy("has_antenna", has(Subterrous.id("antenna")))
                    .unlockedBy("has_inventory_node", has(STTags.ItemTags.INVENTORY_NODES))
                    .group("ledger")
                    .save(exporter);

            ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, LEDGERS.get(color).get())
                    .requires(Items.BOOK)
                    .requires(Items.INK_SAC)
                    .requires(Items.FEATHER)
                    .requires(STItems.ANTENNA.get(), 2)
                    .requires(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_dye")))
                    .unlockedBy("has_antenna", has(Subterrous.id("antenna")))
                    .unlockedBy("has_inventory_node", has(STTags.ItemTags.INVENTORY_NODES))
                    .group("ledger")
                    .save(exporter, color + "_ledger_alt");

            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, GLASS_BULBS.get(color).get(), 3)
                    .pattern(" # ")
                    .pattern("#R#")
                    .pattern(" W ")
                    .define('#', BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, color + "_stained_glass")))
                    .define('R', Items.REDSTONE)
                    .define('W', STItems.WOLFRAM_NUGGET.get())
                    .unlockedBy("has_wolfram_ingot", has(BuiltInRegistries.ITEM.getKey(STItems.WOLFRAM_INGOT.get())))
                    .unlockedBy("has_wolfram_nugget", has(BuiltInRegistries.ITEM.getKey(STItems.WOLFRAM_INGOT.get())))
                    .group("glass_bulb")
                    .save(exporter);
        }

        for (Map.Entry<String, CompatBlockFamilyCreator> block : MARLSTONES.entrySet()) {
            String dye = block.getKey();
            BlockFamilyCreator fam = block.getValue();
            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, fam.getBlock(dye + "_marlstone").get(), 8)
                    .define('#', STBlocks.MARLSTONE.getBlock("marlstone").get())
                    .define('X', BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(DELICATE_DYES_MOD_ID, dye + "_dye")))
                    .pattern("###")
                    .pattern("#X#")
                    .pattern("###")
                    .group("colored_marlstone")
                    .unlockedBy("has_marlstone", has(BuiltInRegistries.ITEM.getKey(STBlocks.MARLSTONE.getBlock("marlstone").get().asItem())))
                    .save(exporter);

            Block base = fam.getBlock(dye + "_marlstone").get();
            Block polished = fam.getBlock(dye + "_marlstone_bricks").get();
            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, polished, 4).define('S', base).pattern("SS").pattern("SS")
                    .unlockedBy("has_marlstone", has(BuiltInRegistries.ITEM.getKey(base.asItem())))
                    .group("marlstone_bricks")
                    .save(exporter);

            block.getValue().generateRecipes(exporter);
        }
    }

    @Override
    public Pair<List<Map.Entry<ItemLike, Pair<ItemLike, Integer>>>, List<Map.Entry<ItemLike, Pair<ItemLike, Integer>>>> recipeGeneration(RecipeOutput output, List<Map.Entry<ItemLike, Pair<ItemLike, Integer>>> recipes, List<Map.Entry<ItemLike, Pair<ItemLike, Integer>>> shadowRecipes) {
        for (String i : DYES) {
            String color = i + "_";
            sswStonecutting(recipes, MARLSTONES.get(i),  color + "marlstone", MARLSTONES.get(i).getBlock( color + "marlstone").get());
            recipes.add(Map.entry(MARLSTONES.get(i).getBlock(color + "marlstone").get(), new Pair<>(MARLSTONES.get(i).getBlock( color + "marlstone_bricks").get(), 1)));
            sswStonecutting(recipes, MARLSTONES.get(i),  color + "marlstone_brick", MARLSTONES.get(i).getBlock( color + "marlstone_bricks").get());
        }
        return new Pair<>(recipes, shadowRecipes);
    }

    private void sswStonecutting(List<Map.Entry<ItemLike, Pair<ItemLike, Integer>>> stonecutterRecipeTreeGenerator, BlockFamilyCreator set, String name, Block base) {
        stonecutterRecipeTreeGenerator.add(Map.entry(base, new Pair<>(set.getBlock(name + "_stairs").get(), 1)));
        stonecutterRecipeTreeGenerator.add(Map.entry(base, new Pair<>(set.getBlock(name + "_slab").get(), 2)));
        stonecutterRecipeTreeGenerator.add(Map.entry(base, new Pair<>(set.getBlock(name + "_wall").get(), 1)));
    }
}
