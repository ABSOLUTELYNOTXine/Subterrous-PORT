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

public class AvoidSparkslimeAttackTrigger extends SimpleCriterionTrigger<AvoidSparkslimeAttackTrigger.TriggerInstance> {
    public Codec<AvoidSparkslimeAttackTrigger.TriggerInstance> codec() {
        return AvoidSparkslimeAttackTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<AvoidSparkslimeAttackTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(AvoidSparkslimeAttackTrigger.TriggerInstance::player)).apply(instance, AvoidSparkslimeAttackTrigger.TriggerInstance::new));

        public static Criterion<AvoidSparkslimeAttackTrigger.TriggerInstance> avoidSparkslime() {
            return STDataRegistries.CriteriaTriggers.AVOID_SPARKSLIME_ATTACK.get().createCriterion(new AvoidSparkslimeAttackTrigger.TriggerInstance(Optional.empty()));
        }
    }
}