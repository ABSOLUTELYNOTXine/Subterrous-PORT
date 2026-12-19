package net.hecco.subterrous.definition.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public class NegateHardnessTrigger extends SimpleCriterionTrigger<NegateHardnessTrigger.TriggerInstance> {
    public Codec<NegateHardnessTrigger.TriggerInstance> codec() {
        return NegateHardnessTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, BlockState state) {
        this.trigger(player, (triggerInstance) -> triggerInstance.matches(state));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, Optional<Holder<Block>> block) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<NegateHardnessTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(NegateHardnessTrigger.TriggerInstance::player), BuiltInRegistries.BLOCK.holderByNameCodec().optionalFieldOf("block").forGetter(TriggerInstance::block)).apply(instance, NegateHardnessTrigger.TriggerInstance::new));

        public boolean matches(BlockState state) {
            return this.block.isEmpty() || state.is(block.get());
        }

        public static Criterion<NegateHardnessTrigger.TriggerInstance> negatesHardness(Block block) {
            return STDataRegistries.CriteriaTriggers.NEGATES_HARDNESS.get().createCriterion(new NegateHardnessTrigger.TriggerInstance(Optional.empty(), Optional.of(block.builtInRegistryHolder())));
        }
    }
}