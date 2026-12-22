package net.hecco.subterrous.registry;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.config.STConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ModifiableBiomeInfo;

public record AddFeaturesByConfigBiomeModifier(
        HolderSet<Biome> biomes,
        String configValue,
        HolderSet<PlacedFeature> features,
        GenerationStep.Decoration step
) implements BiomeModifier {
    @Override
    public void modify(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD || !biomes.contains(biome) || !isEnabled()) {
            return;
        }

        features.forEach(feature -> builder.getGenerationSettings().addFeature(step, feature));
    }

    private boolean isEnabled() {
        return switch (configValue) {
            case "coloredLichensGenerate" -> STConfig.COLORED_LICHENS_GENERATE.get();
            case "confervaCanGenerate" -> STConfig.CONFERVA_CAN_GENERATE.get();
            case "overhauledLushCavesVegetation" -> STConfig.OVERHAULED_LUSH_CAVES_VEGETATION.get();
            case "azaleaLiliesCanGenerate" -> STConfig.AZALEA_LILIES_CAN_GENERATE.get();
            case "dripstoneCavesArkoseStrataCanGenerate" -> STConfig.ARKOSE_STRATA_CAN_GENERATE.get();
            case "citrineGeodesCanGenerate" -> STConfig.CITRINE_GEODES_CAN_GENERATE.get();
            case "ametrineGeodesCanGenerate" -> STConfig.AMETRINE_GEODES_CAN_GENERATE.get();
            case "glimmeringRosebudCanGenerate" -> STConfig.GLIMMERING_ROSEBUD_CAN_GENERATE.get();
            default -> false;
        };
    }

    @Override
    public Codec<? extends BiomeModifier> codec() {
        return STBiomeModifiers.ADD_FEATURES_BY_CONFIG.get();
    }
}
