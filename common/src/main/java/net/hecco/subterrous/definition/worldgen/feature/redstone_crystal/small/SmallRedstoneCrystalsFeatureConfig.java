package net.hecco.subterrous.definition.worldgen.feature.redstone_crystal.small;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class SmallRedstoneCrystalsFeatureConfig implements FeatureConfiguration {
    protected final int height;
    protected final int amount;
    protected final IntProvider placement_radius;
    public final CaveSurface surface;
    public static final Codec<SmallRedstoneCrystalsFeatureConfig> CODEC = RecordCodecBuilder.create((instance) ->
                    instance.group(
                            Codec.intRange(1, 10).fieldOf("height")
                                    .forGetter((placer) -> placer.height),
                            Codec.intRange(1, 10)
                                    .fieldOf("amount")
                                    .forGetter((placer) -> placer.amount),
                            IntProvider.CODEC
                                    .fieldOf("placement_radius")
                                    .forGetter((placer) -> placer.placement_radius),
                            CaveSurface.CODEC.fieldOf("surface")
                                    .forGetter((config) -> config.surface)
                            ).apply(instance, SmallRedstoneCrystalsFeatureConfig::new)

    );

    public SmallRedstoneCrystalsFeatureConfig(int height, int amount, IntProvider placement_radius, CaveSurface surface) {
        this.height = height;
        this.amount = amount;
        this.placement_radius = placement_radius;
        this.surface = surface;
    }
}
