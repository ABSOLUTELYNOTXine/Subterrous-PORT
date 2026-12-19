package net.hecco.subterrous.definition.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class DecapitateMiasmerTrigger extends SimpleCriterionTrigger<DecapitateMiasmerTrigger.TriggerInstance> {
    public Codec<DecapitateMiasmerTrigger.TriggerInstance> codec() {
        return DecapitateMiasmerTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<DecapitateMiasmerTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(DecapitateMiasmerTrigger.TriggerInstance::player)).apply(instance, DecapitateMiasmerTrigger.TriggerInstance::new));


        public static Criterion<DecapitateMiasmerTrigger.TriggerInstance> use() {
            return STDataRegistries.CriteriaTriggers.DECAPITATE_MIASMER.get().createCriterion(new DecapitateMiasmerTrigger.TriggerInstance(Optional.empty()));
        }
    }
}