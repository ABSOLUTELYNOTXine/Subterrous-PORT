package net.hecco.subterrous.definition.worldgen.feature.redstone_crystal;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

public class RedstoneCrystalFeatureConfig implements FeatureConfiguration {
    protected final int first_crystal_height;
    protected final int second_crystal_height;
    protected final float second_crystal_chance;
    public final CaveSurface surface;
    public static final Codec<RedstoneCrystalFeatureConfig> CODEC = RecordCodecBuilder.create((instance) ->
                    instance.group(
                            Codec.intRange(1, 10).fieldOf("first_crystal_height")
                                    .forGetter((placer) -> placer.first_crystal_height),
                            Codec.intRange(1, 10)
                                    .fieldOf("second_crystal_height")
                                    .forGetter((placer) -> placer.second_crystal_height),
                            Codec.FLOAT
                                    .fieldOf("second_crystal_chance")
                                    .forGetter((placer) -> placer.second_crystal_chance),
                            CaveSurface.CODEC.fieldOf("surface")
                                    .forGetter((config) -> config.surface)
                            ).apply(instance, RedstoneCrystalFeatureConfig::new)

    );

    public RedstoneCrystalFeatureConfig(int first_crystal_height, int second_crystal_height, float second_crystal_chance, CaveSurface surface) {
        this.first_crystal_height = first_crystal_height;
        this.second_crystal_height = second_crystal_height;
        this.second_crystal_chance = second_crystal_chance;
        this.surface = surface;
    }
}
