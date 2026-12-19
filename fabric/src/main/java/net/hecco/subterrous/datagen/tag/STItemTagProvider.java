package net.hecco.subterrous.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.hecco.nexuslib.datagen.NLItemTagProvider;
import net.hecco.nexuslib.lib.blockFamilyCreator.BlockFamilyCreator;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.CompatBlockFamilyCreator;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.integration.mods.BountifulFaresIntegration;
import net.hecco.subterrous.registry.integration.mods.DelicateDyesIntegration;
import net.hecco.subterrous.registry.integration.mods.FarmersDelightIntegration;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class STItemTagProvider extends NLItemTagProvider {
    public STItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(Subterrous.MOD_ID, output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        generateBlockFamilyItemTags(false);

        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .add(STItems.BULWARK.get())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.HEAVY_SHIELD_ENCHANTABLE)
                .add(STItems.BULWARK.get())
        ;

        getOrCreateTagBuilder(ItemTags.STONE_CRAFTING_MATERIALS)
                .add(Blocks.STONE.asItem())
                .add(Blocks.DEEPSLATE.asItem())
                .add(Blocks.GRANITE.asItem())
                .add(Blocks.ANDESITE.asItem())
                .add(Blocks.DIORITE.asItem())
                .add(Blocks.TUFF.asItem())
                .add(STBlocks.DACITE.getBlock("dacite").get().asItem())
                .add(STBlocks.GABBRO.getBlock("gabbro").get().asItem())
        ;
        getOrCreateTagBuilder(ItemTags.STONE_TOOL_MATERIALS)
                .add(Blocks.STONE.asItem())
                .add(Blocks.DEEPSLATE.asItem())
                .add(Blocks.GRANITE.asItem())
                .add(Blocks.ANDESITE.asItem())
                .add(Blocks.DIORITE.asItem())
                .add(Blocks.TUFF.asItem())
                .add(STBlocks.DACITE.getBlock("dacite").get().asItem())
                .add(STBlocks.GABBRO.getBlock("gabbro").get().asItem())
        ;
//        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
//                .add(STBlocks.ARCHIVY_STEM.get().asItem())
//                .add(STBlocks.ARCHIVY_CORDON.get().asItem())
//        ;
        getOrCreateTagBuilder(ItemTags.WOODEN_DOORS)
                .add(STBlocks.ROOTWOOD.getBlock("rootwood_door").get().asItem())
        ;
        getOrCreateTagBuilder(ItemTags.FLOWERS)
                .add(STBlocks.PINK_AZALEA_LILIES.get().asItem())
                .add(STBlocks.YELLOW_AZALEA_LILIES.get().asItem())
                .add(STBlocks.WHITE_AZALEA_LILIES.get().asItem())
                .add(STBlocks.YELLOW_AZALEA_LEAVES.get().asItem())
                .add(STBlocks.WHITE_AZALEA_LEAVES.get().asItem())
                .add(STBlocks.YELLOW_AZALEA.get().asItem())
                .add(STBlocks.WHITE_AZALEA.get().asItem())
        ;

        getOrCreateTagBuilder(ItemTags.DYEABLE)
                .add(STItems.TRANSPONDER_COMPASS.get())
        ;

        getOrCreateTagBuilder(ItemTags.LEAVES)
                .add(STBlocks.YELLOW_AZALEA_LEAVES.get().asItem())
                .add(STBlocks.WHITE_AZALEA_LEAVES.get().asItem())
        ;

        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(STItems.WOLFRAM_HELMET.get().asItem())
                .add(STItems.WOLFRAM_CHESTPLATE.get().asItem())
                .add(STItems.WOLFRAM_LEGGINGS.get().asItem())
                .add(STItems.WOLFRAM_BOOTS.get().asItem())
        ;
        getOrCreateTagBuilder(ItemTags.ARROWS)
                .add(STItems.SPARKGEL_ARROW.get())
//                .add(STItems.WOLFRAM_BOLT.get())
        ;
        getOrCreateTagBuilder(ItemTags.SWORD_ENCHANTABLE)
                .add(STItems.WOLFRAM_SWORD.get())
        ;
        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(STItems.WOLFRAM_SWORD.get())
        ;
        getOrCreateTagBuilder(ItemTags.CLUSTER_MAX_HARVESTABLES)
                .add(STItems.WOLFRAM_PICKAXE.get())
        ;
        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(STItems.WOLFRAM_PICKAXE.get())
        ;
        getOrCreateTagBuilder(ItemTags.AXES)
                .add(STItems.WOLFRAM_AXE.get())
        ;
        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(STItems.WOLFRAM_SHOVEL.get())
        ;
        getOrCreateTagBuilder(ItemTags.HOES)
                .add(STItems.WOLFRAM_HOE.get())
        ;

        getOrCreateTagBuilder(ItemTags.COMPASSES)
                .add(STItems.TRANSPONDER_COMPASS.get())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.WOLFRAM_ARMOR)
                .add(STItems.WOLFRAM_HELMET.get())
                .add(STItems.WOLFRAM_CHESTPLATE.get())
                .add(STItems.WOLFRAM_LEGGINGS.get())
                .add(STItems.WOLFRAM_BOOTS.get())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.WOLFRAM_ITEMS)
                .add(STItems.WOLFRAM_SWORD.get())
                .add(STItems.WOLFRAM_PICKAXE.get())
                .add(STItems.WOLFRAM_AXE.get())
                .add(STItems.WOLFRAM_SHOVEL.get())
                .add(STItems.WOLFRAM_HOE.get())
                .addTag(STTags.ItemTags.WOLFRAM_ARMOR)
                .add(STItems.RAW_WOLFRAM.get())
                .add(STBlocks.RAW_WOLFRAM_BLOCK.get().asItem())
                .add(STItems.WOLFRAM_INGOT.get())
                .add(STItems.WOLFRAM_NUGGET.get())
                .add(STBlocks.WOLFRAM_BLOCK.get().asItem())
                .add(STItems.WOLFRAM_ROD.get())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.MIASMER_DISCS)
                .add(STItems.MUSIC_DISC_JELJAMSTRA.get())
                .add(STItems.MUSIC_DISC_CHALCOGEN.get())
                .add(STItems.MUSIC_DISC_KRYSTELLE.get())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.CLAY_BALLS)
                .add(STItems.MARL_BALL.get())
                .add(Items.CLAY_BALL)
        ;
        getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(STBlocks.VIRID.getBlock("virid_planks").get().asItem())
                .add(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get().asItem())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.ROOTWOOD_LOGS)
                .add(STBlocks.ROOTWOOD.getBlock("rootwood_log").get().asItem())
                .add(STBlocks.ROOTWOOD.getBlock("rootwood").get().asItem())
                .add(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get().asItem())
                .add(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get().asItem())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.VIRID_LOGS)
                .add(STBlocks.VIRID.getBlock("virid_log").get().asItem())
                .add(STBlocks.VIRID.getBlock("virid_wood").get().asItem())
                .add(STBlocks.VIRID.getBlock("stripped_virid_log").get().asItem())
                .add(STBlocks.VIRID.getBlock("stripped_virid_wood").get().asItem())
//                .add(STBlocks.ARCHIVY_STEM.get().asItem())
//                .add(STBlocks.ARCHIVY_CORDON.get().asItem())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.LARGE_AOE_CLOUD_IMMUNE)
                .add(STBlocks.MIASMER_HEAD.get().asItem())
        ;

        getOrCreateTagBuilder(ItemTags.ARMOR_ENCHANTABLE)
                .addTag(STTags.ItemTags.WOLFRAM_ARMOR)
        ;

        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(STItems.WOLFRAM_HELMET.get())
        ;

        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(STItems.WOLFRAM_CHESTPLATE.get())
        ;

        getOrCreateTagBuilder(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(STItems.WOLFRAM_LEGGINGS.get())
        ;

        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(STItems.WOLFRAM_BOOTS.get())
        ;

        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR)
                .add(STItems.WOLFRAM_HELMET.get())
        ;

        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR)
                .add(STItems.WOLFRAM_CHESTPLATE.get())
        ;

        getOrCreateTagBuilder(ItemTags.LEG_ARMOR)
                .add(STItems.WOLFRAM_LEGGINGS.get())
        ;

        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR)
                .add(STItems.WOLFRAM_BOOTS.get())
        ;

        getOrCreateTagBuilder(ItemTags.PIG_FOOD)
                .add(STItems.ROOT_FRUIT.get())
        ;
        getOrCreateTagBuilder(ItemTags.HORSE_FOOD)
                .add(STItems.ROOT_FRUIT.get())
                .add(STItems.GOLDEN_ROOT_FRUIT.get())
        ;

        getOrCreateTagBuilder(ItemTags.BOOKSHELF_BOOKS).addTag(STTags.ItemTags.LEDGERS);

        for (Supplier<Item> block : STItems.LEDGERS.values().stream().sorted(Comparator.comparing((a) -> a.get().getDescription().getString())).toList()) {
            this.getOrCreateTagBuilder(STTags.ItemTags.LEDGERS).add(block.get());
        }
        for (Supplier<Block> block : STBlocks.INVENTORY_NODES.values().stream().sorted(Comparator.comparing((a) -> a.get().getName().getString())).toList()) {
            this.getOrCreateTagBuilder(STTags.ItemTags.INVENTORY_NODES).add(block.get().asItem());
        }


        getOrCreateTagBuilder(STTags.ItemTags.C_CHEAP_GLASS_BLOCKS)
                .add(STBlocks.LUCENT_GLASS.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_GLASS_PANES)
                .add(STBlocks.LUCENT_GLASS_PANE.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_ORES_TUNGSTEN)
                .add(STBlocks.WOLFRAM_ORE.get().asItem())
                .add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_STONE_ORES)
                .add(STBlocks.WOLFRAM_ORE.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_DEEPSLATE_ORES)
                .add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_ORES)
                .addTag(STTags.ItemTags.C_ORES_TUNGSTEN)
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_BUDDING_BLOCKS)
                .add(STBlocks.BUDDING_CITRINE.get().asItem())
                .add(STBlocks.BUDDING_AMETRINE.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_BUDS)
                .add(STBlocks.SMALL_CITRINE_BUD.get().asItem())
                .add(STBlocks.MEDIUM_CITRINE_BUD.get().asItem())
                .add(STBlocks.LARGE_CITRINE_BUD.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_CLUSTERS)
                .add(STBlocks.CITRINE_CLUSTER.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_GRAVELS)
                .add(STBlocks.GRUS.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_STONES)
                .add(STBlocks.DACITE.getBlock("dacite").get().asItem())
                .add(STBlocks.SHALE.getBlock("shale").get().asItem())
                .add(STBlocks.GABBRO.getBlock("gabbro").get().asItem())
                .add(STBlocks.MARLSTONE.getBlock("marlstone").get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_TUNGSTEN_STORAGE_BLOCKS)
                .add(STBlocks.WOLFRAM_BLOCK.get().asItem())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_STORAGE_BLOCKS)
                .addTag(STTags.ItemTags.C_TUNGSTEN_STORAGE_BLOCKS)
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_STRIPPED_LOGS)
                .add(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get().asItem())
                .add(STBlocks.VIRID.getBlock("stripped_virid_log").get().asItem())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.C_STRIPPED_WOODS)
                .add(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get().asItem())
                .add(STBlocks.VIRID.getBlock("stripped_virid_wood").get().asItem())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.C_BRICKS)
                .add(STItems.GRAY_BRICK.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_VEGETABLES)
                .add(STItems.ROOT_FRUIT.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_GOLDEN_FOODS)
                .add(STItems.GOLDEN_ROOT_FRUIT.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_CITRINE)
                .add(STItems.CITRINE_SHARD.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_GEMS)
                .addTag(STTags.ItemTags.C_CITRINE)
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_TUNGSTEN_INGOTS)
                .add(STItems.WOLFRAM_INGOT.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_INGOTS)
                .addTag(STTags.ItemTags.C_TUNGSTEN_INGOTS)
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_TUNGSTEN_NUGGETS)
                .add(STItems.WOLFRAM_NUGGET.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_NUGGETS)
                .addTag(STTags.ItemTags.C_TUNGSTEN_NUGGETS)
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_BOTTLE_POTIONS)
                .add(STItems.BILLOWING_POTION.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_RAW_TUNGSTEN)
                .add(STItems.RAW_WOLFRAM.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_RAW_MATERIALS)
                .addTag(STTags.ItemTags.C_RAW_TUNGSTEN)
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_RODS)
                .add(STItems.WOLFRAM_ROD.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.C_MUSIC_DISCS)
                .add(STItems.MUSIC_DISC_JELJAMSTRA.get())
                .add(STItems.MUSIC_DISC_CHALCOGEN.get())
                .add(STItems.MUSIC_DISC_KRYSTELLE.get())
                .add(STItems.AMBIENCE_DISC_ENDLESS_CITRINE.get())
                .add(STItems.AMBIENCE_DISC_REDSUN.get())
                .add(STItems.AMBIENCE_DISC_SCARLET_ASPHYXIATION.get())
        ;

        for (Map.Entry<DyeColor, BlockFamilyCreator> blockFamily : STBlocks.DYED_MARLSTONE.entrySet().stream().sorted(Comparator.comparing((a) -> a.getKey().getName())).toList()) {
            getOrCreateTagBuilder(STTags.ItemTags.C_STONES)
                    .add(blockFamily.getValue().getBlock(blockFamily.getKey().getName() + "_marlstone").get().asItem())
            ;
        }


        //COMPAT

        getOrCreateTagBuilder(STTags.ItemTags.FD_KNIVES)
                .add(FarmersDelightIntegration.WOLFRAM_KNIFE.get())
        ;
        getOrCreateTagBuilder(STTags.ItemTags.FD_WOODEN_CABINETS)
                .add(FarmersDelightIntegration.ROOTWOOD_CABINET.get().asItem())
                .add(FarmersDelightIntegration.VIRID_CABINET.get().asItem())
        ;

        getOrCreateTagBuilder(STTags.ItemTags.BF_PICKETS)
                .add(BountifulFaresIntegration.ROOTWOOD_PICKETS.get().asItem())
                .add(BountifulFaresIntegration.VIRID_PICKETS.get().asItem())
        ;

        for (Map.Entry<String, CompatBlockFamilyCreator> blockFamily : DelicateDyesIntegration.MARLSTONES.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
            getOrCreateTagBuilder(STTags.ItemTags.C_STONES)
                    .add(blockFamily.getValue().getBlock(blockFamily.getKey() + "_marlstone").get().asItem())
            ;
        }
        for (Supplier<Item> item : DelicateDyesIntegration.LEDGERS.values().stream().sorted(Comparator.comparing((a) -> a.get().getDescription().getString())).toList()) {
            this.getOrCreateTagBuilder(STTags.ItemTags.LEDGERS).addOptional(BuiltInRegistries.ITEM.getKey(item.get()));
        }
        for (Supplier<Block> block : DelicateDyesIntegration.INVENTORY_NODES.values().stream().sorted(Comparator.comparing((a) -> a.get().getName().getString())).toList()) {
            this.getOrCreateTagBuilder(STTags.ItemTags.INVENTORY_NODES).addOptional(BuiltInRegistries.ITEM.getKey(block.get().asItem()));
        }
    }
}
