package net.hecco.subterrous.definition.worldgen.feature.noise_based_selector;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.ArrayList;
import java.util.List;

public final class NoiseBasedSelectorFeature extends Feature<NoiseBasedFeatureConfig> {
    public NoiseBasedSelectorFeature(Codec<NoiseBasedFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoiseBasedFeatureConfig> context) {
        NoiseBasedFeatureConfig config = context.config();
        RandomSource random = context.random();
        WorldGenLevel level = context.level();
        ChunkGenerator generator = context.chunkGenerator();
        BlockPos origin = context.origin();

        double noise = config.noise.getValue(
                (double) origin.getX() / config.noiseFactor,
                (double) origin.getZ() / config.noiseFactor,
                (double) origin.getZ() / config.noiseFactor
        );

        List<PlacedFeature> matchingFeatures = new ArrayList<>();
        for (NoiseBasedFeatureConfig.NoiseSelection selection : config.features) {
            if (selection.contains(noise)) {
                matchingFeatures.add(selection.feature().value());
            }
        }

        if (matchingFeatures.isEmpty()) {
            return false;
        }

        return matchingFeatures.get(random.nextInt(matchingFeatures.size()))
                .place(level, generator, random, origin);
    }
}
