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

public class BulwarkBashTrigger extends SimpleCriterionTrigger<BulwarkBashTrigger.TriggerInstance> {
    public Codec<BulwarkBashTrigger.TriggerInstance> codec() {
        return BulwarkBashTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, int targets) {
        this.trigger(player, (triggerInstance) -> triggerInstance.matches(targets));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, Optional<Integer> targets) implements SimpleInstance {
        public static final Codec<BulwarkBashTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) ->
                instance.group(
                        EntityPredicate.ADVANCEMENT_CODEC
                                .optionalFieldOf("player")
                                .forGetter(BulwarkBashTrigger.TriggerInstance::player),
                        Codec.INT
                                .optionalFieldOf("targets")
                                .forGetter(BulwarkBashTrigger.TriggerInstance::targets)
                ).apply(instance, BulwarkBashTrigger.TriggerInstance::new));

        public boolean matches(int targets) {
            return this.targets.map(integer -> targets >= integer).orElse(true);
        }

        public static Criterion<BulwarkBashTrigger.TriggerInstance> bash() {
            return STDataRegistries.CriteriaTriggers.BULWARK_BASH.get().createCriterion(new BulwarkBashTrigger.TriggerInstance(Optional.empty(), Optional.empty()));
        }
        public static Criterion<BulwarkBashTrigger.TriggerInstance> bash(int targets) {
            return STDataRegistries.CriteriaTriggers.BULWARK_BASH.get().createCriterion(new BulwarkBashTrigger.TriggerInstance(Optional.empty(), Optional.of(targets)));
        }
    }
}