package net.hecco.subterrous.definition.worldgen.feature.rootwood;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public final class RootwoodFeatureConfig implements FeatureConfiguration {
    public static final Codec<RootwoodFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.intRange(8, 16)
                            .fieldOf("height")
                            .forGetter(config -> config.height)
            ).apply(instance, RootwoodFeatureConfig::new)
    );

    public final int height;

    public RootwoodFeatureConfig(int height) {
        this.height = height;
    }
}
