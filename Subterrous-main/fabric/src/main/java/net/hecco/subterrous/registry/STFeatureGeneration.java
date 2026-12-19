package net.hecco.subterrous.registry;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBiomes;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;

public class STFeatureGeneration {
    public static void generate() {
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.REDSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.REDSTONE_CAVES_VEGETATION);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.REDSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.REDSTONE_CAVES_VEGETATION_CEILING);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.REDSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.REDSTONE_CRYSTAL);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.REDSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.REDSTONE_CRYSTAL_CEILING);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.REDSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.SMALL_REDSTONE_CRYSTALS);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.REDSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.SMALL_REDSTONE_CRYSTALS_CEILING);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.LAKES,
                STGenerationRegistries.PlacedFeatures.LAKE_ROOTWOOD_LOWER);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.LAKES,
                STGenerationRegistries.PlacedFeatures.LAKE_ROOTWOOD_UPPER);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.LAKES,
                STGenerationRegistries.PlacedFeatures.LAKE_ROOTWOOD_LOWER_EXPOSED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.LAKES,
                STGenerationRegistries.PlacedFeatures.LAKE_ROOTWOOD_UPPER_EXPOSED);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_THICKET_DIRT);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.VEGETAL_DECORATION,
                STGenerationRegistries.PlacedFeatures.THICKET_ROOTWOOD);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.VEGETAL_DECORATION,
                STGenerationRegistries.PlacedFeatures.THICKET_UPSIDE_DOWN_ROOTWOOD);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.VEGETAL_DECORATION,
                STGenerationRegistries.PlacedFeatures.ROOTWOOD_THICKET_HUGE_MUSHROOMS);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.PATCH_HANGING_ROOTS);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.PATCH_BROWN_MUSHROOM_ROOTWOOD);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(STBiomes.ROOTWOOD_THICKET), GenerationStep.Decoration.UNDERGROUND_DECORATION,
                STGenerationRegistries.PlacedFeatures.PATCH_RED_MUSHROOM_ROOTWOOD);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DRIPSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_SHALE);
        if (Services.CONFIG.getBoolConfigValue("dripstoneCavesArkoseStrataCanGenerate")) {
            BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.DRIPSTONE_CAVES), GenerationStep.Decoration.UNDERGROUND_ORES,
                    STGenerationRegistries.PlacedFeatures.ORE_ARKOSE_STRATA);
        }

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_DACITE);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_GABBRO);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.STONY_SHORE), GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                STGenerationRegistries.PlacedFeatures.SHORE_SHALE);
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.STONY_PEAKS), GenerationStep.Decoration.LOCAL_MODIFICATIONS,
                STGenerationRegistries.PlacedFeatures.PEAKS_MARLSTONE);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD).and(BiomeSelectors.excludeByKey(Biomes.DEEP_DARK, STBiomes.REDSTONE_CAVES)),
                GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.UPSIDE_DOWN_ROOTWOOD);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD).and(BiomeSelectors.excludeByKey(Biomes.DEEP_DARK, STBiomes.REDSTONE_CAVES)),
                GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.ROOTWOOD);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD).and(BiomeSelectors.excludeByKey(Biomes.DEEP_DARK, STBiomes.REDSTONE_CAVES)),
                GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.GLOW_LICHEN_GROWTH);
        if (Services.CONFIG.getBoolConfigValue("coloredLichensGenerate")) {
            BiomeModifications.addFeature((ctx) -> ctx.getBiome().getBaseTemperature() >= 1.5, GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.OCHRE_LICHEN_GROWTH);
            BiomeModifications.addFeature((ctx) -> ctx.getBiome().getBaseTemperature() >= 0.85 && ctx.getBiome().getBaseTemperature() < 1.5, GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.RUFOUS_LICHEN_GROWTH);
            BiomeModifications.addFeature((ctx) -> ctx.getBiome().getBaseTemperature() >= 0.4 && ctx.getBiome().getBaseTemperature() < 0.85, GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.VERDANT_LICHEN_GROWTH);
            BiomeModifications.addFeature((ctx) -> ctx.getBiome().getBaseTemperature() < 0.4, GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.BICE_LICHEN_GROWTH);
        }

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM_BURIED);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM_LARGE);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD), GenerationStep.Decoration.UNDERGROUND_ORES,
                STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM_MEDIUM);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.DISK_MARL);

        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN),
                GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.DISK_OCEAN_MARL);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES),
                GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_MARL);

        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES),
                GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_GREEN_MARLSTONE);

        if (Services.CONFIG.getBoolConfigValue("glimmeringRosebudCanGenerate")) {
            BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.GLIMMERING_ROSEBUD);
        }

        if (Services.CONFIG.getBoolConfigValue("confervaCanGenerate")) {
            BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.PATCH_CONFERVA);
        }

        if (Services.CONFIG.getBoolConfigValue("overhauledLushCavesVegetation")) {
            BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.AZALEAS);
        }
        if (Services.CONFIG.getBoolConfigValue("azaleaLiliesCanGenerate")) {
            BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.LUSH_CAVES),
                    GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.AZALEA_LILIES);
        }

        if (Services.CONFIG.getBoolConfigValue("citrineGeodesCanGenerate")) {
            BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.UNDERGROUND_STRUCTURES, STGenerationRegistries.PlacedFeatures.CITRINE_GEODE);
        }
        if (Services.CONFIG.getBoolConfigValue("ametrineGeodesCanGenerate")) {
            BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                    GenerationStep.Decoration.UNDERGROUND_STRUCTURES, STGenerationRegistries.PlacedFeatures.AMETRINE_GEODE);
        }
    }
}
