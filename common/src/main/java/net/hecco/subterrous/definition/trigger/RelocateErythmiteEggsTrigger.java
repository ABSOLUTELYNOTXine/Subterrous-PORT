package net.hecco.subterrous.definition.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class RelocateErythmiteEggsTrigger extends SimpleCriterionTrigger<RelocateErythmiteEggsTrigger.TriggerInstance> {
    public Codec<RelocateErythmiteEggsTrigger.TriggerInstance> codec() {
        return RelocateErythmiteEggsTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<RelocateErythmiteEggsTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(RelocateErythmiteEggsTrigger.TriggerInstance::player)).apply(instance, RelocateErythmiteEggsTrigger.TriggerInstance::new));


        public static Criterion<RelocateErythmiteEggsTrigger.TriggerInstance> use() {
            return STDataRegistries.CriteriaTriggers.RELOCATE_ERYTHMITE_EGGS.get().createCriterion(new RelocateErythmiteEggsTrigger.TriggerInstance(Optional.empty()));
        }
    }
}