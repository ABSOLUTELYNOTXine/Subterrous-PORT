package net.hecco.subterrous.definition.worldgen.feature.noise_based_selector;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.synth.PerlinNoise;

import java.util.List;
import java.util.stream.Stream;

public final class NoiseBasedFeatureConfig implements FeatureConfiguration {
    public static final Codec<NoiseBasedFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    NoiseSelection.CODEC.listOf()
                            .fieldOf("features")
                            .forGetter(config -> config.features),
                    Codec.DOUBLE.fieldOf("noise_factor")
                            .forGetter(config -> config.noiseFactor),
                    Codec.LONG.fieldOf("noise_seed")
                            .forGetter(config -> config.seed)
            ).apply(instance, NoiseBasedFeatureConfig::new)
    );

    public final List<NoiseSelection> features;
    public final double noiseFactor;
    public final long seed;
    public final PerlinNoise noise;

    public NoiseBasedFeatureConfig(List<NoiseSelection> features, double noiseFactor, long seed) {
        this.features = List.copyOf(features);
        this.noiseFactor = noiseFactor;
        this.seed = seed;
        this.noise = PerlinNoise.create(
                new WorldgenRandom(new LegacyRandomSource(seed)),
                0,
                1.0D
        );
    }

    public Stream<ConfiguredFeature<?, ?>> getFeatures() {
        return features.stream().flatMap(selection -> selection.feature.value().getFeatures());
    }

    public record NoiseSelection(double min, double max, Holder<PlacedFeature> feature) {
        public static final Codec<NoiseSelection> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        Codec.DOUBLE.fieldOf("min").forGetter(NoiseSelection::min),
                        Codec.DOUBLE.fieldOf("max").forGetter(NoiseSelection::max),
                        PlacedFeature.CODEC.fieldOf("feature").forGetter(NoiseSelection::feature)
                ).apply(instance, NoiseSelection::new)
        );

        public boolean contains(double value) {
            return value >= min && value < max;
        }
    }
}
