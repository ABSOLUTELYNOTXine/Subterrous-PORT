package net.hecco.subterrous.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableProvider;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction;
import net.minecraft.world.level.storage.loot.functions.SetStewEffectFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.predicates.LocationCheck;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class STGameplayLootTableProvider extends SimpleFabricLootTableProvider {
    public STGameplayLootTableProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, LootContextParamSets.CHEST);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> builder) {
        builder.accept(STDataRegistries.LootKeys.ERYTHMITE_SHEARING, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(2))
                        .add(LootItem.lootTableItem(STItems.ANTENNA.get()))
                )
                .setRandomSequence(STDataRegistries.LootKeys.ERYTHMITE_SHEARING.location())
        );

        //ROOTWOOD DWELLING (DECORATED POT)
        builder.accept(STDataRegistries.LootKeys.ROOTWOOD_DWELLING_DECORATED_POT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        //LOW QUALITY
                        .add(LootItem.lootTableItem(Items.HANGING_ROOTS).setWeight(9)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))
                        .add(LootItem.lootTableItem(Items.STICK).setWeight(10)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.POISONOUS_POTATO).setWeight(9))
                        //HIGH QUALITY
                        .add(LootItem.lootTableItem(STItems.ROOT_FRUIT.get()).setWeight(8)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.POTATO).setWeight(9)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))
                        .add(LootItem.lootTableItem(Items.COAL).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))
                        .add(LootItem.lootTableItem(Items.CHARCOAL).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))
                        .add(LootItem.lootTableItem(Items.COAL_BLOCK).setWeight(1))
                        .add(LootItem.lootTableItem(Items.TORCH).setWeight(8)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(5, 9))))
                )
        );

        //ROOTWOOD DWELLING (CHEST)
        builder.accept(STDataRegistries.LootKeys.ROOTWOOD_DWELLING_CHEST, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(UniformGenerator.between(2, 3))
                        //LOW QUALITY
                        .add(LootItem.lootTableItem(STItems.MARL_BALL.get()).setWeight(8)
                                .when(LocationCheck.checkLocation(LocationPredicate.Builder.atYLocation(MinMaxBounds.Doubles.atMost(8.0D))))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))))
                        .add(LootItem.lootTableItem(Items.CLAY_BALL).setWeight(8)
                                .when(LocationCheck.checkLocation(LocationPredicate.Builder.atYLocation(MinMaxBounds.Doubles.atLeast(-8.0D))))
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))))
                        .add(LootItem.lootTableItem(Items.HANGING_ROOTS).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))))
                        .add(LootItem.lootTableItem(Items.POINTED_DRIPSTONE).setWeight(4)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))))
                        .add(LootItem.lootTableItem(Items.GLASS_BOTTLE).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))
                        .add(LootItem.lootTableItem(Items.BOWL).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))
                        .add(LootItem.lootTableItem(Items.STICK).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 5))))
                        .add(LootItem.lootTableItem(Items.ARROW).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(7, 10))))

                        //NOT JUNK QUALITY(??)
                        .add(LootItem.lootTableItem(Items.POTATO).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 7))))
                        .add(LootItem.lootTableItem(Items.POISONOUS_POTATO).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 7))))
                        .add(LootItem.lootTableItem(Items.SUSPICIOUS_STEW).setWeight(4)
                                .apply(SetStewEffectFunction.stewEffect()
                                        .withEffect(MobEffects.NIGHT_VISION, UniformGenerator.between(7, 10))
                                        .withEffect(MobEffects.JUMP, UniformGenerator.between(7, 10))
                                        .withEffect(MobEffects.WEAKNESS, UniformGenerator.between(6, 8))
                                        .withEffect(MobEffects.BLINDNESS, UniformGenerator.between(5, 7))
                                        .withEffect(MobEffects.POISON, UniformGenerator.between(10, 20))
                                        .withEffect(MobEffects.SATURATION, UniformGenerator.between(7, 10))
                                )
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 6))))
                        .add(LootItem.lootTableItem(Items.COAL).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 9))))
                        .add(LootItem.lootTableItem(Items.CHARCOAL).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 9))))
                        .add(LootItem.lootTableItem(STItems.ROOT_FRUIT.get()).setWeight(8)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))))
                        .add(LootItem.lootTableItem(Items.FLINT).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6))))
                )
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(2))
                        //LOW QUALITY
                        .add(LootItem.lootTableItem(Items.STONE_PICKAXE).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.25F, 0.66F))))
                        .add(LootItem.lootTableItem(Items.STONE_SWORD).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.25F, 0.66F))))
                        .add(LootItem.lootTableItem(Items.WOODEN_SWORD).setWeight(5)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.15F, 0.4F))))
                        .add(LootItem.lootTableItem(Items.POTION).setWeight(7)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3)))
                                .apply(SetPotionFunction.setPotion(Potions.WATER)))

                        //HIGH QUALITY
                        .add(LootItem.lootTableItem(Items.RAW_COPPER).setWeight(8)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8))))
                        .add(LootItem.lootTableItem(Items.IRON_AXE).setWeight(6)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.2F, 0.4F))))
                        .add(LootItem.lootTableItem(Items.NAME_TAG).setWeight(7))
                        .add(LootItem.lootTableItem(Items.MELON_SEEDS).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.PUMPKIN_SEEDS).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 4))))
                        .add(LootItem.lootTableItem(Items.LEATHER_HELMET).setWeight(6)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.4F, 0.75F))))
                        .add(LootItem.lootTableItem(Items.LEATHER_BOOTS).setWeight(6)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.4F, 0.75F))))
                        .add(LootItem.lootTableItem(STItems.THROWING_PICK.get()).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(6, 12))))
                )
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        //LOW QUALITY
                        .add(LootItem.lootTableItem(Items.IRON_PICKAXE).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.5F, 0.75F))))
                        .add(LootItem.lootTableItem(Items.IRON_SWORD).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.5F, 0.75F))))
                        .add(LootItem.lootTableItem(Items.RAW_IRON).setWeight(6)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 7))))
                        .add(LootItem.lootTableItem(Items.BUCKET).setWeight(8)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2))))
                        .add(LootItem.lootTableItem(Items.APPLE).setWeight(5)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3))))

                        //HIGH QUALITY
                        .add(LootItem.lootTableItem(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get()).setWeight(12))
                        .add(LootItem.lootTableItem(Items.CHAINMAIL_BOOTS).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.5F, 0.66F))))
                        .add(LootItem.lootTableItem(Items.CHAINMAIL_LEGGINGS).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.5F, 0.66F))))
                        .add(LootItem.lootTableItem(Items.CHAINMAIL_CHESTPLATE).setWeight(8)
                                .apply(SetItemDamageFunction.setDamage(UniformGenerator.between(0.5F, 0.66F))))
                )
        );
    }
}