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
import net.minecraft.world.item.ItemStack;

import java.util.Optional;

public class LedgerTrigger extends SimpleCriterionTrigger<LedgerTrigger.TriggerInstance> {
    public Codec<LedgerTrigger.TriggerInstance> codec() {
        return LedgerTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, ItemStack ledger, int listedItemCount, int connectedNodeCount) {
        this.trigger(player, (triggerInstance) -> triggerInstance.matches(ledger, listedItemCount, connectedNodeCount));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, Optional<ItemStack> ledger,
                                  Optional<Integer> listedItemCount,
                                  Optional<Integer> connectedNodeCount) implements SimpleInstance {
        public static final Codec<LedgerTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create(
                (instance) -> instance
                        .group(
                                EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                                        .forGetter(LedgerTrigger.TriggerInstance::player),
                                ItemStack.OPTIONAL_CODEC
                                        .optionalFieldOf("ledger")
                                        .forGetter(TriggerInstance::ledger),
                                Codec.INT
                                        .optionalFieldOf("listedItemCount")
                                        .forGetter(TriggerInstance::listedItemCount),
                                Codec.INT
                                        .optionalFieldOf("connectedNodeCount")
                                        .forGetter(TriggerInstance::connectedNodeCount)
                        ).apply(instance, LedgerTrigger.TriggerInstance::new));

        public boolean matches(ItemStack ledger, int listedItemCount, int connectedNodeCount) {
            boolean i = false;
            boolean j = false;
            boolean k = false;
            if (this.ledger.isEmpty() || ItemStack.isSameItem(ledger, this.ledger.get())) i = true;
            if (this.listedItemCount.isEmpty() || this.listedItemCount.get() <= listedItemCount) j = true;
            if (this.connectedNodeCount.isEmpty() || this.connectedNodeCount.get() <= connectedNodeCount) k = true;
            return i && j && k;
        }

        public static Criterion<LedgerTrigger.TriggerInstance> openLedger() {
            return STDataRegistries.CriteriaTriggers.LEDGER.get().createCriterion(new LedgerTrigger.TriggerInstance(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static Criterion<LedgerTrigger.TriggerInstance> openLedger(Optional<Integer> count) {
            return STDataRegistries.CriteriaTriggers.LEDGER.get().createCriterion(new LedgerTrigger.TriggerInstance(Optional.empty(), Optional.empty(), count, Optional.empty()));
        }

        public static Criterion<LedgerTrigger.TriggerInstance> openLedger(Optional<Integer> count, Optional<Integer> connectedNodeCount) {
            return STDataRegistries.CriteriaTriggers.LEDGER.get().createCriterion(new LedgerTrigger.TriggerInstance(Optional.empty(), Optional.empty(), count, connectedNodeCount));
        }
    }
}