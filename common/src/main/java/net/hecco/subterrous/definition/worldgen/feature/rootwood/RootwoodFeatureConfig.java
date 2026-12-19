package net.hecco.subterrous.definition.worldgen.feature.rootwood;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public class RootwoodFeatureConfig implements FeatureConfiguration {
    protected final int height;
    public static final Codec<RootwoodFeatureConfig> CODEC = RecordCodecBuilder.create((instance) ->
            instance.group(Codec.intRange(0, 16)
                            .fieldOf("height")
                    .forGetter((placer) -> placer.height))
                    .apply(instance, RootwoodFeatureConfig::new)

    );

    public RootwoodFeatureConfig(int height) {
        this.height = height;
    }
}
