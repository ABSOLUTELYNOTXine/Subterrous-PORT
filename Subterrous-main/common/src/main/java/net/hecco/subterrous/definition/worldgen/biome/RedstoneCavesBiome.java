package net.hecco.subterrous.definition.worldgen.biome;

import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STBiomeFeatures;
import net.hecco.subterrous.registry.misc.STEntityRegistries;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BiomeDefaultFeatures;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.sounds.Musics;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class RedstoneCavesBiome {
    public static Biome create(BootstrapContext<Biome> ctx) {
        MobSpawnSettings.Builder spawns = new MobSpawnSettings.Builder();
        HolderGetter<PlacedFeature> placedFeatures = ctx.lookup(Registries.PLACED_FEATURE);
        HolderGetter<ConfiguredWorldCarver<?>> worldCarvers = ctx.lookup(Registries.CONFIGURED_CARVER);

        //SPAWNS
        BiomeDefaultFeatures.caveSpawns(spawns);
        //BiomeDefaultFeatures.monsters(spawns, 95, 5, 100, false);
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SPIDER, 75, 4, 4));
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ZOMBIE, 70, 4, 4));
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ZOMBIE_VILLAGER, 5, 1, 1));
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.SKELETON, 75, 4, 4));
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(EntityType.ENDERMAN, 5, 1, 4));

        spawns.addSpawn(MobCategory.valueOf(STEntityRegistries.MobCategories.ERYTHMITE_ST), new MobSpawnSettings.SpawnerData(STEntities.ERYTHMITE.get(), 100, 4, 6));
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(STEntities.MIASMER.get(), 175, 1, 1));
        spawns.addSpawn(MobCategory.MONSTER, new MobSpawnSettings.SpawnerData(STEntities.SPARKSLIME.get(), 160, 1, 2));

        //GENERATION
        BiomeGenerationSettings.Builder generation = new BiomeGenerationSettings.Builder(placedFeatures, worldCarvers);

        STBiomeFeatures.globalOverworldGeneration(generation);
        BiomeDefaultFeatures.addPlainGrass(generation);
        BiomeDefaultFeatures.addDefaultOres(generation, true);
        BiomeDefaultFeatures.addDefaultSoftDisks(generation);
        BiomeDefaultFeatures.addPlainVegetation(generation);
        BiomeDefaultFeatures.addDefaultMushrooms(generation);
        BiomeDefaultFeatures.addDefaultExtraVegetation(generation);

        //EFFECTS
        BiomeSpecialEffects effects = new BiomeSpecialEffects.Builder()
                .fogColor(10823206)
                .grassColorOverride(0xb6c453)
                .foliageColorOverride(0xa2b328)
                .waterColor(4159204)
                .waterFogColor(329011)
                .skyColor(7907327)
                .ambientMoodSound(AmbientMoodSettings.LEGACY_CAVE_SETTINGS)
                .backgroundMusic(Musics.createGameMusic(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(STSounds.MUSIC_REDSTONE_CAVES.get())))
                .ambientParticle(new AmbientParticleSettings(STParticles.REDSTONE_AIR.get(), 0.004F))
                .build();

        return new Biome.BiomeBuilder()
                .hasPrecipitation(true)
                .temperature(0.7F)
                .downfall(0.4F)
                .specialEffects(effects)
                .mobSpawnSettings(spawns.build())
                .generationSettings(generation.build())
                .build();
    }
}
