package net.hecco.subterrous.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.hecco.nexuslib.datagen.NLModelProvider;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.*;
import net.hecco.subterrous.definition.compat.util.CompatBlockFamilyCreator;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.integration.mods.DelicateDyesIntegration;
import net.hecco.subterrous.registry.integration.mods.FarmersDelightIntegration;
import net.hecco.subterrous.registry.integration.mods.NoMansLandIntegration;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.*;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.*;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.function.Supplier;

import static net.minecraft.data.models.BlockModelGenerators.createSimpleBlock;
import static net.minecraft.data.models.BlockModelGenerators.createTorchHorizontalDispatch;

public class STModelProvider extends NLModelProvider {
    public STModelProvider(FabricDataOutput output) {
        super(Subterrous.MOD_ID, output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.skipAutoItemBlock(STBlocks.GLOW_ISIDIA.get());
        createDirectionalCrossBlock(generator, STBlocks.GLOW_ISIDIA.get(), BlockModelGenerators.TintState.NOT_TINTED);
        generator.skipAutoItemBlock(STBlocks.OCHRE_ISIDIA.get());
        generator.createMultiface(STBlocks.OCHRE_LICHEN.get());
        createDirectionalCrossBlock(generator, STBlocks.OCHRE_ISIDIA.get(), BlockModelGenerators.TintState.NOT_TINTED);
        generator.skipAutoItemBlock(STBlocks.RUFOUS_ISIDIA.get());
        generator.createMultiface(STBlocks.RUFOUS_LICHEN.get());
        createDirectionalCrossBlock(generator, STBlocks.RUFOUS_ISIDIA.get(), BlockModelGenerators.TintState.NOT_TINTED);
        generator.skipAutoItemBlock(STBlocks.VERDANT_ISIDIA.get());
        generator.createMultiface(STBlocks.VERDANT_LICHEN.get());
        createDirectionalCrossBlock(generator, STBlocks.VERDANT_ISIDIA.get(), BlockModelGenerators.TintState.NOT_TINTED);
        generator.skipAutoItemBlock(STBlocks.BICE_ISIDIA.get());
        generator.createMultiface(STBlocks.BICE_LICHEN.get());
        createDirectionalCrossBlock(generator, STBlocks.BICE_ISIDIA.get(), BlockModelGenerators.TintState.NOT_TINTED);

        generator.createAzalea(STBlocks.YELLOW_AZALEA.get());
        generator.createAzalea(STBlocks.WHITE_AZALEA.get());
        generator.createPottedAzalea(STBlocks.POTTED_YELLOW_AZALEA.get());
        generator.createPottedAzalea(STBlocks.POTTED_WHITE_AZALEA.get());
        generator.createTrivialCube(STBlocks.YELLOW_AZALEA_LEAVES.get());
        generator.createTrivialCube(STBlocks.WHITE_AZALEA_LEAVES.get());

        generator.createCrossBlockWithDefaultItem(STBlocks.MOSS_SETAE.get(), BlockModelGenerators.TintState.NOT_TINTED);

        generator.createTrivialCube(STBlocks.CHISELED_AMETHYST.get());
        generator.createTrivialCube(STBlocks.CHISELED_CITRINE.get());
        generator.createTrivialCube(STBlocks.CHISELED_AMETRINE.get());
        generator.createTrivialCube(STBlocks.CITRINE_BLOCK.get());
        generator.createTrivialCube(STBlocks.BUDDING_CITRINE.get());
        generator.createAmethystCluster(STBlocks.SMALL_CITRINE_BUD.get());
        generator.createAmethystCluster(STBlocks.MEDIUM_CITRINE_BUD.get());
        generator.createAmethystCluster(STBlocks.LARGE_CITRINE_BUD.get());
        generator.createAmethystCluster(STBlocks.CITRINE_CLUSTER.get());

        generator.createTrivialCube(STBlocks.AMETRINE_BLOCK.get());
        generator.createTrivialCube(STBlocks.BUDDING_AMETRINE.get());

        generator.createRotatedPillarWithHorizontalVariant(STBlocks.ANDESITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);
        generator.createRotatedPillarWithHorizontalVariant(STBlocks.DIORITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);
        generator.createRotatedPillarWithHorizontalVariant(STBlocks.GRANITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);
        generator.createRotatedPillarWithHorizontalVariant(STBlocks.DACITE_PILLAR.get(), TexturedModel.COLUMN_ALT, TexturedModel.COLUMN_HORIZONTAL_ALT);

        TextureMapping pottedRootwood = TextureMapping.plant(STBlocks.ROOTWOOD_ROOTLET.get());
        ResourceLocation pottedRootwoodRL = BlockModelGenerators.TintState.NOT_TINTED.getCrossPot().create(STBlocks.POTTED_ROOTWOOD_ROOTLET.get(), pottedRootwood, generator.modelOutput);
        generator.blockStateOutput.accept(createSimpleBlock(STBlocks.POTTED_ROOTWOOD_ROOTLET.get(), pottedRootwoodRL));

        createRedstoneBoreBlock(generator, STBlocks.REDSTONE_BORE.get());
        createNoteChannelBlock(generator, STBlocks.NOTE_CHANNEL.get(), "normal");
        // createNoteChannelBlock(generator, STBlocks.VIBRATO_NOTE_CHANNEL.get(), "vibrato");
        // createNoteChannelBlock(generator, STBlocks.PITCH_SHIFT_UP_NOTE_CHANNEL.get(), "pitch_shift_up");
        // createNoteChannelBlock(generator, STBlocks.PITCH_SHIFT_DOWN_NOTE_CHANNEL.get(), "pitch_shift_down");

        generator.createTrivialCube(STBlocks.MARL.get());
        generator.createTrivialCube(STBlocks.GRUS.get());

        generator.createTrivialCube(STBlocks.WOLFRAM_ORE.get());
        generator.createTrivialCube(STBlocks.DEEPSLATE_WOLFRAM_ORE.get());
        generator.createTrivialCube(STBlocks.RAW_WOLFRAM_BLOCK.get());
        generator.createTrivialCube(STBlocks.WOLFRAM_BLOCK.get());

        generator.createTrivialBlock(STBlocks.DNT.get(), TexturedModel.CUBE_TOP_BOTTOM);

        generator.createGlassBlocks(STBlocks.LUCENT_GLASS.get(), STBlocks.LUCENT_GLASS_PANE.get());

        this.sign(generator, STBlocks.VIRID.getBlock("virid_planks").get(), STBlocks.VIRID_SIGN.get(), STBlocks.VIRID_WALL_SIGN.get());
        this.sign(generator, STBlocks.ROOTWOOD.getBlock("rootwood_planks").get(), STBlocks.ROOTWOOD_SIGN.get(), STBlocks.ROOTWOOD_WALL_SIGN.get());
        generator.createHangingSign(STBlocks.VIRID.getBlock("stripped_virid_log").get(), STBlocks.VIRID_HANGING_SIGN.get(), STBlocks.VIRID_WALL_HANGING_SIGN.get());
        generator.createHangingSign(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get(), STBlocks.ROOTWOOD_HANGING_SIGN.get(), STBlocks.ROOTWOOD_WALL_HANGING_SIGN.get());

        registerGlassBulbModel(generator, STBlocks.GLASS_BULBS.get(null).get(), null);
        for (DyeColor color : DyeColor.values()) {
            registerGlassBulbModel(generator, STBlocks.GLASS_BULBS.get(color).get(), color.getName());
        }

        createCrystalTorch(generator, STBlocks.AMETHYST_TORCH.get(), STBlocks.AMETHYST_WALL_TORCH.get());
        createCrystalTorch(generator, STBlocks.CITRINE_TORCH.get(), STBlocks.CITRINE_WALL_TORCH.get());
        createCrystalTorch(generator, STBlocks.QUARTZ_TORCH.get(), STBlocks.QUARTZ_WALL_TORCH.get());
        createCrystalTorch(generator, STBlocks.EMERALD_TORCH.get(), STBlocks.EMERALD_WALL_TORCH.get());
        createCrystalTorch(generator, STBlocks.DIAMOND_TORCH.get(), STBlocks.DIAMOND_WALL_TORCH.get());
        createCrystalTorch(generator, STBlocks.LAPIS_TORCH.get(), STBlocks.LAPIS_WALL_TORCH.get());

        createCrystalTorch(generator, CavernsAndChasmsIntegration.SPINEL_TORCH.get(), CavernsAndChasmsIntegration.SPINEL_WALL_TORCH.get());
        createCrystalTorch(generator, CavernsAndChasmsIntegration.ZIRCONIA_TORCH.get(), CavernsAndChasmsIntegration.ZIRCONIA_WALL_TORCH.get());
        createCrystalTorch(generator, CavernsAndChasmsIntegration.TURQUOISE_TORCH.get(), CavernsAndChasmsIntegration.TURQUOISE_WALL_TORCH.get());
        BlockModelGenerators.BlockFamilyProvider wolfram_bricks = generator.family(CavernsAndChasmsIntegration.WOLFRAM_BRICKS.get());
        wolfram_bricks.stairs(CavernsAndChasmsIntegration.WOLFRAM_BRICK_STAIRS.get());
        wolfram_bricks.slab(CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get());
        wolfram_bricks.wall(CavernsAndChasmsIntegration.WOLFRAM_BRICK_WALL.get());
        generator.createTrivialCube(CavernsAndChasmsIntegration.CHISELED_WOLFRAM_BRICKS.get());
        generator.delegateItemModel(CavernsAndChasmsIntegration.CHISELED_WOLFRAM_BRICKS.get(), ResourceLocation.fromNamespaceAndPath(STCompat.CAVERNS_AND_CHASMS_MOD_ID, "block/chiseled_wolfram_bricks"));
        generator.delegateItemModel(CavernsAndChasmsIntegration.WOLFRAM_BRICKS.get(), ResourceLocation.fromNamespaceAndPath(STCompat.CAVERNS_AND_CHASMS_MOD_ID, "block/wolfram_bricks"));
        generator.delegateItemModel(NoMansLandIntegration.TRIMMED_ROOTWOOD_PLANKS.get(), ResourceLocation.fromNamespaceAndPath(STCompat.NO_MANS_LAND_MOD_ID, "block/trimmed_rootwood_planks"));
        generator.delegateItemModel(NoMansLandIntegration.TRIMMED_VIRID_PLANKS.get(), ResourceLocation.fromNamespaceAndPath(STCompat.NO_MANS_LAND_MOD_ID, "block/trimmed_virid_planks"));


        registerRedstoneLantern(generator);
        registerCalibratedHeart(generator);

//        createIllumycelimBlock(generator, STBlocks.ILLUMYCELIUM.get(), TexturedModel.createDefault((one) -> (new TextureMapping()).put(TextureSlot.SIDE, Subterrous.id("illumycelium_side").withPrefix("block/")).put(TextureSlot.TOP, Subterrous.id("illumycelium_top").withPrefix("block/")).put(TextureSlot.BOTTOM, ResourceLocation.withDefaultNamespace("stone").withPrefix("block/")), ModelTemplates.CUBE_BOTTOM_TOP).get(STBlocks.ILLUMYCELIUM.get()));
//        createIllumycelimBlock(generator, STBlocks.DEEPSLATE_ILLUMYCELIUM.get(), TexturedModel.createDefault((one) -> (new TextureMapping()).put(TextureSlot.SIDE, Subterrous.id("deepslate_illumycelium_side").withPrefix("block/")).put(TextureSlot.TOP, Subterrous.id("illumycelium_top").withPrefix("block/")).put(TextureSlot.BOTTOM, ResourceLocation.withDefaultNamespace("deepslate_top").withPrefix("block/")), ModelTemplates.CUBE_BOTTOM_TOP).get(STBlocks.DEEPSLATE_ILLUMYCELIUM.get()));


        generator.createTrivialBlock(STBlocks.ARKOSE.getBlock("arkose").get(), TextureMapping.cubeBottomTopWithWall(STBlocks.ARKOSE.getBlock("arkose").get()), ModelTemplates.CUBE_BOTTOM_TOP);
        stairs(generator, STBlocks.ARKOSE.getBlock("arkose_stairs").get(), TextureMapping.cubeBottomTopWithWall(STBlocks.ARKOSE.getBlock("arkose").get()));
        slab(generator, STBlocks.ARKOSE.getBlock("arkose_slab").get(), TextureMapping.cubeBottomTopWithWall(STBlocks.ARKOSE.getBlock("arkose").get()));
        wall(generator, STBlocks.ARKOSE.getBlock("arkose_wall").get(), TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("arkose").get()));

        generator.createTrivialBlock(STBlocks.ARKOSE.getBlock("cut_arkose").get(), TextureMapping.cubeBottomTopWithWall(STBlocks.ARKOSE.getBlock("arkose").get()).put(TextureSlot.SIDE, TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("cut_arkose").get())).put(TextureSlot.TOP, TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("cut_arkose").get()).withSuffix("_top")).put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("cut_arkose").get()).withSuffix("_top")), ModelTemplates.CUBE_BOTTOM_TOP);
        slab(generator, STBlocks.ARKOSE.getBlock("cut_arkose_slab").get(), TextureMapping.cubeBottomTopWithWall(STBlocks.ARKOSE.getBlock("arkose").get()).put(TextureSlot.SIDE, TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("cut_arkose").get())).put(TextureSlot.TOP, TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("cut_arkose").get()).withSuffix("_top")).put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("cut_arkose").get()).withSuffix("_top")));
        generator.createTrivialBlock(STBlocks.ARKOSE.getBlock("smooth_arkose").get(), TextureMapping.cube(TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("arkose").get(), "_top")), ModelTemplates.CUBE_ALL);
        stairs(generator, STBlocks.ARKOSE.getBlock("smooth_arkose_stairs").get(), TextureMapping.cube(TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("arkose").get(), "_top")));
        slab(generator, STBlocks.ARKOSE.getBlock("smooth_arkose_slab").get(), TextureMapping.cube(TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("arkose").get(), "_top")));
        wall(generator, STBlocks.ARKOSE.getBlock("smooth_arkose_wall").get(), TextureMapping.getBlockTexture(STBlocks.ARKOSE.getBlock("arkose").get(), "_top"));

        createBlockWithVariants(generator, STBlocks.SHALE.getBlock("shale").get(), Subterrous.id("block/shale_1"), Subterrous.id("block/shale_2"), Subterrous.id("block/shale_3"));
        createStairsWithVariants(generator, STBlocks.SHALE.getBlock("shale_stairs").get(), Subterrous.id("block/shale_1"), Subterrous.id("block/shale_2"), Subterrous.id("block/shale_3"));
        createWallWithVariants(generator, STBlocks.SHALE.getBlock("shale_wall").get(), Subterrous.id("block/shale_1"), Subterrous.id("block/shale_2"), Subterrous.id("block/shale_3"));
        createSlabWithVariants(generator, STBlocks.SHALE.getBlock("shale_slab").get(), STBlocks.SHALE.getBlock("shale").get(), Subterrous.id("block/shale_1"), Subterrous.id("block/shale_2"), Subterrous.id("block/shale_3"));
        createBlockWithVariants(generator, STBlocks.SHALE.getBlock("shale_bricks").get(), Subterrous.id("block/shale_bricks_1"), Subterrous.id("block/shale_bricks_2"), Subterrous.id("block/shale_bricks_3"));
        createStairsWithVariants(generator, STBlocks.SHALE.getBlock("shale_brick_stairs").get(), Subterrous.id("block/shale_bricks_1"), Subterrous.id("block/shale_bricks_2"), Subterrous.id("block/shale_bricks_3"));
        createWallWithVariants(generator, STBlocks.SHALE.getBlock("shale_brick_wall").get(), Subterrous.id("block/shale_bricks_1"), Subterrous.id("block/shale_bricks_2"), Subterrous.id("block/shale_bricks_3"));
        createSlabWithVariants(generator, STBlocks.SHALE.getBlock("shale_brick_slab").get(), STBlocks.SHALE.getBlock("shale_bricks").get(), Subterrous.id("block/shale_bricks_1"), Subterrous.id("block/shale_bricks_2"), Subterrous.id("block/shale_bricks_3"));

        for (DyeColor color : DyeColor.values()) {
            generator.createColoredBlockWithStateRotations(TexturedModel.GLAZED_TERRACOTTA, STBlocks.GLAZED_MARLSTONE.get(color).get());
            createInventoryNode(generator, Subterrous.MOD_ID, color.getName(), STBlocks.INVENTORY_NODES.get(color).get());
        }

        generateBlockFamilyModels(generator, false);
        for (Map.Entry<String, CompatBlockFamilyCreator> compatBlockFamilyCreator : DelicateDyesIntegration.MARLSTONES.entrySet()) {
            generator.delegateItemModel(compatBlockFamilyCreator.getValue().getBlock(compatBlockFamilyCreator.getKey() + "_marlstone").get(), ResourceLocation.fromNamespaceAndPath(STCompat.DELICATE_DYES_MOD_ID, "block/" + compatBlockFamilyCreator.getKey() + "_marlstone"));
            generator.delegateItemModel(compatBlockFamilyCreator.getValue().getBlock(compatBlockFamilyCreator.getKey() + "_marlstone_bricks").get(), ResourceLocation.fromNamespaceAndPath(STCompat.DELICATE_DYES_MOD_ID, "block/" + compatBlockFamilyCreator.getKey() + "_marlstone_bricks"));
        }

        //COMPAT
        for (String color : DelicateDyesIntegration.DYES) {
            createInventoryNode(generator, STCompat.DELICATE_DYES_MOD_ID, color, DelicateDyesIntegration.INVENTORY_NODES.get(color).get());
        }

        for (String color : DelicateDyesIntegration.DYES) {
            registerGlassBulbModel(generator, DelicateDyesIntegration.GLASS_BULBS.get(color).get(), color);
        }

        nmlBookshelf(generator, NoMansLandIntegration.ROOTWOOD_BOOKSHELF.get(), STBlocks.ROOTWOOD.getBlock("rootwood_planks").get());
        nmlBookshelf(generator, NoMansLandIntegration.VIRID_BOOKSHELF.get(), STBlocks.VIRID.getBlock("virid_planks").get());
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(STItems.GRAY_BRICK.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.MARL_BALL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.PINK_AZALEA_CROWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.YELLOW_AZALEA_CROWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.WHITE_AZALEA_CROWN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.PINK_AZALEA_LILIES.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.YELLOW_AZALEA_LILIES.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.WHITE_AZALEA_LILIES.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.ROOT_FRUIT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.GOLDEN_ROOT_FRUIT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.ROOTWOOD_BOAT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.ROOTWOOD_CHEST_BOAT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.VIRID_BOAT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.VIRID_CHEST_BOAT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.RAW_WOLFRAM.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_INGOT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.WOLFRAM_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateArmorTrims(STItems.WOLFRAM_HELMET.get());
        generator.generateArmorTrims(STItems.WOLFRAM_CHESTPLATE.get());
        generator.generateArmorTrims(STItems.WOLFRAM_LEGGINGS.get());
        generator.generateArmorTrims(STItems.WOLFRAM_BOOTS.get());
        generator.generateFlatItem(STItems.WOLFRAM_ROD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.ANTENNA.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.SPARKGEL.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.DNT_MINECART.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.REDRIFT_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(STItems.SPLASH_REDRIFT_BOTTLE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STBlocks.REDSTONE_LANTERN.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.THROWING_PICK.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        generator.generateFlatItem(STItems.SPARKGEL_ARROW.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(STItems.WOLFRAM_BOLT.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STBlocks.REDSTONE_NODE.get().asItem(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.CITRINE_SHARD.get(), ModelTemplates.FLAT_ITEM);
        //generator.generateFlatItem(STItems.CITRINE_SPECTACLES.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(STItems.DEALMAKER.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(STItems.REDSTONE_SPECTACLES.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.MUSIC_DISC_JELJAMSTRA.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.MUSIC_DISC_CHALCOGEN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.MUSIC_DISC_KRYSTELLE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.AMBIENCE_DISC_ENDLESS_CITRINE.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.AMBIENCE_DISC_REDSUN.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STItems.AMBIENCE_DISC_SCARLET_ASPHYXIATION.get(), ModelTemplates.FLAT_ITEM);
        generator.generateFlatItem(STBlocks.STOCHASTOR.get().asItem(), ModelTemplates.FLAT_ITEM);
        for (Item item : STItems.LEDGERS.values().stream().map(Supplier::get).toList()) {
            generator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
            generator.generateFlatItem(item, "_powered", ModelTemplates.FLAT_ITEM);
        }
        generateTransponderCompassItem(generator, STItems.TRANSPONDER_COMPASS.get(), "");
        generateTransponderCompassItem(generator, STItems.TRANSPONDER_COMPASS.get(), "_trans");
        // vv Handles the off state for trans compass vv
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(STItems.TRANSPONDER_COMPASS.get(), "_trans_off"),
                TextureMapping.layered(TextureMapping.getItemTexture(STItems.TRANSPONDER_COMPASS.get(), "_trans_off"),
                        TextureMapping.getItemTexture(STItems.TRANSPONDER_COMPASS.get(), "_overlay")),
                generator.output
        );

        generator.generateFlatItem(STItems.ERYTHMITE_SPAWN_EGG.get(), new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(STItems.SPARKSLIME_SPAWN_EGG.get(), new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("minecraft", "item/template_spawn_egg")), Optional.empty()));
        generator.generateFlatItem(STItems.MIASMER_SPAWN_EGG.get(), new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("minecraft", "item/template_spawn_egg")), Optional.empty()));
//        generator.generateFlatItem(STItems.CITRINE_GOLEM_SPAWN_EGG.get(), new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath("minecraft", "item/template_spawn_egg")), Optional.empty()));

//        generator.generateFlatItem(STItems.SUSPICIOUS_SCRAP.get(), ModelTemplates.FLAT_ITEM);
//        generator.generateFlatItem(STItems.BRONZE_INGOT.get(), ModelTemplates.FLAT_ITEM);

        //COMPAT

        for (Item item : DelicateDyesIntegration.LEDGERS.values().stream().map(Supplier::get).toList()) {
            generator.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
            generator.generateFlatItem(item, "_powered", ModelTemplates.FLAT_ITEM);
        }

        generator.generateFlatItem(FarmersDelightIntegration.WOLFRAM_KNIFE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

    }

    private static void createDirectionalCrossBlock(BlockModelGenerators blockModelGenerators, Block crossBlock, BlockModelGenerators.TintState tintState) {
        ResourceLocation model = tintState.getCross().create(crossBlock, TextureMapping.cross(crossBlock), blockModelGenerators.modelOutput);
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(crossBlock)
                        .with(PropertyDispatch.property(BlockStateProperties.FACING)
                                .select(Direction.UP, Variant.variant()
                                        .with(VariantProperties.MODEL, model))
                                .select(Direction.DOWN, Variant.variant()
                                        .with(VariantProperties.MODEL, model)
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                                .select(Direction.NORTH, Variant.variant()
                                        .with(VariantProperties.MODEL, model)
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                                .select(Direction.EAST, Variant.variant()
                                        .with(VariantProperties.MODEL, model)
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(Direction.SOUTH, Variant.variant()
                                        .with(VariantProperties.MODEL, model)
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270))
                                .select(Direction.WEST, Variant.variant()
                                        .with(VariantProperties.MODEL, model)
                                        .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                        .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        )
        );
    }

    public void createBlockWithVariants(BlockModelGenerators blockStateModelGenerator, Block block, ResourceLocation... textures) {
        Variant[] variants = new Variant[textures.length];
        for (int i = 0; i < textures.length; i++) {
            TextureMapping mapping = TextureMapping.cube(textures[i]);
            String suffix = "_" + (i + 1);
            ResourceLocation model = ModelTemplates.CUBE_ALL.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);

            variants[i] = Variant.variant().with(VariantProperties.MODEL, model);

            if (i == 0) {
                blockStateModelGenerator.delegateItemModel(block, model);
            }
        }

        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block, variants));
    }

    public void createStairsWithVariants(BlockModelGenerators blockStateModelGenerator, Block block, ResourceLocation... textures) {
        List<JsonObject> variants = new ArrayList<>();
        for (int i = 0; i < textures.length; i++) {
            TextureMapping mapping = TextureMapping.cube(textures[i]);
            String suffix = "_" + (i + 1);

            ResourceLocation inner = ModelTemplates.STAIRS_INNER.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);
            ResourceLocation straight = ModelTemplates.STAIRS_STRAIGHT.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);
            ResourceLocation outer = ModelTemplates.STAIRS_OUTER.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);

            variants.add(BlockModelGenerators.createStairs(block, inner, straight, outer).get().getAsJsonObject().getAsJsonObject("variants"));

            if (i == 0) {
                blockStateModelGenerator.delegateItemModel(block, straight);
            }
        }

        combineBlockstateDefs(blockStateModelGenerator, block, variants);
    }

    public void createSlabWithVariants(BlockModelGenerators blockStateModelGenerator, Block block, Block fullBlock, ResourceLocation... textures) {
        List<JsonObject> variants = new ArrayList<>();
        for (int i = 0; i < textures.length; i++) {
            TextureMapping mapping = TextureMapping.cube(textures[i]);
            String suffix = "_" + (i + 1);

            ResourceLocation top = ModelTemplates.SLAB_TOP.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);
            ResourceLocation bottom = ModelTemplates.SLAB_BOTTOM.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);

            variants.add(BlockModelGenerators.createSlab(block, bottom, top, ModelLocationUtils.getModelLocation(fullBlock, suffix)).get().getAsJsonObject().getAsJsonObject("variants"));

            if (i == 0) {
                blockStateModelGenerator.delegateItemModel(block, bottom);
            }
        }

        combineBlockstateDefs(blockStateModelGenerator, block, variants);
    }

    private static void combineBlockstateDefs(BlockModelGenerators blockStateModelGenerator, Block block, List<JsonObject> variants) {
        JsonObject combinedVariants = new JsonObject();
        for (String key : variants.getFirst().keySet()) {
            JsonArray array = new JsonArray();
            for (JsonObject variant : variants) {
                array.add(variant.get(key));
            }
            combinedVariants.add(key, array);
        }
        JsonObject finalObject = new JsonObject();
        finalObject.add("variants", combinedVariants);
        blockStateModelGenerator.blockStateOutput.accept(new BlockStateGenerator() {
            @Override
            public @NotNull Block getBlock() {
                return block;
            }

            @Override
            public JsonElement get() {
                return finalObject;
            }
        });
    }


    public void createWallWithVariants(BlockModelGenerators blockStateModelGenerator, Block block, ResourceLocation... textures) {
        List<Variant> post = new ArrayList<>();
        List<ResourceLocation> low = new ArrayList<>();
        List<ResourceLocation> tall = new ArrayList<>();
        for (int i = 0; i < textures.length; i++) {
            TextureMapping mapping = TextureMapping.cube(textures[i]);
            String suffix = "_" + (i + 1);

            ResourceLocation postModel = ModelTemplates.WALL_POST.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);
            ResourceLocation lowModel = ModelTemplates.WALL_LOW_SIDE.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);
            ResourceLocation tallModel = ModelTemplates.WALL_TALL_SIDE.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);

            post.add(Variant.variant().with(VariantProperties.MODEL, postModel));
            low.add(lowModel);
            tall.add(tallModel);

            if (i == 0) {
                ResourceLocation inventory = ModelTemplates.WALL_INVENTORY.createWithSuffix(block, suffix, mapping, blockStateModelGenerator.modelOutput);
                blockStateModelGenerator.delegateItemModel(block, inventory);
            }
        }

        blockStateModelGenerator.blockStateOutput.accept(MultiPartGenerator.multiPart(block).with(Condition.condition().term(BlockStateProperties.UP, true), post)
                .with(Condition.condition().term(BlockStateProperties.NORTH_WALL, WallSide.LOW), low.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.EAST_WALL, WallSide.LOW), low.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.SOUTH_WALL, WallSide.LOW), low.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.WEST_WALL, WallSide.LOW), low.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.NORTH_WALL, WallSide.TALL), tall.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.EAST_WALL, WallSide.TALL), tall.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.SOUTH_WALL, WallSide.TALL), tall.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180).with(VariantProperties.UV_LOCK, true)).toList())
                .with(Condition.condition().term(BlockStateProperties.WEST_WALL, WallSide.TALL), tall.stream().map(l -> Variant.variant().with(VariantProperties.MODEL, l).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270).with(VariantProperties.UV_LOCK, true)).toList()));
    }

    private void createInventoryNode(BlockModelGenerators blockModelGenerators, String modId, String color, Block block) {
        ModelTemplate offModel = new ModelTemplate(
                Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_inventory_node").withPrefix("block/")),
                Optional.empty(), TextureSlot.TEXTURE
        );
        ModelTemplate onModel = new ModelTemplate(
                Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_inventory_node_on").withPrefix("block/")),
                Optional.empty(), TextureSlot.TEXTURE
        );
        ResourceLocation off = offModel.createWithSuffix(
                        block,
                        "",
                        new TextureMapping()
                                .put(TextureSlot.TEXTURE, ResourceLocation.fromNamespaceAndPath(modId, "block/" + color + "_inventory_node")),
                        blockModelGenerators.modelOutput);
        ResourceLocation on = onModel.createWithSuffix(
                        block,
                        "_on",
                        new TextureMapping()
                                .put(TextureSlot.TEXTURE, ResourceLocation.fromNamespaceAndPath(modId, "block/" + color + "_inventory_node")),
                        blockModelGenerators.modelOutput);


        ModelTemplate offLowerModel = new ModelTemplate(
                Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_inventory_node_lower").withPrefix("block/")),
                Optional.empty(), TextureSlot.TEXTURE
        );
        ModelTemplate onLowerModel = new ModelTemplate(
                Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_inventory_node_on_lower").withPrefix("block/")),
                Optional.empty(), TextureSlot.TEXTURE
        );
        ResourceLocation offLower = offLowerModel.createWithSuffix(
                block,
                "_lower",
                new TextureMapping()
                        .put(TextureSlot.TEXTURE, ResourceLocation.fromNamespaceAndPath(modId, "block/" + color + "_inventory_node")),
                blockModelGenerators.modelOutput);
        ResourceLocation onLower = onLowerModel.createWithSuffix(
                block,
                "_on_lower",
                new TextureMapping()
                        .put(TextureSlot.TEXTURE, ResourceLocation.fromNamespaceAndPath(modId, "block/" + color + "_inventory_node")),
                blockModelGenerators.modelOutput);



        blockModelGenerators.createSimpleFlatItemModel(block);
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator
                        .multiVariant(block)
                        .with(PropertyDispatch.properties(BlockStateProperties.POWERED, InventoryNodeBlock.LOWER)
                                .select(false, false, Variant.variant().with(VariantProperties.MODEL, off))
                                .select(true, false, Variant.variant().with(VariantProperties.MODEL, on))
                                .select(false, true, Variant.variant().with(VariantProperties.MODEL, offLower))
                                .select(true, true, Variant.variant().with(VariantProperties.MODEL, onLower))
                        )
                        .with(PropertyDispatch.properties(BlockStateProperties.ATTACH_FACE, BlockStateProperties.HORIZONTAL_FACING)
                                .select(AttachFace.CEILING, Direction.NORTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.CEILING, Direction.EAST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                                .select(AttachFace.CEILING, Direction.SOUTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.CEILING, Direction.WEST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.FLOOR, Direction.SOUTH, Variant.variant())
                                .select(AttachFace.FLOOR, Direction.WEST, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.FLOOR, Direction.NORTH, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.FLOOR, Direction.EAST, Variant.variant().with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                                .select(AttachFace.WALL, Direction.NORTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.WALL, Direction.EAST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                                .select(AttachFace.WALL, Direction.SOUTH, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                                .select(AttachFace.WALL, Direction.WEST, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R90).with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        )
        );
    }

    private static void createNoteChannelBlock(BlockModelGenerators blockModelGenerators, Block block, String name) {
        Map<String, ResourceLocation> models = new HashMap<>();
        models.put("note_channel_" + name + "_off", new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "note_channel_off").withPrefix("block/")), Optional.empty(), TextureSlot.TEXTURE).create(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_off"), TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_off")), blockModelGenerators.modelOutput));
        models.put("note_channel_" + name + "_end_off", new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "note_channel_end_off").withPrefix("block/")), Optional.empty(), TextureSlot.TEXTURE).create(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_end_off"), TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_end_off")), blockModelGenerators.modelOutput));
        for (int i = 0; i <= 7; i++) {
            models.put("note_channel_" + name + "_on_" + i, new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "note_channel_on").withPrefix("block/")), Optional.empty(), TextureSlot.TEXTURE).create(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_on_" + i), TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_on_" + i)), blockModelGenerators.modelOutput));
            models.put("note_channel_" + name + "_end_on_" + i, new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "note_channel_end_on").withPrefix("block/")), Optional.empty(), TextureSlot.TEXTURE).create(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_end_on_" + i), TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/note_channel_" + name + "_end_on_" + i)), blockModelGenerators.modelOutput));
        }
        String modelName = "note_channel_" + name;
        var dispatch = PropertyDispatch.properties(NoteChannelBlock.FACING, NoteChannelBlock.END, NoteChannelBlock.FRAME);
        for (Boolean end : List.of(false, true)) {
            String endString = end ? "_end" : "";
            for (int frame = 0; frame < 8; frame++) {
                String frameString = frame == 0 ? "_off" : "_on_" + frame;
                for (Direction direction : Direction.values()) {
                    dispatch.select(direction, end, frame,
                            Variant.variant()
                                    .with(VariantProperties.MODEL, models.get(modelName + endString + frameString))
                                    .with(VariantProperties.X_ROT, rotationX(direction))
                                    .with(VariantProperties.Y_ROT, rotationY(direction))
                    );
                }
            }
        }
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(block)
                        .with(dispatch));
        blockModelGenerators.skipAutoItemBlock(block);
    }

    private static void createRedstoneBoreBlock(BlockModelGenerators blockModelGenerators, Block block) {
        var dispatch = PropertyDispatch.properties(BlockStateProperties.FACING, BlockStateProperties.POWERED, RedstoneBoreBlock.CHARGES);
        for (int i = 0; i <= RedstoneBoreBlock.MAX_CHARGES; i++) {
            int charge = RedstoneBoreBlock.getSparkgelLevel(i);
            for (Boolean powered : List.of(false, true)) {
                ResourceLocation model = Subterrous.id("redstone_bore" + (charge == 0 ? "" : "_" + charge) + (powered ? "_powered" : "")).withPrefix("block/");
                for (Direction direction : Direction.values()) {
                    dispatch.select(direction, powered, i,
                            Variant.variant()
                                    .with(VariantProperties.MODEL, model)
                                    .with(VariantProperties.X_ROT, rotationXHorizontal(direction))
                                    .with(VariantProperties.Y_ROT, rotationY(direction))
                    );
                }
            }
        }
        blockModelGenerators.blockStateOutput.accept(
                MultiVariantGenerator.multiVariant(block)
                        .with(dispatch));
        blockModelGenerators.skipAutoItemBlock(block);
    }

    private static VariantProperties.Rotation rotationX(Direction direction) {
        return switch (direction) {
            case DOWN -> VariantProperties.Rotation.R180;
            case NORTH, SOUTH, EAST, WEST -> VariantProperties.Rotation.R90;
            case UP -> VariantProperties.Rotation.R0;
        };
    }
    private static VariantProperties.Rotation rotationXHorizontal(Direction direction) {
        return switch (direction) {
            case DOWN -> VariantProperties.Rotation.R90;
            case NORTH, SOUTH, EAST, WEST -> VariantProperties.Rotation.R0;
            case UP -> VariantProperties.Rotation.R270;
        };
    }

    private static VariantProperties.Rotation rotationY(Direction direction) {
        return switch (direction) {
            case SOUTH -> VariantProperties.Rotation.R180;
            case WEST -> VariantProperties.Rotation.R270;
            case EAST -> VariantProperties.Rotation.R90;
            default -> VariantProperties.Rotation.R0;
        };
    }

    public final void generateTransponderCompassItem(ItemModelGenerators generator, Item item, String suffix) {
        for(int i = 0; i < 32; ++i) {
            String addedsuffix = suffix + String.format(Locale.ROOT, "_%02d", i);
            ModelTemplates.TWO_LAYERED_ITEM.create(ModelLocationUtils.getModelLocation(item, addedsuffix), TextureMapping.layered(TextureMapping.getItemTexture(item, addedsuffix), TextureMapping.getItemTexture(item, "_overlay")), generator.output);
        }

    }

    public final void createCrystalTorch(BlockModelGenerators blockStateModelGenerator, Block torchBlock, Block wallTorchBlock) {
        TextureMapping textureMapping = TextureMapping.torch(torchBlock);
        ModelTemplate torch = new ModelTemplate(Optional.of(Subterrous.id("block/template_crystal_torch")), Optional.empty(), TextureSlot.TORCH);
        ModelTemplate wall_torch = new ModelTemplate(Optional.of(Subterrous.id("block/template_crystal_torch_wall")), Optional.empty(), TextureSlot.TORCH);
        blockStateModelGenerator.blockStateOutput.accept(createSimpleBlock(torchBlock, torch.create(torchBlock, textureMapping, blockStateModelGenerator.modelOutput)));
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(wallTorchBlock, Variant.variant().with(VariantProperties.MODEL, wall_torch.create(wallTorchBlock, textureMapping, blockStateModelGenerator.modelOutput))).with(createTorchHorizontalDispatch()));
        blockStateModelGenerator.createSimpleFlatItemModel(torchBlock);
        blockStateModelGenerator.skipAutoItemBlock(wallTorchBlock);
    }

    public void registerGlassBulbModel(BlockModelGenerators blockStateModelGenerator, Block block, String color) {
        String color_off = (color != null) ? ("block/glass_bulb/" + color + "_off") : "block/glass_bulb";
        String color_on = (color != null) ? ("block/glass_bulb/" + color + "_on") : "block/glass_bulb_on";
        String modId = BuiltInRegistries.BLOCK.getKey(block).getNamespace();

        ResourceLocation off = new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_glass_bulb_off").withPrefix("block/")), Optional.empty(), TextureSlot.TEXTURE).createWithSuffix(block, "_off", TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(modId, color_off)), blockStateModelGenerator.modelOutput);
        ResourceLocation on = new ModelTemplate(Optional.of(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_glass_bulb_on").withPrefix("block/")), Optional.empty(), TextureSlot.TEXTURE).createWithSuffix(block, "_on", TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(modId, color_on)), blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(block)
                .with(PropertyDispatch.properties(GlassBulbBlock.FACING, GlassBulbBlock.LIT)
                        .select(Direction.UP, false, Variant.variant().with(VariantProperties.MODEL, off))
                        .select(Direction.UP, true, Variant.variant().with(VariantProperties.MODEL, on))

                        .select(Direction.DOWN, false, Variant.variant().with(VariantProperties.MODEL, off)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.DOWN, true, Variant.variant().with(VariantProperties.MODEL, on)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))

                        .select(Direction.NORTH, false, Variant.variant().with(VariantProperties.MODEL, off)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.NORTH, true, Variant.variant().with(VariantProperties.MODEL, on)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))

                        .select(Direction.SOUTH, false, Variant.variant().with(VariantProperties.MODEL, off)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))
                        .select(Direction.SOUTH, true, Variant.variant().with(VariantProperties.MODEL, on)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R0))

                        .select(Direction.WEST, false, Variant.variant().with(VariantProperties.MODEL, off)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.WEST, true, Variant.variant().with(VariantProperties.MODEL, on)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))

                        .select(Direction.EAST, false, Variant.variant().with(VariantProperties.MODEL, off)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                        .select(Direction.EAST, true, Variant.variant().with(VariantProperties.MODEL, on)
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R270)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                )
        );
        blockStateModelGenerator.delegateItemModel(block, off);
    }

    public void registerCalibratedHeart(BlockModelGenerators blockModelGenerators) {
        TextureMapping i = (new TextureMapping())
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), ""))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_side"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_back"))
                ;
        TextureMapping j = (new TextureMapping())
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), ""))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_side"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_back_powered"))
                ;
        TextureMapping k = (new TextureMapping())
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_pulsing"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_side_pulsing"))
                .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_back_powered"))
                ;

        ResourceLocation off = ModelTemplates.CUBE_BOTTOM_TOP.create(STBlocks.CALIBRATED_REDSTONE_HEART.get(), i, blockModelGenerators.modelOutput);
        ResourceLocation on = ModelTemplates.CUBE_BOTTOM_TOP.createWithOverride(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_powered", j, blockModelGenerators.modelOutput);
        ResourceLocation pulse = ModelTemplates.CUBE_BOTTOM_TOP.createWithOverride(STBlocks.CALIBRATED_REDSTONE_HEART.get(), "_pulsing", k, blockModelGenerators.modelOutput);

        blockModelGenerators.blockStateOutput.accept(MultiVariantGenerator.multiVariant(STBlocks.CALIBRATED_REDSTONE_HEART.get())
                .with(PropertyDispatch.properties(CalibratedRedstoneHeartBlock.PULSING, CalibratedRedstoneHeartBlock.POWER)
                        .select(false, 0, Variant.variant().with(VariantProperties.MODEL, off))
                        .select(false, 1, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 2, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 3, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 4, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 5, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 6, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 7, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 8, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 9, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 10, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 11, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 12, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 13, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 14, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(false, 15, Variant.variant().with(VariantProperties.MODEL, on))
                        .select(true, 0, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 1, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 2, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 3, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 4, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 5, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 6, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 7, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 8, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 9, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 10, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 11, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 12, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 13, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 14, Variant.variant().with(VariantProperties.MODEL, pulse))
                        .select(true, 15, Variant.variant().with(VariantProperties.MODEL, pulse))
                )
                .with(PropertyDispatch.property(CalibratedRedstoneHeartBlock.FACING)
                        .select(Direction.UP, Variant.variant())
                        .select(Direction.DOWN, Variant.variant().with(VariantProperties.X_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.NORTH, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.EAST, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R90))
                        .select(Direction.SOUTH, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R180))
                        .select(Direction.WEST, Variant.variant()
                                .with(VariantProperties.X_ROT, VariantProperties.Rotation.R90)
                                .with(VariantProperties.Y_ROT, VariantProperties.Rotation.R270))
                )
        );
        blockModelGenerators.delegateItemModel(STBlocks.CALIBRATED_REDSTONE_HEART.get(), off);
    }

    public void registerRedstoneLantern(BlockModelGenerators blockStateModelGenerator) {
        Map<String, ResourceLocation> models = new HashMap<>();
        for (int i = 0; i <= 15; i++) {
            models.put("redstone_lantern_" + i, new ModelTemplate(Optional.of(
                    ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_redstone_lantern")
                            .withPrefix("block/")),
                    Optional.empty(),
                    TextureSlot.TEXTURE
                    )
                    .create(
                            ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "redstone_lantern_" + i).withPrefix("block/"),
                            TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "redstone_lantern_" + i).withPrefix("block/")),
                            blockStateModelGenerator.modelOutput
                    )
            );
            models.put("redstone_lantern_hanging_" + i, new ModelTemplate(Optional.of(
                    ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "template_redstone_lantern_hanging")
                            .withPrefix("block/")),
                    Optional.empty(),
                    TextureSlot.TEXTURE
                    )
                    .create(
                            ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "redstone_lantern_hanging_" + i).withPrefix("block/"),
                            TextureMapping.defaultTexture(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "redstone_lantern_" + i).withPrefix("block/")),
                            blockStateModelGenerator.modelOutput
                    )
            );
        }
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(STBlocks.REDSTONE_LANTERN.get())
                .with(PropertyDispatch.properties(RedstoneLanternBlock.HANGING, RedstoneLanternBlock.POWER)
                        .select(false, 0, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_0")))
                        .select(false, 1, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_1")))
                        .select(false, 2, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_2")))
                        .select(false, 3, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_3")))
                        .select(false, 4, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_4")))
                        .select(false, 5, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_5")))
                        .select(false, 6, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_6")))
                        .select(false, 7, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_7")))
                        .select(false, 8, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_8")))
                        .select(false, 9, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_9")))
                        .select(false, 10, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_10")))
                        .select(false, 11, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_11")))
                        .select(false, 12, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_12")))
                        .select(false, 13, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_13")))
                        .select(false, 14, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_14")))
                        .select(false, 15, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_15")))
                        .select(true, 0, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_0")))
                        .select(true, 1, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_1")))
                        .select(true, 2, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_2")))
                        .select(true, 3, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_3")))
                        .select(true, 4, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_4")))
                        .select(true, 5, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_5")))
                        .select(true, 6, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_6")))
                        .select(true, 7, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_7")))
                        .select(true, 8, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_8")))
                        .select(true, 9, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_9")))
                        .select(true, 10, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_10")))
                        .select(true, 11, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_11")))
                        .select(true, 12, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_12")))
                        .select(true, 13, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_13")))
                        .select(true, 14, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_14")))
                        .select(true, 15, Variant.variant().with(VariantProperties.MODEL, models.get("redstone_lantern_hanging_15")))
                )
        );
    }

    public void stairs(BlockModelGenerators blockStateModelGenerator, Block block, TextureMapping textureMapping) {
        ResourceLocation identifier = ModelTemplates.STAIRS_INNER.create(block, textureMapping, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier2 = ModelTemplates.STAIRS_STRAIGHT.create(block, textureMapping, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier3 = ModelTemplates.STAIRS_OUTER.create(block, textureMapping, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createStairs(block, identifier, identifier2, identifier3));
        blockStateModelGenerator.delegateItemModel(block, identifier2);
    }

    public void slab(BlockModelGenerators blockStateModelGenerator, Block block, TextureMapping textureMapping) {
        ResourceLocation identifier = ModelTemplates.SLAB_BOTTOM.create(block, textureMapping, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier2 = ModelTemplates.SLAB_TOP.create(block, textureMapping, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier3 = ModelTemplates.CUBE_BOTTOM_TOP.create(ResourceLocation.fromNamespaceAndPath(BuiltInRegistries.BLOCK.getKey(block).getNamespace(), "block/" + BuiltInRegistries.BLOCK.getKey(block).getPath() + "_double"), textureMapping, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createSlab(block, identifier, identifier2, identifier3));
        blockStateModelGenerator.delegateItemModel(block, identifier);
    }

    public void sign(BlockModelGenerators generator, Block particle, Block sign, Block wallsign) {
        TextureMapping map = TextureMapping.particle(particle);
        ResourceLocation resourceLocation = ModelTemplates.PARTICLE_ONLY.create(sign, map, generator.modelOutput);
        generator.blockStateOutput.accept(createSimpleBlock(sign, resourceLocation));
        generator.blockStateOutput.accept(createSimpleBlock(wallsign, resourceLocation));
        generator.createSimpleFlatItemModel(sign.asItem());
        generator.skipAutoItemBlock(wallsign);
    }

    public void wall(BlockModelGenerators blockStateModelGenerator, Block block, ResourceLocation textureName) {
        TextureMapping textures = TextureMapping.cube(textureName);
        ResourceLocation identifier = ModelTemplates.WALL_POST.create(block, textures, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier2 = ModelTemplates.WALL_LOW_SIDE.create(block, textures, blockStateModelGenerator.modelOutput);
        ResourceLocation identifier3 = ModelTemplates.WALL_TALL_SIDE.create(block, textures, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(BlockModelGenerators.createWall(block, identifier, identifier2, identifier3));
        ResourceLocation identifier4 = ModelTemplates.WALL_INVENTORY.create(block, textures, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.delegateItemModel(block, identifier4);
    }

    private void nmlBookshelf(BlockModelGenerators blockStateModelGenerator, Block bookshelf, Block planks) {
        TextureMapping textureMapping = TextureMapping.column(TextureMapping.getBlockTexture(bookshelf), TextureMapping.getBlockTexture(planks));
        TextureMapping textureMapping2 = TextureMapping.column(TextureMapping.getBlockTexture(bookshelf).withSuffix("_alt"), TextureMapping.getBlockTexture(planks));
        ResourceLocation resourceLocation = ModelTemplates.CUBE_COLUMN.create(bookshelf, textureMapping, blockStateModelGenerator.modelOutput);
        ResourceLocation resourceLocation2 = ModelTemplates.CUBE_COLUMN.createWithSuffix(bookshelf, "_alt", textureMapping2, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(MultiVariantGenerator.multiVariant(bookshelf, Variant.variant().with(VariantProperties.MODEL, resourceLocation), Variant.variant().with(VariantProperties.MODEL, resourceLocation2)));
        blockStateModelGenerator.delegateItemModel(bookshelf, resourceLocation);
    }
}
