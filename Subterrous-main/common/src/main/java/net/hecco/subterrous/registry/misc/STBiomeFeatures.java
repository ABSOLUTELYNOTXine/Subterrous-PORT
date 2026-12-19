package net.hecco.subterrous.registry.misc;

import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;

public class STBiomeFeatures {
    public static void monsters(MobSpawnSettings.Builder builder, int zombieWeight, int zombieVillagerWeight, int skeletonWeight, int spiderWeight, int creeperWeight, boolean isUnderwater) {
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SPIDER, spiderWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(isUnderwater ? EntityType.DROWNED : EntityType.ZOMBIE, zombieWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ZOMBIE_VILLAGER, zombieVillagerWeight, 1, 1));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SKELETON, skeletonWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.CREEPER, creeperWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SLIME, 100, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ENDERMAN, 10, 1, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.WITCH, 5, 1, 1));
    }

    public static void monstersIncreasedSpiders(MobSpawnSettings.Builder builder, int zombieWeight, int zombieVillagerWeight, int skeletonWeight, int spiderWeight, int creeperWeight, boolean isUnderwater) {
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SPIDER, spiderWeight, 4, 6));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(isUnderwater ? EntityType.DROWNED : EntityType.ZOMBIE, zombieWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ZOMBIE_VILLAGER, zombieVillagerWeight, 1, 1));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SKELETON, skeletonWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.CREEPER, creeperWeight, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SLIME, 100, 4, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ENDERMAN, 10, 1, 4));
        builder.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.WITCH, 5, 1, 1));
    }

    public static void caveSpawns(MobSpawnSettings.Builder builder, int batWeight, int glowSquidWeight) {
        builder.addSpawn(MobCategory.AMBIENT, new MobSpawnSettings.SpawnerData(EntityType.BAT, batWeight, 8, 8));
        builder.addSpawn(MobCategory.UNDERGROUND_WATER_CREATURE, new MobSpawnSettings.SpawnerData(EntityType.GLOW_SQUID, glowSquidWeight, 4, 6));
    }

    public static void globalOverworldGeneration(BiomeGenerationSettings.Builder generation) {
        BiomeDefaultFeatures.addDefaultCarversAndLakes(generation);
        BiomeDefaultFeatures.addDefaultCrystalFormations(generation);
        BiomeDefaultFeatures.addDefaultMonsterRoom(generation);
        BiomeDefaultFeatures.addDefaultUndergroundVariety(generation);
        BiomeDefaultFeatures.addDefaultSprings(generation);
        BiomeDefaultFeatures.addSurfaceFreezing(generation);
    }

    public static void subterrousUndergroundFeatures(BiomeGenerationSettings.Builder generation) {
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, STGenerationRegistries.PlacedFeatures.CITRINE_GEODE);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, STGenerationRegistries.PlacedFeatures.AMETRINE_GEODE);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_DACITE);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_GABBRO);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM_BURIED);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM_LARGE);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, STGenerationRegistries.PlacedFeatures.ORE_WOLFRAM_MEDIUM);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.DISK_MARL);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.ROOTWOOD);
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.UPSIDE_DOWN_ROOTWOOD);
    }

    public static void glowLichenGrowth(BiomeGenerationSettings.Builder generation) {
        generation.addFeature(GenerationStep.Decoration.VEGETAL_DECORATION, STGenerationRegistries.PlacedFeatures.GLOW_LICHEN_GROWTH);
    }

    public static void redstoneCavesPlacement(BiomeGenerationSettings.Builder generation) {
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.REDSTONE_CAVES_VEGETATION);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.REDSTONE_CAVES_VEGETATION_CEILING);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.REDSTONE_CRYSTAL);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.REDSTONE_CRYSTAL_CEILING);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.SMALL_REDSTONE_CRYSTALS);
        generation.addFeature(GenerationStep.Decoration.UNDERGROUND_DECORATION, STGenerationRegistries.PlacedFeatures.SMALL_REDSTONE_CRYSTALS_CEILING);
    }
}
