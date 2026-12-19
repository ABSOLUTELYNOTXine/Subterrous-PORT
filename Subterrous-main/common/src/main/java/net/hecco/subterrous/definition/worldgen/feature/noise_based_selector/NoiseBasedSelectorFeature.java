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

public class NoiseBasedSelectorFeature extends Feature<NoiseBasedFeatureConfig> {

    public NoiseBasedSelectorFeature(Codec<NoiseBasedFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoiseBasedFeatureConfig> context) {
        NoiseBasedFeatureConfig config = context.config();
        RandomSource randomsource = context.random();
        WorldGenLevel worldgenlevel = context.level();
        ChunkGenerator chunkgenerator = context.chunkGenerator();
        BlockPos pos = context.origin();

        double noise = config.noise.getValue((double)pos.getX() / config.noiseFactor, (double)pos.getZ() / config.noiseFactor, (double)pos.getZ() / config.noiseFactor);

        List<PlacedFeature> band = new ArrayList<>();
        for (NoiseBasedFeatureConfig.NoiseSelection feature : config.features) {
            if (feature.contains(noise)) {
                band.add(feature.feature().value());
            }
        }
        if (!band.isEmpty()) {
            return band.get(randomsource.nextInt(0, band.size())).place(worldgenlevel, chunkgenerator, randomsource, pos);
        }

        return false;
    }
}
