package net.hecco.subterrous.definition.worldgen.feature.crust_patch;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class CrustPatchFeatureConfig implements FeatureConfiguration {
    public static final Codec<CrustPatchFeatureConfig> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BlockStateProvider.CODEC.fieldOf("stone_ground_state")
                            .forGetter(config -> config.stoneGroundState),
                    BlockStateProvider.CODEC.fieldOf("deepslate_ground_state")
                            .forGetter(config -> config.deepslateGroundState),
                    PlacedFeature.CODEC.fieldOf("vegetation_feature")
                            .forGetter(config -> config.vegetationFeature),
                    CaveSurface.CODEC.fieldOf("surface")
                            .forGetter(config -> config.surface),
                    IntProvider.codec(1, 128).fieldOf("depth")
                            .forGetter(config -> config.depth),
                    Codec.intRange(1, 256).fieldOf("vertical_range")
                            .forGetter(config -> config.verticalRange),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("vegetation_chance")
                            .forGetter(config -> config.vegetationChance),
                    IntProvider.CODEC.fieldOf("xz_radius")
                            .forGetter(config -> config.horizontalRadius),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("extra_edge_column_chance")
                            .forGetter(config -> config.extraEdgeColumnChance)
            ).apply(instance, CrustPatchFeatureConfig::new)
    );

    public final BlockStateProvider stoneGroundState;
    public final BlockStateProvider deepslateGroundState;
    public final Holder<PlacedFeature> vegetationFeature;
    public final CaveSurface surface;
    public final IntProvider depth;
    public final int verticalRange;
    public final float vegetationChance;
    public final IntProvider horizontalRadius;
    public final float extraEdgeColumnChance;

    public CrustPatchFeatureConfig(
            BlockStateProvider stoneGroundState,
            BlockStateProvider deepslateGroundState,
            Holder<PlacedFeature> vegetationFeature,
            CaveSurface surface,
            IntProvider depth,
            int verticalRange,
            float vegetationChance,
            IntProvider horizontalRadius,
            float extraEdgeColumnChance
    ) {
        this.stoneGroundState = stoneGroundState;
        this.deepslateGroundState = deepslateGroundState;
        this.vegetationFeature = vegetationFeature;
        this.surface = surface;
        this.depth = depth;
        this.verticalRange = verticalRange;
        this.vegetationChance = vegetationChance;
        this.horizontalRadius = horizontalRadius;
        this.extraEdgeColumnChance = extraEdgeColumnChance;
    }
}
