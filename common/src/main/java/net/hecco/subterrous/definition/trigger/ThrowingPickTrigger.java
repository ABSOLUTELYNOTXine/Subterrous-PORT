package net.hecco.subterrous.definition.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;

import java.util.Optional;

public class ThrowingPickTrigger extends SimpleCriterionTrigger<ThrowingPickTrigger.TriggerInstance> {
    public Codec<ThrowingPickTrigger.TriggerInstance> codec() {
        return ThrowingPickTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, BlockPos pos, boolean hitEntity, boolean minedBlock, float distance, boolean above) {
        ServerLevel serverLevel = player.serverLevel();
        BlockState blockState = serverLevel.getBlockState(pos);
        LootParams lootParams = (new LootParams.Builder(serverLevel)).withParameter(LootContextParams.ORIGIN, pos.getCenter()).withParameter(LootContextParams.THIS_ENTITY, player).withParameter(LootContextParams.BLOCK_STATE, blockState).create(LootContextParamSets.BLOCK_USE);
        LootContext lootContext = (new LootContext.Builder(lootParams)).create(Optional.empty());
        this.trigger(player, (triggerInstance) -> triggerInstance.matches(lootContext, hitEntity, minedBlock, distance, above));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player, Optional<ContextAwarePredicate> location,
                                  boolean hitEntity, boolean minedBlock, Optional<Float> minDistance,
                                  boolean above) implements SimpleCriterionTrigger.SimpleInstance {
        public static final Codec<ThrowingPickTrigger.TriggerInstance> CODEC = RecordCodecBuilder.create((instance) -> instance.group(EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player").forGetter(ThrowingPickTrigger.TriggerInstance::player), ContextAwarePredicate.CODEC.optionalFieldOf("location").forGetter(ThrowingPickTrigger.TriggerInstance::location), Codec.BOOL.fieldOf("hitEntity").forGetter(ThrowingPickTrigger.TriggerInstance::hitEntity), Codec.BOOL.fieldOf("minedBlock").forGetter(ThrowingPickTrigger.TriggerInstance::minedBlock), Codec.FLOAT.optionalFieldOf("minDistance").forGetter(ThrowingPickTrigger.TriggerInstance::minDistance), Codec.BOOL.fieldOf("above").forGetter(ThrowingPickTrigger.TriggerInstance::above)).apply(instance, ThrowingPickTrigger.TriggerInstance::new));

        public boolean matches(LootContext context, boolean hitEntity, boolean minedBlock, float minDistance, boolean above) {
            return (this.location.isEmpty() || this.location.get().matches(context)) && (this.minDistance.isEmpty() || this.minDistance.get() <= minDistance) && (!this.hitEntity || hitEntity == this.hitEntity) && (!this.minedBlock || minedBlock == this.minedBlock) && (!this.above || above == this.above);
        }

        public static Criterion<ThrowingPickTrigger.TriggerInstance> any() {
            return STDataRegistries.CriteriaTriggers.THROWING_PICK.get().createCriterion(new ThrowingPickTrigger.TriggerInstance(Optional.empty(), Optional.empty(), false, false, Optional.empty(), false));
        }

        public static Criterion<ThrowingPickTrigger.TriggerInstance> hitBlock(LocationPredicate.Builder location) {
            ContextAwarePredicate contextAwarePredicate = ContextAwarePredicate.create(LocationCheck.checkLocation(location).build());
            return STDataRegistries.CriteriaTriggers.THROWING_PICK.get().createCriterion(new ThrowingPickTrigger.TriggerInstance(Optional.empty(), Optional.of(contextAwarePredicate), false, false, Optional.empty(), false));
        }

        public static Criterion<ThrowingPickTrigger.TriggerInstance> minedBlock(LocationPredicate.Builder location) {
            ContextAwarePredicate contextAwarePredicate = ContextAwarePredicate.create(LocationCheck.checkLocation(location).build());
            return STDataRegistries.CriteriaTriggers.THROWING_PICK.get().createCriterion(new ThrowingPickTrigger.TriggerInstance(Optional.empty(), Optional.of(contextAwarePredicate), false, true, Optional.empty(), false));
        }

        public static Criterion<ThrowingPickTrigger.TriggerInstance> unique(boolean hitEntity, boolean minedBlock, float distanceFromThrower, boolean above) {
            return STDataRegistries.CriteriaTriggers.THROWING_PICK.get().createCriterion(new ThrowingPickTrigger.TriggerInstance(Optional.empty(), Optional.empty(), hitEntity, minedBlock, Optional.of(distanceFromThrower), above));
        }

        public void validate(CriterionValidator validator) {
            SimpleInstance.super.validate(validator);
            this.location.ifPresent((contextAwarePredicate) -> validator.validate(contextAwarePredicate, LootContextParamSets.BLOCK_USE, ".location"));
        }
    }
}