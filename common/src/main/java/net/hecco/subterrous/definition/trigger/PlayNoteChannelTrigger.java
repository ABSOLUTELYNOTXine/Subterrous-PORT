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

public class PlayNoteChannelTrigger extends SimpleCriterionTrigger<PlayNoteChannelTrigger.TriggerInstance> {
    public Codec<PlayNoteChannelTrigger.TriggerInstance> codec() {
        return PlayNoteChannelTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, int ticks) {
        this.trigger(player, (triggerInstance) -> triggerInstance.matches(ticks));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player,
                                  Optional<Integer> ticks) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<PlayNoteChannelTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(PlayNoteChannelTrigger.TriggerInstance::player), Codec.INT.optionalFieldOf("ticks").forGetter(PlayNoteChannelTrigger.TriggerInstance::ticks)).apply(instance, PlayNoteChannelTrigger.TriggerInstance::new));

        public boolean matches(int ticks) {
            return this.ticks.isEmpty() || this.ticks.get() <= ticks;
        }

        public static Criterion<PlayNoteChannelTrigger.TriggerInstance> playNote() {
            return STDataRegistries.CriteriaTriggers.PLAY_NOTE_CHANNEL.get().createCriterion(new PlayNoteChannelTrigger.TriggerInstance(Optional.empty(), Optional.empty()));
        }

        public static Criterion<PlayNoteChannelTrigger.TriggerInstance> playNote(int ticks) {
            return STDataRegistries.CriteriaTriggers.PLAY_NOTE_CHANNEL.get().createCriterion(new PlayNoteChannelTrigger.TriggerInstance(Optional.empty(), Optional.of(ticks)));
        }
    }
}