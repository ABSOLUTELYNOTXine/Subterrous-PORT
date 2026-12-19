package net.hecco.subterrous.registry;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.platform.Services;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;

import java.util.ArrayList;
import java.util.List;

public record AddFeaturesByConfigTemperatureBiomeModifier(HolderSet<Biome> biomes, String config, float minTemp, float maxTemp, HolderSet<PlacedFeature> features, GenerationStep.Decoration step) implements BiomeModifier {
    @Override
    public void modify(Holder<Biome> holder, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase == Phase.ADD && this.biomes.contains(holder)) {
            String[] andParts = config.split("&");
            List<String[]> parts = new ArrayList<>();
            for (String string : andParts) {
                parts.add(string.split("\\|"));
            }
            for (String[] orParts : parts) {
                boolean anyTrue = false;
                for (String or : orParts) {
                    if (Services.CONFIG.getBoolConfigValue(or)) {
                        anyTrue = true;
                        break;
                    }
                }
                if (!anyTrue) {
                    return;
                }
            }
            if (holder.value().getBaseTemperature() < minTemp || holder.value().getBaseTemperature() > maxTemp) {
                return;
            }
            this.features.forEach(i -> builder.getGenerationSettings().addFeature(this.step, i));
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return STBiomeModifiers.ADD_FEATURES_BY_TEMPERATURE_CONFIG.get();
    }
}
