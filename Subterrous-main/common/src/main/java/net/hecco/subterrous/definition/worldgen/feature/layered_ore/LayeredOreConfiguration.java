package net.hecco.subterrous.definition.worldgen.feature.layered_ore;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

import java.util.List;

public class LayeredOreConfiguration implements FeatureConfiguration {
    public static final Codec<LayeredOreConfiguration> CODEC = RecordCodecBuilder.create(
            (p_67849_) -> p_67849_.group(
                    Codec.list(LayeredOreConfiguration.TargetBlockState.CODEC)
                            .fieldOf("outer_targets")
                            .forGetter((p_161027_) -> p_161027_.outerTargetStates),
                    Codec.list(LayeredOreConfiguration.TargetBlockState.CODEC)
                            .fieldOf("middle_targets")
                            .forGetter((p_161027_) -> p_161027_.outerTargetStates),
                    Codec.list(LayeredOreConfiguration.TargetBlockState.CODEC)
                            .fieldOf("inner_targets")
                            .forGetter((p_161027_) -> p_161027_.innerTargetStates),
                    Codec.intRange(0, 64)
                            .fieldOf("outer_size")
                            .forGetter((p_161025_) -> p_161025_.outerSize),
                    Codec.intRange(0, 64)
                            .fieldOf("middle_size")
                            .forGetter((p_161025_) -> p_161025_.middleSize),
                    Codec.intRange(0, 64)
                            .fieldOf("inner_size")
                            .forGetter((p_161025_) -> p_161025_.innerSize),
                    Codec.intRange(0, 4)
                            .fieldOf("surface_outer_layer_thickness")
                            .forGetter((p_161025_) -> p_161025_.surfaceOuterLayerThickness)
            ).apply(p_67849_, LayeredOreConfiguration::new));
    public final List<TargetBlockState> outerTargetStates;
    public final List<TargetBlockState> middleTargetStates;
    public final List<TargetBlockState> innerTargetStates;
    public final int outerSize;
    public final int middleSize;
    public final int innerSize;
    public final int surfaceOuterLayerThickness;

    public LayeredOreConfiguration(List<TargetBlockState> outerTargetStates, List<TargetBlockState> middleTargetStates, List<TargetBlockState> innerTargetStates, int outerSize, int middleSize, int innerSize, int surfaceOuterLayerThickness) {
        this.outerSize = outerSize;
        this.middleSize = middleSize;
        this.innerSize = innerSize;
        this.outerTargetStates = outerTargetStates;
        this.middleTargetStates = middleTargetStates;
        this.innerTargetStates = innerTargetStates;
        this.surfaceOuterLayerThickness = surfaceOuterLayerThickness;
    }

    public static TargetBlockState target(RuleTest target, BlockState state, BlockState topState, float failChance) {
        return new TargetBlockState(target, state, topState, failChance);
    }

    public static class TargetBlockState {
        public static final Codec<TargetBlockState> CODEC = RecordCodecBuilder.create(
                (p_161039_) -> p_161039_.group(
                        RuleTest.CODEC
                                .fieldOf("target")
                                .forGetter((p_161043_) -> p_161043_.target),
                        BlockState.CODEC
                                .fieldOf("state")
                                .forGetter((p_161041_) -> p_161041_.state),
                        BlockState.CODEC
                                .fieldOf("air_above_state")
                                .forGetter((p_161041_) -> p_161041_.airAboveState),
                        Codec.FLOAT
                                .fieldOf("fail_chance")
                                .forGetter((p_161043_) -> p_161043_.failChance)
                ).apply(p_161039_, TargetBlockState::new));
        public final RuleTest target;
        public final BlockState state;
        public final BlockState airAboveState;
        public final float failChance;

        TargetBlockState(RuleTest target, BlockState state, BlockState airAboveState, float failChance) {
            this.target = target;
            this.state = state;
            this.airAboveState = airAboveState;
            this.failChance = failChance;
        }
    }
}
