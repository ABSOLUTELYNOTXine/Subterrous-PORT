package net.hecco.subterrous.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.hecco.subterrous.definition.entity.predicate.ErythmitePredicate;
import net.hecco.subterrous.definition.predicate.SparkslimePredicate;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.advancements.critereon.DamageSourcePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.EntitySubPredicates;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class STEntityLootProvider extends SimpleFabricLootTableProvider {
    private final CompletableFuture<HolderLookup.Provider> registries;

    public STEntityLootProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, LootContextParamSets.ENTITY);
        this.registries = registries;
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        //ERYTHMITE
        builder.accept(STEntities.ERYTHMITE.get().getDefaultLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.registries.resultNow(), UniformGenerator.between(0.0F, 1.0F)))
                        .add(LootItem.lootTableItem(STItems.ANTENNA.get()))
                        .when(LootItemRandomChanceCondition.randomChance(0.5F))
                        .when(LootItemKilledByPlayerCondition.killedByPlayer())
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().subPredicate(ErythmitePredicate.HAS_NO_EARS)).invert())
                )
        );

        //MIASMER
        builder.accept(STEntities.MIASMER.get().getDefaultLootTable(), LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(2.0F))
                        .add(LootItem.lootTableItem(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())))
                .withPool(LootPool.lootPool()
                        .add(TagEntry.expandTag(STTags.ItemTags.MIASMER_DISCS))
                        .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().of(EntityTypeTags.SKELETONS))))
        );

        //SPARKSLIME
        builder.accept(
                STEntities.SPARKSLIME.get().getDefaultLootTable(),
                LootTable.lootTable()
                        .withPool(
                                LootPool.lootPool()
                                        .setRolls(ConstantValue.exactly(1.0F))
                                        .add(
                                                LootItem.lootTableItem(STItems.SPARKGEL.get())
                                                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                                        .apply(EnchantedCountIncreaseFunction.lootingMultiplier(this.registries.resultNow(), UniformGenerator.between(0.0F, 1.0F)))
                                                        .when(this.killedByFrog().invert())
                                                        .when(
                                                                LootItemEntityPropertyCondition.hasProperties(
                                                                        LootContext.EntityTarget.THIS,
                                                                        EntityPredicate.Builder.entity().subPredicate(SparkslimePredicate.sized(MinMaxBounds.Ints.exactly(1)))
                                                                )
                                                        )
                                        )
                                        .add(
                                                LootItem.lootTableItem(STItems.SPARKGEL.get())
                                                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                                                        .when(this.killedByFrogVariant(FrogVariant.WARM))
                                        )
                                        .add(
                                                LootItem.lootTableItem(STItems.SPARKGEL.get())
                                                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                                                        .when(this.killedByFrogVariant(FrogVariant.COLD))
                                        )
                                        .add(
                                                LootItem.lootTableItem(STItems.SPARKGEL.get())
                                                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F)))
                                                        .when(this.killedByFrogVariant(FrogVariant.TEMPERATE))
                                        )
                        )
        );
    }

    public static EnchantedCountIncreaseFunction.Builder lootingMultiplier(HolderLookup.Provider registries, NumberProvider count) {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
        return new EnchantedCountIncreaseFunction.Builder(registryLookup.getOrThrow(Enchantments.LOOTING), count);
    }

    protected LootItemCondition.Builder killedByFrog() {
        return DamageSourceCondition.hasDamageSource(DamageSourcePredicate.Builder.damageType().source(EntityPredicate.Builder.entity().of(EntityType.FROG)));
    }

    protected LootItemCondition.Builder killedByFrogVariant(ResourceKey<FrogVariant> frogVariant) {
        return DamageSourceCondition.hasDamageSource(DamageSourcePredicate.Builder.damageType().source(EntityPredicate.Builder.entity().of(EntityType.FROG).subPredicate(EntitySubPredicates.frogVariant(BuiltInRegistries.FROG_VARIANT.getHolderOrThrow(frogVariant)))));
    }
}
