package net.hecco.subterrous.definition.worldgen.feature.strata_ore;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

import java.util.List;

public class StrataOreConfiguration implements FeatureConfiguration {
    public static final Codec<StrataOreConfiguration> CODEC = RecordCodecBuilder.create(
            (p_67849_) -> p_67849_.group(
                    Codec.list(StrataOreConfiguration.TargetBlockState.CODEC)
                            .fieldOf("targets")
                            .forGetter((p_161027_) -> p_161027_.targetStates),
                    Codec.intRange(0, 64)
                            .fieldOf("size")
                            .forGetter((p_161025_) -> p_161025_.size)
            ).apply(p_67849_, StrataOreConfiguration::new));

    public final List<TargetBlockState> targetStates;
    public final int size;

    public StrataOreConfiguration(List<TargetBlockState> targetStates, int size) {
        this.size = size;
        this.targetStates = targetStates;
    }

    public StrataOreConfiguration(RuleTest target, BlockState state, int size) {
        this(ImmutableList.of(new TargetBlockState(target, state)), size);
    }

    public static TargetBlockState target(RuleTest target, BlockState state) {
        return new TargetBlockState(target, state);
    }

    public static class TargetBlockState {
        public static final Codec<TargetBlockState> CODEC = RecordCodecBuilder.create((p_161039_) -> p_161039_.group(RuleTest.CODEC.fieldOf("target").forGetter((p_161043_) -> p_161043_.target), BlockState.CODEC.fieldOf("state").forGetter((p_161041_) -> p_161041_.state)).apply(p_161039_, TargetBlockState::new));
        public final RuleTest target;
        public final BlockState state;

        TargetBlockState(RuleTest target, BlockState state) {
            this.target = target;
            this.state = state;
        }
    }
}
