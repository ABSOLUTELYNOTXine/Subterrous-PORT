package net.hecco.subterrous.definition.worldgen.feature.strata_ore;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

import java.util.List;

public final class StrataOreConfiguration implements FeatureConfiguration {
    public static final Codec<StrataOreConfiguration> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.list(TargetBlockState.CODEC)
                            .fieldOf("targets")
                            .forGetter(config -> config.targetStates),
                    Codec.intRange(0, 64)
                            .fieldOf("size")
                            .forGetter(config -> config.size)
            ).apply(instance, StrataOreConfiguration::new)
    );

    public final List<TargetBlockState> targetStates;
    public final int size;

    public StrataOreConfiguration(List<TargetBlockState> targetStates, int size) {
        this.targetStates = List.copyOf(targetStates);
        this.size = size;
    }

    public static final class TargetBlockState {
        public static final Codec<TargetBlockState> CODEC = RecordCodecBuilder.create(instance ->
                instance.group(
                        RuleTest.CODEC.fieldOf("target").forGetter(target -> target.target),
                        BlockState.CODEC.fieldOf("state").forGetter(target -> target.state)
                ).apply(instance, TargetBlockState::new)
        );

        public final RuleTest target;
        public final BlockState state;

        public TargetBlockState(RuleTest target, BlockState state) {
            this.target = target;
            this.state = state;
        }
    }
}
