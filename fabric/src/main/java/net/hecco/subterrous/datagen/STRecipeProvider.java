package net.hecco.subterrous.datagen;

import com.google.common.collect.ImmutableList;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.hecco.nexuslib.datagen.NLRecipeProvider;
import net.hecco.nexuslib.datagen.StonecutterRecipeTreeGenerator;
import net.hecco.nexuslib.lib.blockFamilyCreator.BlockFamilyCreator;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.STRegistryHelp;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class STRecipeProvider extends NLRecipeProvider {
    public STRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(Subterrous.MOD_ID, output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.PINK_DYE, 1)
                .requires(STBlocks.PINK_AZALEA_LILIES.get().asItem()).group("pink_dye")
                .unlockedBy(getHasName(Items.PINK_DYE), has(Items.PINK_DYE))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.WHITE_DYE, 1)
                .requires(STBlocks.WHITE_AZALEA_LILIES.get().asItem()).group("white_dye")
                .unlockedBy(getHasName(Items.WHITE_DYE), has(Items.WHITE_DYE))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.YELLOW_DYE, 1)
                .requires(STBlocks.YELLOW_AZALEA_LILIES.get().asItem()).group("yellow_dye")
                .unlockedBy(getHasName(Items.YELLOW_DYE), has(Items.YELLOW_DYE))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.SPARKGEL_ARROW.get(), 4)
                .pattern(" # ")
                .pattern("#C#")
                .pattern(" # ")
                .define('#', Items.ARROW)
                .define('C', STItems.SPARKGEL.get())
                .unlockedBy(getHasName(Items.ARROW), has(Items.ARROW))
                .unlockedBy(getHasName(STItems.SPARKGEL.get()), has(STItems.SPARKGEL.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, STItems.GOLDEN_ROOT_FRUIT.get())
                .pattern("GGG")
                .pattern("G#G")
                .pattern("GGG")
                .define('G', Items.GOLD_INGOT)
                .define('#', STItems.ROOT_FRUIT.get())
                .unlockedBy(getHasName(STItems.ROOT_FRUIT.get()), has(STItems.ROOT_FRUIT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.NOTE_CHANNEL.get(), 2)
                .pattern("###")
                .pattern("ARA")
                .pattern("###")
                .define('A', Items.AMETHYST_SHARD)
                .define('#', ItemTags.PLANKS)
                .define('R', Items.REDSTONE)
                .unlockedBy(getHasName(Items.AMETHYST_SHARD), has(Items.AMETHYST_SHARD))
                .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, STItems.WOLFRAM_ROD.get(), 3)
                .pattern("#")
                .pattern("#")
                .pattern("#")
                .define('#', STItems.WOLFRAM_NUGGET.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_NUGGET.get()), has(STItems.WOLFRAM_NUGGET.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.THROWING_PICK.get(), 4)
                .pattern("IC ")
                .pattern(" #C")
                .pattern(" # ")
                .define('#', Items.STICK)
                .define('C', Items.COPPER_INGOT)
                .define('I', Items.IRON_INGOT)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.WOLFRAM_PICKAXE.get(), 1)
                .pattern("###")
                .pattern(" @ ")
                .pattern(" @ ")
                .define('#', STItems.WOLFRAM_INGOT.get()).define('@', Items.STICK)
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.WOLFRAM_AXE.get(), 1)
                .pattern("##")
                .pattern("#@")
                .pattern(" @")
                .define('#', STItems.WOLFRAM_INGOT.get()).define('@', Items.STICK)
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.WOLFRAM_SWORD.get(), 1)
                .pattern("#")
                .pattern("#")
                .pattern("@")
                .define('#', STItems.WOLFRAM_INGOT.get()).define('@', Items.STICK)
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.WOLFRAM_HOE.get(), 1)
                .pattern("##")
                .pattern(" @")
                .pattern(" @")
                .define('#', STItems.WOLFRAM_INGOT.get()).define('@', Items.STICK)
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.WOLFRAM_SHOVEL.get(), 1)
                .pattern("#")
                .pattern("@")
                .pattern("@")
                .define('#', STItems.WOLFRAM_INGOT.get()).define('@', Items.STICK)
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.WOLFRAM_HELMET.get(), 1)
                .pattern("###")
                .pattern("# #")
                .define('#', STItems.WOLFRAM_INGOT.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.WOLFRAM_CHESTPLATE.get(), 1)
                .pattern("# #")
                .pattern("###")
                .pattern("###")
                .define('#', STItems.WOLFRAM_INGOT.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.WOLFRAM_LEGGINGS.get(), 1)
                .pattern("###")
                .pattern("# #")
                .pattern("# #")
                .define('#', STItems.WOLFRAM_INGOT.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.WOLFRAM_BOOTS.get(), 1)
                .pattern("# #")
                .pattern("# #")
                .define('#', STItems.WOLFRAM_INGOT.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, STItems.BULWARK.get(), 1)
                .pattern("III")
                .pattern("#B#")
                .pattern(" # ")
                .define('#', ItemTags.PLANKS)
                .define('B', STBlocks.WOLFRAM_BLOCK.get())
                .define('I', STItems.WOLFRAM_INGOT.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .save(exporter);

        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, STItems.WOLFRAM_INGOT.get(), RecipeCategory.BUILDING_BLOCKS, STBlocks.WOLFRAM_BLOCK.get(),
                "wolfram_ingot_from_wolfram_block", "wolfram_ingot");

        nineBlockStorageRecipesWithCustomPacking(exporter, RecipeCategory.MISC, STItems.WOLFRAM_NUGGET.get(), RecipeCategory.MISC, STItems.WOLFRAM_INGOT.get(),
                "wolfram_ingot_from_nuggets", "wolfram_ingot");

        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, STItems.RAW_WOLFRAM.get(), RecipeCategory.BUILDING_BLOCKS, STBlocks.RAW_WOLFRAM_BLOCK.get(),
                "raw_wolfram_from_raw_wolfram_block", "raw_wolfram");

        final ImmutableList<ItemLike> WOLFRAM_SMELTABLES = ImmutableList.of(STItems.RAW_WOLFRAM.get(), STBlocks.WOLFRAM_ORE.get(), STBlocks.DEEPSLATE_WOLFRAM_ORE.get());

        oreSmelting(exporter, WOLFRAM_SMELTABLES, RecipeCategory.MISC, STItems.WOLFRAM_INGOT.get(), 1.0F, 200, "wolfram_ingot");
        oreBlasting(exporter, WOLFRAM_SMELTABLES, RecipeCategory.MISC, STItems.WOLFRAM_INGOT.get(), 1.0F, 100, "wolfram_ingot");

        smeltingResultFromBase(exporter, Items.GREEN_DYE, STItems.CONFERVA.get());


        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get(), 2)
                .pattern("#!#")
                .pattern("#@#")
                .pattern("###")
                .define('#', Items.DIAMOND).define('@', Items.TUFF).define('!', STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get())
                .unlockedBy(getHasName(Items.DIAMOND), has(Items.DIAMOND))
                .save(exporter);

        for (Map.Entry<DyeColor, Supplier<Block>> entry : STBlocks.GLASS_BULBS.entrySet()) {
            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, entry.getValue().get(), 3)
                    .pattern(" # ")
                    .pattern("#R#")
                    .pattern(" W ")
                    .define('#', BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("minecraft", entry.getKey() == null ? "glass" : entry.getKey().getName() + "_stained_glass")))
                    .define('R', Items.REDSTONE)
                    .define('W', STItems.WOLFRAM_NUGGET.get())
                    .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                    .unlockedBy(getHasName(STItems.WOLFRAM_NUGGET.get()), has(STItems.WOLFRAM_NUGGET.get()))
                    .group("glass_bulb")
                    .save(exporter);
        }


        //REDSTONE

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, STBlocks.REDSTONE_CRUST.get(), 1)
                .pattern("B")
                .pattern("#")
                .define('#', Items.STONE)
                .define('B', STBlocks.REDSTONE_BUDS.get())
                .unlockedBy(getHasName(STBlocks.REDSTONE_BUDS.get()), has(STBlocks.REDSTONE_BUDS.get()))
                .group("redstone_crust")
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, STBlocks.DEEPSLATE_REDSTONE_CRUST.get(), 1)
                .pattern("B")
                .pattern("#")
                .define('#', Items.DEEPSLATE)
                .define('B', STBlocks.REDSTONE_BUDS.get())
                .unlockedBy(getHasName(STBlocks.REDSTONE_BUDS.get()), has(STBlocks.REDSTONE_BUDS.get()))
                .group("redstone_crust")
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.CALIBRATED_REDSTONE_HEART.get(), 1)
                .pattern(" Q ")
                .pattern("Q#Q")
                .pattern("IRI")
                .define('#', STBlocks.REDSTONE_HEART.get())
                .define('R', Items.REDSTONE)
                .define('Q', Items.QUARTZ)
                .define('I', Items.IRON_INGOT)
                .unlockedBy(getHasName(STBlocks.REDSTONE_HEART.get()), has(STBlocks.REDSTONE_HEART.get()))
                .unlockedBy(getHasName(Items.QUARTZ), has(Items.QUARTZ))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.CALIBRATED_DAYLIGHT_DETECTOR.get(), 1)
                .pattern(" C ")
                .pattern("C#C")
                .pattern(" c ")
                .define('#', Items.DAYLIGHT_DETECTOR)
                .define('C', STItems.CITRINE_SHARD.get())
                .define('c', Items.CLOCK)
                .unlockedBy(getHasName(Items.DAYLIGHT_DETECTOR), has(Items.DAYLIGHT_DETECTOR))
                .unlockedBy(getHasName(STItems.CITRINE_SHARD.get()), has(STItems.CITRINE_SHARD.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.STOCHASTOR.get(), 1)
                .pattern(" R ")
                .pattern("RDR")
                .pattern("SSS")
                .define('S', Blocks.STONE)
                .define('R', Items.REDSTONE_TORCH)
                .define('D', STItems.REDRIFT_BOTTLE.get())
                .unlockedBy(getHasName(STItems.REDRIFT_BOTTLE.get()), has(STItems.REDRIFT_BOTTLE.get()))
                .unlockedBy(getHasName(Items.REDSTONE_TORCH), has(Items.REDSTONE_TORCH))
                .save(exporter);

        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.REDSTONE_CRYSTAL_BLOCK.get(), STBlocks.REDSTONE_CLUSTER.get());

        nineBlockStorageRecipesRecipesWithCustomUnpacking(exporter, RecipeCategory.MISC, STItems.SPARKGEL.get(), RecipeCategory.REDSTONE, STBlocks.SPARKGEL_BLOCK.get(),
                "sparkgel_from_sparkgel_block", "sparkgel");

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, STBlocks.REDSTONE_LANTERN.get(), 1)
                .pattern("###")
                .pattern("#T#")
                .pattern("###")
                .define('#', Items.IRON_NUGGET)
                .define('T', Items.REDSTONE_TORCH)
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
                .unlockedBy(getHasName(Items.REDSTONE_TORCH), has(Items.REDSTONE_TORCH))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.REDSTONE_BORE.get(), 1)
                .pattern("DDW")
                .pattern("RS ")
                .pattern("DDW")
                .define('W', STItems.WOLFRAM_INGOT.get())
                .define('D', Items.COBBLED_DEEPSLATE)
                .define('R', Items.REDSTONE)
                .define('S', STItems.SPARKGEL.get())
                .unlockedBy(getHasName(STItems.WOLFRAM_INGOT.get()), has(STItems.WOLFRAM_INGOT.get()))
                .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                .unlockedBy(getHasName(STItems.SPARKGEL.get()), has(STItems.SPARKGEL.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.DNT.get(), 1)
                .pattern("GSG")
                .pattern("SRS")
                .pattern("GSG")
                .define('G', Items.REDSTONE)
                .define('R', STItems.REDRIFT_BOTTLE.get())
                .define('S', ItemTags.SMELTS_TO_GLASS)
                .unlockedBy(getHasName(STItems.REDRIFT_BOTTLE.get()), has(STItems.REDRIFT_BOTTLE.get()))
                .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, STItems.DNT_MINECART.get())
                .requires(STBlocks.DNT.get())
                .requires(Items.MINECART)
                .unlockedBy("has_minecart", has(Items.MINECART))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.REDSTONE_NODE.get(), 2)
                .pattern("A A")
                .pattern("R#R")
                .define('#', ItemTags.STONE_CRAFTING_MATERIALS)
                .define('A', STItems.ANTENNA.get())
                .define('R', Items.REDSTONE)
                .unlockedBy(getHasName(STItems.ANTENNA.get()), has(STItems.ANTENNA.get()))
                .unlockedBy(getHasName(Items.IRON_INGOT), has(Items.IRON_INGOT))
                .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.TRANSPONDER_COMPASS.get(), 1)
                .pattern(" A ")
                .pattern("R#R")
                .pattern(" A ")
                .define('#', Items.COMPASS)
                .define('A', STItems.ANTENNA.get())
                .define('R', Items.REDSTONE)
                .unlockedBy(getHasName(STItems.ANTENNA.get()), has(STItems.ANTENNA.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.STOPWATCH.get())
                .pattern(" # ")
                .pattern("#P#")
                .pattern(" R ")
                .define('#', Items.COPPER_INGOT)
                .define('P', Items.PAPER)
                .define('R', Items.REDSTONE)
                .unlockedBy(getHasName(Items.COPPER_INGOT), has(Items.COPPER_INGOT))
                .unlockedBy(getHasName(Items.REDSTONE), has(Items.REDSTONE))
                .save(exporter);

        for (DyeColor color : Arrays.stream(DyeColor.values()).limit(16).toList()) {
            ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, STBlocks.INVENTORY_NODES.get(color).get(), 1)
                    .pattern("SAS")
                    .pattern("S#S")
                    .pattern("SRS")
                    .define('#', BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_dye")))
                    .define('A', STItems.ANTENNA.get())
                    .define('R', Items.REDSTONE)
                    .define('S', Items.STICK)
                    .unlockedBy(getHasName(STItems.ANTENNA.get()), has(STItems.ANTENNA.get()))
                    .unlockedBy("has_ledger", has(STTags.ItemTags.LEDGERS))
                    .group("inventory_node")
                    .save(exporter);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, STItems.LEDGERS.get(color).get())
                    .requires(Items.WRITABLE_BOOK)
                    .requires(STItems.ANTENNA.get(), 2)
                    .requires(BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_dye")))
                    .unlockedBy(getHasName(STItems.ANTENNA.get()), has(STItems.ANTENNA.get()))
                    .unlockedBy("has_inventory_node", has(STTags.ItemTags.INVENTORY_NODES))
                    .group("ledger")
                    .save(exporter);

            ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, STItems.LEDGERS.get(color).get())
                    .requires(Items.BOOK)
                    .requires(Items.INK_SAC)
                    .requires(Items.FEATHER)
                    .requires(STItems.ANTENNA.get(), 2)
                    .requires(BuiltInRegistries.ITEM.get(ResourceLocation.withDefaultNamespace(color.getName() + "_dye")))
                    .unlockedBy(getHasName(STItems.ANTENNA.get()), has(STItems.ANTENNA.get()))
                    .unlockedBy("has_inventory_node", has(STTags.ItemTags.INVENTORY_NODES))
                    .group("ledger")
                    .save(exporter, color.getName() + "_ledger_alt");
        }


        offerCrystalTorch(exporter, STBlocks.AMETHYST_TORCH.get().asItem(), Items.AMETHYST_SHARD);
        offerCrystalTorch(exporter, STBlocks.CITRINE_TORCH.get().asItem(), STItems.CITRINE_SHARD.get());
        offerCrystalTorch(exporter, STBlocks.QUARTZ_TORCH.get().asItem(), Items.QUARTZ);
        offerCrystalTorch(exporter, STBlocks.EMERALD_TORCH.get().asItem(), Items.EMERALD);
        offerCrystalTorch(exporter, STBlocks.DIAMOND_TORCH.get().asItem(), Items.DIAMOND);
        offerCrystalTorch(exporter, STBlocks.LAPIS_TORCH.get().asItem(), Items.LAPIS_LAZULI);

        Block planks = STBlocks.ROOTWOOD.getBlock("rootwood_planks").get();
        planksFromLog(exporter, planks, STTags.ItemTags.ROOTWOOD_LOGS, 4);
        woodFromLogs(exporter, STBlocks.ROOTWOOD.getBlock("rootwood").get(), STBlocks.ROOTWOOD.getBlock("rootwood_log").get());
        woodFromLogs(exporter, STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get(), STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get());
        doorBuilder(STBlocks.ROOTWOOD.getBlock("rootwood_door").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        trapdoorBuilder(STBlocks.ROOTWOOD.getBlock("rootwood_trapdoor").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        fenceBuilder(STBlocks.ROOTWOOD.getBlock("rootwood_fence").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        fenceGateBuilder(STBlocks.ROOTWOOD.getBlock("rootwood_fence_gate").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        pressurePlate(exporter, STBlocks.ROOTWOOD.getBlock("rootwood_pressure_plate").get(), planks);
        stairBuilder(STBlocks.ROOTWOOD.getBlock("rootwood_stairs").get(), Ingredient.of(planks));
        buttonBuilder(STBlocks.ROOTWOOD.getBlock("rootwood_button").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, STBlocks.ROOTWOOD.getBlock("rootwood_slab").get(), Ingredient.of(planks));
        signBuilder(STItems.ROOTWOOD_SIGN.get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        hangingSign(exporter, STItems.ROOTWOOD_HANGING_SIGN.get(), STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get());
        woodenBoat(exporter, STItems.ROOTWOOD_BOAT.get(), planks);
        chestBoat(exporter, STItems.ROOTWOOD_CHEST_BOAT.get(), STItems.ROOTWOOD_BOAT.get());

        planks = STBlocks.VIRID.getBlock("virid_planks").get();
        planksFromLog(exporter, planks, STTags.ItemTags.VIRID_LOGS, 4);
        woodFromLogs(exporter, STBlocks.VIRID.getBlock("virid_wood").get(), STBlocks.VIRID.getBlock("virid_log").get());
        woodFromLogs(exporter, STBlocks.VIRID.getBlock("stripped_virid_wood").get(), STBlocks.VIRID.getBlock("stripped_virid_log").get());
        doorBuilder(STBlocks.VIRID.getBlock("virid_door").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        trapdoorBuilder(STBlocks.VIRID.getBlock("virid_trapdoor").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        fenceBuilder(STBlocks.VIRID.getBlock("virid_fence").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        fenceGateBuilder(STBlocks.VIRID.getBlock("virid_fence_gate").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        pressurePlate(exporter, STBlocks.VIRID.getBlock("virid_pressure_plate").get(), planks);
        stairBuilder(STBlocks.VIRID.getBlock("virid_stairs").get(), Ingredient.of(planks));
        buttonBuilder(STBlocks.VIRID.getBlock("virid_button").get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, STBlocks.VIRID.getBlock("virid_slab").get(), Ingredient.of(planks));
        signBuilder(STItems.VIRID_SIGN.get(), Ingredient.of(planks)).unlockedBy(getHasName(planks), has(planks)).save(exporter);
        hangingSign(exporter, STItems.VIRID_HANGING_SIGN.get(), STBlocks.VIRID.getBlock("stripped_virid_log").get());
        woodenBoat(exporter, STItems.VIRID_BOAT.get(), planks);
        chestBoat(exporter, STItems.VIRID_CHEST_BOAT.get(), STItems.VIRID_BOAT.get());

//        woodFromLogs(exporter, STBlocks.ARCHIVY_STEM.get(), STBlocks.ARCHIVY_CORDON.get());

        StonecutterRecipeTreeGenerator stonecutterRecipeTreeGenerator = new StonecutterRecipeTreeGenerator();

        offerFlowerCrownRecipe(exporter, STItems.PINK_AZALEA_LILIES.get(), STItems.PINK_AZALEA_CROWN.get());
        offerFlowerCrownRecipe(exporter, STItems.YELLOW_AZALEA_LILIES.get(), STItems.YELLOW_AZALEA_CROWN.get());
        offerFlowerCrownRecipe(exporter, STItems.WHITE_AZALEA_LILIES.get(), STItems.WHITE_AZALEA_CROWN.get());

        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.CITRINE_BLOCK.get(), STItems.CITRINE_SHARD.get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.AMETHYST.getBlock("cut_amethyst").get(), Blocks.AMETHYST_BLOCK);
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.CITRINE.getBlock("cut_citrine").get(), STBlocks.CITRINE_BLOCK.get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.AMETRINE.getBlock("cut_ametrine").get(), STBlocks.AMETRINE_BLOCK.get());
        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.CHISELED_AMETHYST.get(), STBlocks.AMETHYST.getBlock("cut_amethyst_slab").get());
        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.CHISELED_CITRINE.get(), STBlocks.CITRINE.getBlock("cut_citrine_slab").get());
        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.CHISELED_AMETRINE.get(), STBlocks.AMETRINE.getBlock("cut_ametrine_slab").get());
        chiseled(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.GABBRO.getBlock("chiseled_gabbro_bricks").get(), STBlocks.GABBRO.getBlock("gabbro_brick_slab").get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_bricks").get(), Items.POLISHED_GRANITE);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.GRANITE_EXTENSION.getBlock("granite_pillar").get(), 2)
                .define('#', Blocks.POLISHED_GRANITE)
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(Blocks.POLISHED_GRANITE), has(Blocks.POLISHED_GRANITE))
                .save(exporter);


        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_bricks").get(), Items.POLISHED_DIORITE);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.DIORITE_EXTENSION.getBlock("diorite_pillar").get(), 2)
                .define('#', Blocks.POLISHED_DIORITE)
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(Blocks.POLISHED_DIORITE), has(Blocks.POLISHED_DIORITE))
                .save(exporter);


        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_bricks").get(), Items.POLISHED_ANDESITE);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.ANDESITE_EXTENSION.getBlock("andesite_pillar").get(), 2)
                .define('#', Blocks.POLISHED_ANDESITE)
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(Blocks.POLISHED_ANDESITE), has(Blocks.POLISHED_ANDESITE))
                .save(exporter);



        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.DACITE.getBlock("polished_dacite").get(), STBlocks.DACITE.getBlock("dacite").get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.DACITE.getBlock("polished_dacite_bricks").get(), STBlocks.DACITE.getBlock("polished_dacite").get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.DACITE.getBlock("dacite_pillar").get(), 2)
                .define('#', STBlocks.DACITE.getBlock("polished_dacite").get())
                .pattern("#")
                .pattern("#")
                .unlockedBy(getHasName(STBlocks.DACITE.getBlock("polished_dacite").get()), has(STBlocks.DACITE.getBlock("polished_dacite").get()))
                .save(exporter);

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.GABBRO.getBlock("polished_gabbro").get(), STBlocks.GABBRO.getBlock("gabbro").get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.GABBRO.getBlock("gabbro_bricks").get(), STBlocks.GABBRO.getBlock("polished_gabbro").get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.GABBRO.getBlock("gabbro_tiles").get(), STBlocks.GABBRO.getBlock("gabbro_bricks").get());

//        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.SHALE.getBlock("polished_shale").get(), STBlocks.SHALE.getBlock("shale").get());
        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.SHALE.getBlock("shale_bricks").get(), STBlocks.SHALE.getBlock("shale").get());

        polished(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.ARKOSE.getBlock("cut_arkose").get(), STBlocks.ARKOSE.getBlock("arkose").get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.AMETRINE.getBlock("cut_ametrine").get(), 4)
                .define('A', STBlocks.AMETHYST.getBlock("cut_amethyst").get())
                .define('C', STBlocks.CITRINE.getBlock("cut_citrine").get())
                .pattern("AC")
                .pattern("CA")
                .unlockedBy(getHasName(STBlocks.AMETHYST.getBlock("cut_amethyst").get()), has(STBlocks.AMETHYST.getBlock("cut_amethyst").get()))
                .unlockedBy(getHasName(STBlocks.CITRINE.getBlock("cut_citrine").get()), has(STBlocks.CITRINE.getBlock("cut_citrine").get()))
                .save(exporter, "cut_ametrine_checker_cut");
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.AMETRINE.getBlock("cut_ametrine").get(), 4)
                .define('A', Blocks.AMETHYST_BLOCK)
                .define('C', STBlocks.CITRINE_BLOCK.get())
                .pattern("AC")
                .pattern("CA")
                .unlockedBy(getHasName(Blocks.AMETHYST_BLOCK), has(Blocks.AMETHYST_BLOCK))
                .unlockedBy(getHasName(STBlocks.CITRINE_BLOCK.get()), has(STBlocks.CITRINE_BLOCK.get()))
                .save(exporter, "cut_ametrine_checker");

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, STItems.CITRINE_SPECTACLES.get())
                .pattern("# #")
                .pattern("C#C")
                .define('#', Items.IRON_INGOT)
                .define('C', STItems.CITRINE_SHARD.get())
                .unlockedBy(getHasName(STItems.CITRINE_SHARD.get()), has(STItems.CITRINE_SHARD.get()))
                .save(exporter);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.LUCENT_GLASS.get(), 2)
                .pattern(" C ")
                .pattern("C#C")
                .pattern(" C ")
                .define('#', Items.GLASS)
                .define('C', STItems.CITRINE_SHARD.get())
                .unlockedBy(getHasName(STItems.CITRINE_SHARD.get()), has(STItems.CITRINE_SHARD.get()))
                .save(exporter);
        stainedGlassPaneFromStainedGlass(exporter, STBlocks.LUCENT_GLASS_PANE.get(), STBlocks.LUCENT_GLASS.get());

        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.MARL.get(), STItems.MARL_BALL.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.ARKOSE.getBlock("arkose").get(), 4).define('#', STBlocks.GRUS.get()).pattern("##").pattern("##").unlockedBy("has_grus", has(STBlocks.GRUS.get())).save(exporter);

        twoByTwoPacker(exporter, RecipeCategory.BUILDING_BLOCKS, STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get(), STItems.GRAY_BRICK.get());
//        stairBuilder(STBlocks.GRAY_BRICKS.getBlock("gray_brick_stairs").get(), Ingredient.of(STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get())); dont need these, blocksetgenerator automatically makes common recipes like these
//        slabBuilder(RecipeCategory.BUILDING_BLOCKS, STBlocks.GRAY_BRICKS.getBlock("gray_brick_slab").get(), Ingredient.of(STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get()));
//        wallBuilder(RecipeCategory.BUILDING_BLOCKS, STBlocks.GRAY_BRICKS.getBlock("gray_brick_wall").get(), Ingredient.of(STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get()));

        smeltingResultFromBase(exporter, STItems.GRAY_BRICK.get(), STItems.MARL_BALL.get());
        smeltingResultFromBase(exporter, STBlocks.MARLSTONE.getBlock("marlstone").get(), STBlocks.MARL.get());
        smeltingResultFromBase(exporter, STBlocks.ARKOSE.getBlock("smooth_arkose").get(), STBlocks.ARKOSE.getBlock("arkose").get());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, STItems.MARL_BALL.get(), 9)
                .requires(Items.CLAY_BALL, 8)
                .requires(Items.CALCITE)
                .unlockedBy(getHasName(Items.CLAY_BALL), has(Items.CLAY_BALL))
                .unlockedBy(getHasName(Items.CALCITE), has(Items.CALCITE))
                .save(exporter, "marl_from_calcite");

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, STBlocks.GABBRO.getBlock("gabbro").get(), 4)
                .pattern("#@")
                .pattern("@#")
                .define('#', Items.COBBLED_DEEPSLATE)
                .define('@', Items.QUARTZ)
                .unlockedBy(getHasName(Items.QUARTZ), has(Items.QUARTZ))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, STBlocks.DACITE.getBlock("dacite").get(), 2)
                .requires(Items.GRANITE)
                .requires(STTags.ItemTags.C_COBBLESTONES)
                .unlockedBy(getHasName(Items.GRANITE), has(Items.GRANITE))
                .unlockedBy("has_cobblestone", has(STTags.ItemTags.C_COBBLESTONES))
                .save(exporter);

        netheriteSmithing(exporter, STItems.WOLFRAM_CHESTPLATE.get(), RecipeCategory.COMBAT, Items.NETHERITE_CHESTPLATE);
        netheriteSmithing(exporter, STItems.WOLFRAM_LEGGINGS.get(), RecipeCategory.COMBAT, Items.NETHERITE_LEGGINGS);
        netheriteSmithing(exporter, STItems.WOLFRAM_HELMET.get(), RecipeCategory.COMBAT, Items.NETHERITE_HELMET);
        netheriteSmithing(exporter, STItems.WOLFRAM_BOOTS.get(), RecipeCategory.COMBAT, Items.NETHERITE_BOOTS);
        netheriteSmithing(exporter, STItems.WOLFRAM_SWORD.get(), RecipeCategory.COMBAT, Items.NETHERITE_SWORD);
        netheriteSmithing(exporter, STItems.WOLFRAM_AXE.get(), RecipeCategory.TOOLS, Items.NETHERITE_AXE);
        netheriteSmithing(exporter, STItems.WOLFRAM_PICKAXE.get(), RecipeCategory.TOOLS, Items.NETHERITE_PICKAXE);
        netheriteSmithing(exporter, STItems.WOLFRAM_HOE.get(), RecipeCategory.TOOLS, Items.NETHERITE_HOE);
        netheriteSmithing(exporter, STItems.WOLFRAM_SHOVEL.get(), RecipeCategory.TOOLS, Items.NETHERITE_SHOVEL);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(
                                STItems.WOLFRAM_PICKAXE.get(), STItems.WOLFRAM_SHOVEL.get(), STItems.WOLFRAM_AXE.get(), STItems.WOLFRAM_HOE.get(), STItems.WOLFRAM_SWORD.get(),
                                STItems.WOLFRAM_HELMET.get(), STItems.WOLFRAM_CHESTPLATE.get(), STItems.WOLFRAM_LEGGINGS.get(), STItems.WOLFRAM_BOOTS.get()), 
                        RecipeCategory.MISC, STItems.WOLFRAM_NUGGET.get(), 0.1F, 200)
                .unlockedBy("has_wolfram_pickaxe", has(STItems.WOLFRAM_PICKAXE.get()))
                .unlockedBy("has_wolfram_shovel", has(STItems.WOLFRAM_SHOVEL.get()))
                .unlockedBy("has_wolfram_axe", has(STItems.WOLFRAM_AXE.get()))
                .unlockedBy("has_wolfram_hoe", has(STItems.WOLFRAM_HOE.get()))
                .unlockedBy("has_wolfram_sword", has(STItems.WOLFRAM_SWORD.get()))
                .unlockedBy("has_wolfram_helmet", has(STItems.WOLFRAM_HELMET.get()))
                .unlockedBy("has_wolfram_chestplate", has(STItems.WOLFRAM_CHESTPLATE.get()))
                .unlockedBy("has_wolfram_leggings", has(STItems.WOLFRAM_LEGGINGS.get()))
                .unlockedBy("has_wolfram_boots", has(STItems.WOLFRAM_BOOTS.get()))
                .save(exporter, getSmeltingRecipeName(STItems.WOLFRAM_NUGGET.get()));

        String marlstone_brick_group = "marlstone_bricks";
        Block marlstone_base = STBlocks.MARLSTONE.getBlock("marlstone").get();
        Block marlstone_bricks = STBlocks.MARLSTONE.getBlock("marlstone_bricks").get();
        polishedBuilder(RecipeCategory.BUILDING_BLOCKS, marlstone_bricks, Ingredient.of(marlstone_base))
                .unlockedBy(getHasName(marlstone_base), has(marlstone_base))
                .group(marlstone_brick_group)
                .save(exporter);

        for (Map.Entry<DyeColor, BlockFamilyCreator> block : STBlocks.DYED_MARLSTONE.entrySet()) {
            DyeColor dye = block.getKey();
            BlockFamilyCreator fam = block.getValue();

            marlstoneDyed(exporter, fam.getBlock(dye.getName() + "_marlstone").get(), DyeItem.byColor(dye));

            Block base = fam.getBlock(dye.getName() + "_marlstone").get();
            Block polished = fam.getBlock(dye.getName() + "_marlstone_bricks").get();
            polishedBuilder(RecipeCategory.BUILDING_BLOCKS, polished, Ingredient.of(base))
                    .unlockedBy(getHasName(base), has(base))
                    .group(marlstone_brick_group)
                    .save(exporter);
        }

        for (Map.Entry<DyeColor, Supplier<Block>> block : STBlocks.GLAZED_MARLSTONE.entrySet()) {
            smeltingResultFromBase(exporter, block.getValue().get(), STBlocks.DYED_MARLSTONE.get(block.getKey()).getBlock(block.getKey().getName() + "_marlstone").get());
        }

//        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, STItems.BRONZE_INGOT.get(), 8)
//                .requires(Items.COPPER_INGOT, 8)
//                .requires(STItems.SUSPICIOUS_SCRAP.get())
//                .unlockedBy(getHasName(STItems.SUSPICIOUS_SCRAP.get()), has(STItems.SUSPICIOUS_SCRAP.get()))
//                .save(exporter);

        //================================================================================
        generateStonecutterRecipes(stonecutterRecipeTreeGenerator);
        stonecutterRecipeTreeGenerator.generateRecipes(exporter);
        generateBlockFamilyRecipes(exporter);
    }

    private void generateStonecutterRecipes(StonecutterRecipeTreeGenerator stonecutterRecipeTreeGenerator) {
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.GRAY_BRICKS, "gray_brick", STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get());

        stonecutterRecipeTreeGenerator.putShadowRecipe(Blocks.POLISHED_GRANITE, Blocks.GRANITE);
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.GRANITE_EXTENSION.getBlock("granite_pillar").get(), Blocks.POLISHED_GRANITE);
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_bricks").get(), Blocks.POLISHED_GRANITE);
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.GRANITE_EXTENSION, "polished_granite_brick", STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_bricks").get());

        stonecutterRecipeTreeGenerator.putShadowRecipe(Blocks.POLISHED_ANDESITE, Blocks.ANDESITE);
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.ANDESITE_EXTENSION.getBlock("andesite_pillar").get(), Blocks.POLISHED_ANDESITE);
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_bricks").get(), Blocks.POLISHED_ANDESITE);
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.ANDESITE_EXTENSION, "polished_andesite_brick", STBlocks.GRANITE_EXTENSION.getBlock("polished_andesite_bricks").get());

        stonecutterRecipeTreeGenerator.putShadowRecipe(Blocks.POLISHED_DIORITE, Blocks.DIORITE);
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.DIORITE_EXTENSION.getBlock("diorite_pillar").get(), Blocks.POLISHED_DIORITE);
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_bricks").get(), Blocks.POLISHED_DIORITE);
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.DIORITE_EXTENSION, "polished_diorite_brick", STBlocks.GRANITE_EXTENSION.getBlock("polished_diorite_bricks").get());

        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.DACITE, "dacite", STBlocks.DACITE.getBlock("dacite").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.DACITE.getBlock("polished_dacite").get(), STBlocks.DACITE.getBlock("dacite").get());
        ssStonecutting(stonecutterRecipeTreeGenerator, STBlocks.DACITE, "polished_dacite", STBlocks.DACITE.getBlock("polished_dacite").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.DACITE.getBlock("dacite_pillar").get(), STBlocks.DACITE.getBlock("polished_dacite").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.DACITE.getBlock("polished_dacite_bricks").get(), STBlocks.DACITE.getBlock("polished_dacite").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.DACITE, "polished_dacite_brick", STBlocks.DACITE.getBlock("polished_dacite_bricks").get());

        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.GABBRO, "gabbro", STBlocks.GABBRO.getBlock("gabbro").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.GABBRO.getBlock("polished_gabbro").get(), STBlocks.GABBRO.getBlock("gabbro").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.GABBRO, "polished_gabbro", STBlocks.GABBRO.getBlock("polished_gabbro").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.GABBRO.getBlock("gabbro_bricks").get(), STBlocks.GABBRO.getBlock("polished_gabbro").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.GABBRO.getBlock("chiseled_gabbro_bricks").get(), STBlocks.GABBRO.getBlock("gabbro_bricks").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.GABBRO, "gabbro_brick", STBlocks.GABBRO.getBlock("gabbro_bricks").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.GABBRO.getBlock("gabbro_tiles").get(), STBlocks.GABBRO.getBlock("gabbro_bricks").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.GABBRO, "gabbro_tile", STBlocks.GABBRO.getBlock("gabbro_tiles").get());

        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.SHALE, "shale", STBlocks.SHALE.getBlock("shale").get());
//        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.SHALE.getBlock("polished_shale").get(), STBlocks.SHALE.getBlock("shale").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.SHALE.getBlock("shale_bricks").get(), STBlocks.SHALE.getBlock("shale").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.SHALE, "shale_brick", STBlocks.SHALE.getBlock("shale_bricks").get());

        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.ARKOSE, "arkose", STBlocks.ARKOSE.getBlock("arkose").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.ARKOSE.getBlock("cut_arkose").get(), STBlocks.ARKOSE.getBlock("arkose").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.ARKOSE.getBlock("cut_arkose_slab").get(), STBlocks.ARKOSE.getBlock("cut_arkose").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.ARKOSE, "smooth_arkose", STBlocks.ARKOSE.getBlock("smooth_arkose").get());

        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.MARLSTONE, "marlstone", STBlocks.MARLSTONE.getBlock("marlstone").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.MARLSTONE.getBlock("marlstone_bricks").get(), STBlocks.MARLSTONE.getBlock("marlstone").get());
        sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.MARLSTONE, "marlstone_brick", STBlocks.MARLSTONE.getBlock("marlstone_bricks").get());
        for (DyeColor i : STRegistryHelp.VANILLA_DYES) {
            String color = i.getName() + "_";
            sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.DYED_MARLSTONE.get(i),  color + "marlstone", STBlocks.DYED_MARLSTONE.get(i).getBlock( color + "marlstone").get());
            stonecutterRecipeTreeGenerator.putRecipe(STBlocks.DYED_MARLSTONE.get(i).getBlock( color + "marlstone_bricks").get(), STBlocks.DYED_MARLSTONE.get(i).getBlock(color + "marlstone").get());
            sswStonecutting(stonecutterRecipeTreeGenerator, STBlocks.DYED_MARLSTONE.get(i),  color + "marlstone_brick", STBlocks.DYED_MARLSTONE.get(i).getBlock( color + "marlstone_bricks").get());
        }

        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.AMETHYST.getBlock("cut_amethyst").get(), Blocks.AMETHYST_BLOCK);
        ssStonecutting(stonecutterRecipeTreeGenerator, STBlocks.AMETHYST, "cut_amethyst", STBlocks.AMETHYST.getBlock("cut_amethyst").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.CITRINE.getBlock("cut_citrine").get(), STBlocks.CITRINE_BLOCK.get());
        ssStonecutting(stonecutterRecipeTreeGenerator, STBlocks.CITRINE, "cut_citrine", STBlocks.CITRINE.getBlock("cut_citrine").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.AMETRINE.getBlock("cut_ametrine").get(), STBlocks.AMETRINE_BLOCK.get());
        ssStonecutting(stonecutterRecipeTreeGenerator, STBlocks.AMETRINE, "cut_ametrine", STBlocks.AMETRINE.getBlock("cut_ametrine").get());

        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.CHISELED_AMETHYST.get(), STBlocks.AMETHYST.getBlock("cut_amethyst").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.CHISELED_CITRINE.get(), STBlocks.CITRINE.getBlock("cut_citrine").get());
        stonecutterRecipeTreeGenerator.putRecipe(STBlocks.CHISELED_AMETRINE.get(), STBlocks.AMETRINE.getBlock("cut_ametrine").get());
    }

    private void offerCrystalTorch(RecipeOutput exporter, Item torch, Item crystal) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, torch, 4)
                .pattern(" T ")
                .pattern("TCT")
                .pattern(" T ")
                .define('C', crystal)
                .define('T', Items.TORCH)
                .unlockedBy(getHasName(crystal), has(crystal))
                .unlockedBy(getHasName(Items.TORCH), has(Items.TORCH))
                .save(exporter);
    }


    private void ssStonecutting(StonecutterRecipeTreeGenerator stonecutterRecipeTreeGenerator, BlockFamilyCreator set, String name, Block base) {
        stonecutterRecipeTreeGenerator.putRecipe(set.getBlock(name + "_stairs").get(), base);
        stonecutterRecipeTreeGenerator.putRecipe(set.getBlock(name + "_slab").get(), base, 2);
    }

    private void sswStonecutting(StonecutterRecipeTreeGenerator stonecutterRecipeTreeGenerator, BlockFamilyCreator set, String name, Block base) {
        stonecutterRecipeTreeGenerator.putRecipe(set.getBlock(name + "_stairs").get(), base);
        stonecutterRecipeTreeGenerator.putRecipe(set.getBlock(name + "_slab").get(), base, 2);
        stonecutterRecipeTreeGenerator.putRecipe(set.getBlock(name + "_wall").get(), base);
    }

    private void marlstoneDyed(RecipeOutput recipeOutput, ItemLike marl, ItemLike dye) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, marl, 8)
                .define('#', STBlocks.MARLSTONE.getBlock("marlstone").get())
                .define('X', dye)
                .pattern("###")
                .pattern("#X#")
                .pattern("###")
                .group("colored_marlstone")
                .unlockedBy("has_marlstone", has(STBlocks.MARLSTONE.getBlock("marlstone").get()))
                .save(recipeOutput);
    }

    public static void offerFlowerCrownRecipe(RecipeOutput exporter, Item input, Item output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, output)
                .pattern("###")
                .pattern("# #")
                .define('#', input)
                .unlockedBy(getHasName(input), has(input))
                .save(exporter);
    }
}
