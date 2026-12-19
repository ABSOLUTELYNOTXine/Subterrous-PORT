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

public class UseCitrineRoseTrigger extends SimpleCriterionTrigger<UseCitrineRoseTrigger.TriggerInstance> {
    public Codec<UseCitrineRoseTrigger.TriggerInstance> codec() {
        return UseCitrineRoseTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<UseCitrineRoseTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(UseCitrineRoseTrigger.TriggerInstance::player)).apply(instance, UseCitrineRoseTrigger.TriggerInstance::new));


        public static Criterion<UseCitrineRoseTrigger.TriggerInstance> use() {
            return STDataRegistries.CriteriaTriggers.USE_CITRINE_ROSE.get().createCriterion(new UseCitrineRoseTrigger.TriggerInstance(Optional.empty()));
        }
    }
}