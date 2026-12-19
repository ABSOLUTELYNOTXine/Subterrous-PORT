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

public class PlaceRedstoneNodesTrigger extends SimpleCriterionTrigger<PlaceRedstoneNodesTrigger.TriggerInstance> {
    public Codec<PlaceRedstoneNodesTrigger.TriggerInstance> codec() {
        return PlaceRedstoneNodesTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, (triggerInstance) -> true);
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleInstance {
        public static final Codec<PlaceRedstoneNodesTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(PlaceRedstoneNodesTrigger.TriggerInstance::player)).apply(instance, PlaceRedstoneNodesTrigger.TriggerInstance::new));


        public static Criterion<PlaceRedstoneNodesTrigger.TriggerInstance> use() {
            return STDataRegistries.CriteriaTriggers.PLACE_REDSTONE_NODES.get().createCriterion(new PlaceRedstoneNodesTrigger.TriggerInstance(Optional.empty()));
        }
    }
}