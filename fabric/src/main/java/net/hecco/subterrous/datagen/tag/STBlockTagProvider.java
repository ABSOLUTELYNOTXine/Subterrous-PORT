package net.hecco.subterrous.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.hecco.nexuslib.datagen.NLBlockTagProvider;
import net.hecco.nexuslib.lib.blockFamilyCreator.BlockFamilyCreator;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.CompatBlockFamilyCreator;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.BountifulFaresIntegration;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.integration.mods.DelicateDyesIntegration;
import net.hecco.subterrous.registry.integration.mods.FarmersDelightIntegration;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Comparator;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class STBlockTagProvider extends NLBlockTagProvider {
    public STBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(Subterrous.MOD_ID, output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        generateBlockFamilyBlockTags(false);

//        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
//                .add(STBlocks.ARCHIVY_STEM.get())
//                .add(STBlocks.ARCHIVY_CORDON.get())
//        ;
        getOrCreateTagBuilder(BlockTags.WOODEN_DOORS)
                .add(STBlocks.ROOTWOOD.getBlock("rootwood_door").get())
        ;
        getOrCreateTagBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
                .add(STBlocks.PINK_AZALEA_LILIES.get())
                .add(STBlocks.YELLOW_AZALEA_LILIES.get())
                .add(STBlocks.WHITE_AZALEA_LILIES.get())
        ;
        getOrCreateTagBuilder(BlockTags.REPLACEABLE)
                .add(STBlocks.OCHRE_LICHEN.get())
                .add(STBlocks.RUFOUS_LICHEN.get())
                .add(STBlocks.VERDANT_LICHEN.get())
                .add(STBlocks.BICE_LICHEN.get())
                .add(STBlocks.GLOW_ISIDIA.get())
                .add(STBlocks.OCHRE_ISIDIA.get())
                .add(STBlocks.RUFOUS_ISIDIA.get())
                .add(STBlocks.VERDANT_ISIDIA.get())
                .add(STBlocks.BICE_ISIDIA.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.REDSTONE_HEART_PULSE_CONDUCTIVE)
                .add(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())
                .add(STBlocks.REDSTONE_CRUST.get())
                .add(STBlocks.DEEPSLATE_REDSTONE_CRUST.get())
                .add(STBlocks.REDSTONE_BUDS.get())
                .add(STBlocks.REDSTONE_CLUSTER.get())
                .add(STBlocks.ERYTHMITE_EGGS.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.REDSTONE_CRYSTALS_REPLACEABLE)
                .addTag(BlockTags.REPLACEABLE)
                .add(STBlocks.REDSTONE_BUDS.get())
                .add(STBlocks.REDSTONE_CLUSTER.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.REDSTONE_CRUST)
                .add(STBlocks.REDSTONE_CRUST.get())
                .add(STBlocks.DEEPSLATE_REDSTONE_CRUST.get())
        ;

        getOrCreateTagBuilder(BlockTags.SAPLINGS)
                .add(STBlocks.YELLOW_AZALEA.get())
                .add(STBlocks.WHITE_AZALEA.get())
                .add(STBlocks.ROOTWOOD_ROOTLET.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.ERYTHMITES_BASK_ON)
                .addTag(STTags.BlockTags.REDSTONE_CRUST)
                .add(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())
                .add(STBlocks.REDSTONE_HEART.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.REDSTONE_VEGETATION_PLACEABLE_ON)
                .add(STBlocks.REDSTONE_CRUST.get())
                .add(STBlocks.DEEPSLATE_REDSTONE_CRUST.get())
                .add(Blocks.STONE)
                .add(Blocks.DEEPSLATE)
                .add(Blocks.TUFF)
                .add(Blocks.GRANITE)
                .add(Blocks.ANDESITE)
                .add(Blocks.DIORITE)
                .add(Blocks.REDSTONE_ORE)
                .add(Blocks.DEEPSLATE_REDSTONE_ORE)
        ;

        getOrCreateTagBuilder(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
                .add(Blocks.REDSTONE_WIRE)
        ;

        getOrCreateTagBuilder(STTags.BlockTags.NOTE_CHANNEL_CHANNEL_BLOCKS)
                .add(STBlocks.NOTE_CHANNEL.get())
//                .add(STBlocks.VIBRATO_NOTE_CHANNEL.get())
//                .add(STBlocks.PITCH_SHIFT_UP_NOTE_CHANNEL.get())
//                .add(STBlocks.PITCH_SHIFT_DOWN_NOTE_CHANNEL.get())
                ;

        getOrCreateTagBuilder(STTags.BlockTags.NOTE_CHANNEL_BLOCKS)
                .add(STBlocks.NOTE_CHANNEL_BASE.get())
                .addTag(STTags.BlockTags.NOTE_CHANNEL_CHANNEL_BLOCKS)
        ;

        getOrCreateTagBuilder(STTags.BlockTags.WOLFRAM_ORES)
                .add(STBlocks.WOLFRAM_ORE.get())
                .add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.WOLFRAM_BLOCKS)
                .add(STBlocks.WOLFRAM_BLOCK.get())
                .add(STBlocks.WOLFRAM_ROD.get())
                .add(STBlocks.REDSTONE_BORE.get())
        ;

        getOrCreateTagBuilder(BlockTags.BEACON_BASE_BLOCKS)
                .add(STBlocks.WOLFRAM_BLOCK.get())
        ;

        getOrCreateTagBuilder(BlockTags.BASE_STONE_OVERWORLD)
                .add(STBlocks.DACITE.getBlock("dacite").get())
                .add(STBlocks.GABBRO.getBlock("gabbro").get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.DEEPSLATE_GROWTH_REPLACEABLE)
                .add(Blocks.DEEPSLATE)
                .add(Blocks.TUFF)
                .add(STBlocks.ARKOSE.getBlock("arkose").get())
                .add(Blocks.DEEPSLATE_COAL_ORE)
                .add(Blocks.DEEPSLATE_COPPER_ORE)
                .add(Blocks.DEEPSLATE_REDSTONE_ORE)
                .add(Blocks.DEEPSLATE_DIAMOND_ORE)
                .add(Blocks.DEEPSLATE_GOLD_ORE)
                .add(Blocks.DEEPSLATE_EMERALD_ORE)
                .add(Blocks.DEEPSLATE_IRON_ORE)
                .add(Blocks.DEEPSLATE_LAPIS_ORE)
                .add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.STONE_GROWTH_REPLACEABLE)
                .addOptionalTag(TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("base_stone_overworld")))
                .add(Blocks.GRAVEL)
                .add(Blocks.COAL_ORE)
                .add(Blocks.COPPER_ORE)
                .add(Blocks.REDSTONE_ORE)
                .add(Blocks.DIAMOND_ORE)
                .add(Blocks.GOLD_ORE)
                .add(Blocks.EMERALD_ORE)
                .add(Blocks.IRON_ORE)
                .add(Blocks.LAPIS_ORE)
                .add(STBlocks.WOLFRAM_ORE.get())
        ;

        var invNodes = this.getOrCreateTagBuilder(STTags.BlockTags.INVENTORY_NODES);
        for(Supplier<Block> block : STBlocks.INVENTORY_NODES.values().stream().sorted(Comparator.comparing((a) -> a.get().getName().getString())).toList()) {
            invNodes.add(block.get());
        }

        var bulbs = this.getOrCreateTagBuilder(STTags.BlockTags.GLASS_BULBS);
        for(Supplier<Block> block : STBlocks.GLASS_BULBS.values().stream().sorted(Comparator.comparing((a) -> a.get().getName().getString())).toList()) {
            bulbs.add(block.get());
        }

        getOrCreateTagBuilder(STTags.BlockTags.INVENTORY_NODE_BLACKLIST)
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.CAVERNS_AND_CHASMS_MOD_ID, "storage_duct"))
                .addOptionalTag(TagKey.create(BuiltInRegistries.BLOCK.key(), ResourceLocation.fromNamespaceAndPath(STCompat.SUPPLEMENTARIES_MOD_ID, "presents")))
                .addOptionalTag(TagKey.create(BuiltInRegistries.BLOCK.key(), ResourceLocation.fromNamespaceAndPath(STCompat.SUPPLEMENTARIES_MOD_ID, "trapped_presents")))
        ;

        getOrCreateTagBuilder(STTags.BlockTags.QUARTZ_STONE_FORMING)
                .add(Blocks.QUARTZ_BLOCK)
                .add(Blocks.SMOOTH_QUARTZ)
                .add(Blocks.NETHER_QUARTZ_ORE)
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.BOUNTIFUL_FARES_MOD_ID, "feldspar_block"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.BOUNTIFUL_FARES_MOD_ID, "cut_feldspar_block"))
        ;

        getOrCreateTagBuilder(STTags.BlockTags.AZALEA_REPLACEABLE)
                .add(STBlocks.MOSS_SETAE.get())
                .add(STBlocks.TALL_MOSS_SETAE.get())
                .add(Blocks.AZALEA)
                .add(Blocks.AIR)
                .add(STBlocks.PINK_AZALEA_LILIES.get())
                .add(STBlocks.YELLOW_AZALEA_LILIES.get())
                .add(STBlocks.WHITE_AZALEA_LILIES.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.REDRIFT_PASSES_THROUGH)
                .add(Blocks.IRON_BARS)
                .forceAddTag(BlockTags.FENCES)
                .forceAddTag(BlockTags.FENCE_GATES)
                .add(Blocks.CHAIN)
                .add(Blocks.LIGHTNING_ROD)
                .add(STBlocks.WOLFRAM_ROD.get())
                .add(Blocks.COPPER_GRATE)
                .add(Blocks.EXPOSED_COPPER_GRATE)
                .add(Blocks.WEATHERED_COPPER_GRATE)
                .add(Blocks.OXIDIZED_COPPER_GRATE)
                .add(Blocks.WAXED_COPPER_GRATE)
                .add(Blocks.WAXED_EXPOSED_COPPER_GRATE)
                .add(Blocks.WAXED_WEATHERED_COPPER_GRATE)
                .add(Blocks.WAXED_OXIDIZED_COPPER_GRATE)
                .add(Blocks.POINTED_DRIPSTONE)
                .add(Blocks.BAMBOO)
                .add(Blocks.BIG_DRIPLEAF)
                .add(Blocks.SMALL_DRIPLEAF)
                .add(Blocks.SCAFFOLDING)
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.DUNGEONS_DELIGHT_MOD_ID, "stained_scrap_grate"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.DUNGEONS_DELIGHT_MOD_ID, "stained_scrap_chain"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.DUNGEONS_DELIGHT_MOD_ID, "stained_scrap_gate"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.DUNGEONS_DELIGHT_MOD_ID, "stained_scrap_bars"))
        ;

        getOrCreateTagBuilder(BlockTags.WALL_POST_OVERRIDE)
                .add(STBlocks.AMETHYST_TORCH.get())
                .add(STBlocks.CITRINE_TORCH.get())
                .add(STBlocks.QUARTZ_TORCH.get())
                .add(STBlocks.EMERALD_TORCH.get())
                .add(STBlocks.DIAMOND_TORCH.get())
                .add(STBlocks.LAPIS_TORCH.get())
                .add(STBlocks.REDSTONE_LANTERN.get())
                .add(CavernsAndChasmsIntegration.SPINEL_TORCH.get())
                .add(CavernsAndChasmsIntegration.ZIRCONIA_TORCH.get())
                .add(CavernsAndChasmsIntegration.TURQUOISE_TORCH.get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.GLIMMERING_ROSEBUD_GROWS_ON)
                .add(STBlocks.BUDDING_CITRINE.get())
                .add(STBlocks.BUDDING_AMETRINE.get())
        ;

        getOrCreateTagBuilder(BlockTags.LEAVES)
                .add(STBlocks.YELLOW_AZALEA_LEAVES.get())
                .add(STBlocks.WHITE_AZALEA_LEAVES.get())
        ;

        getOrCreateTagBuilder(BlockTags.FLOWERS)
                .add(STBlocks.YELLOW_AZALEA_LEAVES.get())
                .add(STBlocks.WHITE_AZALEA_LEAVES.get())
                .add(STBlocks.YELLOW_AZALEA.get())
                .add(STBlocks.WHITE_AZALEA.get())
                .add(STBlocks.PINK_AZALEA_LILIES.get())
                .add(STBlocks.YELLOW_AZALEA_LILIES.get())
                .add(STBlocks.WHITE_AZALEA_LILIES.get())
        ;


        for(Supplier<Block> block : STBlocks.PICKAXE_MINEABLE) {
            this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE).add(block.get());
        }

        for(Supplier<Block> block : STBlocks.AXE_MINEABLE) {
            this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE).add(block.get());
        }

        for(Supplier<Block> block : STBlocks.SHOVEL_MINEABLE) {
            this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_SHOVEL).add(block.get());
        }

        for(Supplier<Block> block : STBlocks.HOE_MINEABLE) {
            this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_HOE).add(block.get());
        }

        for(Supplier<Block> block : STBlocks.NEEDS_STONE_TOOL) {
            this.getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL).add(block.get());
        }

        for(Supplier<Block> block : STBlocks.NEEDS_IRON_TOOL) {
            this.getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL).add(block.get());
        }

        for(Supplier<Block> block : STBlocks.NEEDS_DIAMOND_TOOL) {
            this.getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL).add(block.get());
        }



        getOrCreateTagBuilder(STTags.BlockTags.C_CHEAP_GLASS_BLOCKS)
                .add(STBlocks.LUCENT_GLASS.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_GLASS_PANES)
                .add(STBlocks.LUCENT_GLASS_PANE.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_ORES_TUNGSTEN)
                .add(STBlocks.WOLFRAM_ORE.get())
                .add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_STONE_ORES)
                .add(STBlocks.WOLFRAM_ORE.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_DEEPSLATE_ORES)
                .add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_ORES)
                .addTag(STTags.BlockTags.C_ORES_TUNGSTEN)
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_BUDDING_BLOCKS)
                .add(STBlocks.BUDDING_CITRINE.get())
                .add(STBlocks.BUDDING_AMETRINE.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_BUDS)
                .add(STBlocks.SMALL_CITRINE_BUD.get())
                .add(STBlocks.MEDIUM_CITRINE_BUD.get())
                .add(STBlocks.LARGE_CITRINE_BUD.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_CLUSTERS)
                .add(STBlocks.CITRINE_CLUSTER.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_GRAVELS)
                .add(STBlocks.GRUS.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_STONES)
                .add(STBlocks.DACITE.getBlock("dacite").get())
                .add(STBlocks.SHALE.getBlock("shale").get())
                .add(STBlocks.GABBRO.getBlock("gabbro").get())
                .add(STBlocks.MARLSTONE.getBlock("marlstone").get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_TUNGSTEN_STORAGE_BLOCKS)
                .add(STBlocks.WOLFRAM_BLOCK.get())
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_STORAGE_BLOCKS)
                .addTag(STTags.BlockTags.C_TUNGSTEN_STORAGE_BLOCKS)
        ;
        getOrCreateTagBuilder(STTags.BlockTags.C_STRIPPED_LOGS)
                .add(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get())
                .add(STBlocks.VIRID.getBlock("stripped_virid_log").get())
        ;

        getOrCreateTagBuilder(STTags.BlockTags.C_STRIPPED_WOODS)
                .add(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get())
                .add(STBlocks.VIRID.getBlock("stripped_virid_wood").get())
        ;

        for (Map.Entry<DyeColor, BlockFamilyCreator> blockFamily : STBlocks.DYED_MARLSTONE.entrySet().stream().sorted(Comparator.comparing((a) -> a.getKey().getName())).toList()) {
            getOrCreateTagBuilder(STTags.BlockTags.C_STONES)
                    .add(blockFamily.getValue().getBlock(blockFamily.getKey().getName() + "_marlstone").get())
            ;
        }














        //COMPAT
        for(Supplier<Block> block : DelicateDyesIntegration.INVENTORY_NODES.values().stream().sorted(Comparator.comparing((a) -> a.get().getName().getString())).toList()) {
            this.getOrCreateTagBuilder(STTags.BlockTags.INVENTORY_NODES).addOptional(BuiltInRegistries.BLOCK.getKey(block.get()));
        }
        for(Supplier<Block> block : DelicateDyesIntegration.GLASS_BULBS.values().stream().sorted(Comparator.comparing((a) -> a.get().getName().getString())).toList()) {
            this.getOrCreateTagBuilder(STTags.BlockTags.GLASS_BULBS).addOptional(BuiltInRegistries.BLOCK.getKey(block.get()));
        }
        for (Map.Entry<String, CompatBlockFamilyCreator> blockFamily : DelicateDyesIntegration.MARLSTONES.entrySet().stream().sorted(Map.Entry.comparingByKey()).toList()) {
            getOrCreateTagBuilder(STTags.BlockTags.C_STONES)
                    .add(blockFamily.getValue().getBlock(blockFamily.getKey() + "_marlstone").get())
            ;
        }

        getOrCreateTagBuilder(STTags.BlockTags.FD_WOODEN_CABINETS)
                .add(FarmersDelightIntegration.ROOTWOOD_CABINET.get())
                .add(FarmersDelightIntegration.VIRID_CABINET.get())
        ;

        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(CavernsAndChasmsIntegration.WOLFRAM_BRICKS.get())
                .add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_STAIRS.get())
                .add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get())
                .add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_WALL.get())
                .add(CavernsAndChasmsIntegration.CHISELED_WOLFRAM_BRICKS.get())
                .add(CavernsAndChasmsIntegration.WOLFRAM_INGOT.get())
                .add(CavernsAndChasmsIntegration.GRAY_BRICK.get())
        ;
        this.getOrCreateTagBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(FarmersDelightIntegration.VIRID_CABINET.get())
                .add(FarmersDelightIntegration.ROOTWOOD_CABINET.get())
                .add(BountifulFaresIntegration.ROOTWOOD_PICKETS.get())
                .add(BountifulFaresIntegration.ROOTWOOD_TRELLIS.get())
                .add(BountifulFaresIntegration.VIRID_PICKETS.get())
                .add(BountifulFaresIntegration.VIRID_TRELLIS.get())
        ;

        this.getOrCreateTagBuilder(STTags.BlockTags.BF_PICKETS)
                .add(BountifulFaresIntegration.ROOTWOOD_PICKETS.get())
                .add(BountifulFaresIntegration.VIRID_PICKETS.get())
        ;


        this.getOrCreateTagBuilder(BlockTags.WALLS).add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_WALL.get());

        this.getOrCreateTagBuilder(BlockTags.STAIRS).add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_STAIRS.get());

        this.getOrCreateTagBuilder(BlockTags.SLABS).add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get());



//        this.getOrCreateTagBuilder(STTags.BlockTags.SABLE_WEIGHTLESS)
//                .add(STBlocks.ARCHIVY_TENDRIL.get())
//        ;
//
//        this.getOrCreateTagBuilder(STTags.BlockTags.SABLE_FRAGILE)
//                .add(STBlocks.ARCHIVY_TENDRIL.get())
//        ;

        this.getOrCreateTagBuilder(STTags.BlockTags.SABLE_BOUNCY)
                .add(STBlocks.SPARKGEL_BLOCK.get())
        ;

        this.getOrCreateTagBuilder(STTags.BlockTags.SABLE_NORMAL_SLABS)
                .add(STBlocks.DACITE.getBlock("dacite_slab").get())
                .add(STBlocks.SHALE.getBlock("shale_slab").get())
                .add(STBlocks.GABBRO.getBlock("gabbro_slab").get())
        ;

        this.getOrCreateTagBuilder(STTags.BlockTags.SABLE_SUPER_LIGHT)
                .addTag(STTags.BlockTags.GLASS_BULBS)
                .addTag(STTags.BlockTags.INVENTORY_NODES)
                .add(STBlocks.REDSTONE_LANTERN.get())
                .add(STBlocks.STOCHASTOR.get())
                .add(STBlocks.REDSTONE_NODE.get())
        ;

        this.getOrCreateTagBuilder(STTags.BlockTags.SABLE_QUARTER_VOLUME)
                .addTag(STTags.BlockTags.GLASS_BULBS)
                .addTag(STTags.BlockTags.INVENTORY_NODES)
                .add(STBlocks.REDSTONE_LANTERN.get())
        ;


    }
}
