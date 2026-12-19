package net.hecco.subterrous.datagen.loot;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.hecco.nexuslib.datagen.NLBlockLootTableProvider;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.RodBlock;
import net.hecco.subterrous.definition.block.RootFruitBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class STBlockLootProvider extends NLBlockLootTableProvider {
    public STBlockLootProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(Subterrous.MOD_ID, dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);

        add(STBlocks.MARL.get(), (block) -> createSingleItemTableWithSilkTouch(block, STItems.MARL_BALL.get(), ConstantValue.exactly(4.0F)));

        add(STBlocks.ROOT_FRUIT.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(STBlocks.ROOT_FRUIT.get())
                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RootFruitBlock.AGE, 3)))
                        .add(this.applyExplosionDecay(STBlocks.ROOT_FRUIT.get(), LootItem.lootTableItem(STItems.ROOT_FRUIT.get()))))
        );
        add(STBlocks.POTTED_ROOTWOOD_ROOTLET.get(), createPotFlowerItemTable(STBlocks.ROOTWOOD_ROOTLET.get()));

        dropOther(STBlocks.NOTE_CHANNEL_BASE.get(), STBlocks.NOTE_CHANNEL.get());
//        dropOther(STBlocks.VIBRATO_NOTE_CHANNEL.get(), STBlocks.NOTE_CHANNEL.get());
//        dropOther(STBlocks.PITCH_SHIFT_UP_NOTE_CHANNEL.get(), STBlocks.NOTE_CHANNEL.get());
//        dropOther(STBlocks.PITCH_SHIFT_DOWN_NOTE_CHANNEL.get(), STBlocks.NOTE_CHANNEL.get());

        add(STBlocks.ROOTWOOD.getBlock("rootwood_door").get(), createDoorTable(STBlocks.ROOTWOOD.getBlock("rootwood_door").get()));
        add(STBlocks.VIRID.getBlock("virid_door").get(), createDoorTable(STBlocks.VIRID.getBlock("virid_door").get()));

        add(STBlocks.GLOW_ISIDIA.get(), BlockLootSubProvider::createShearsOnlyDrop);
        add(STBlocks.OCHRE_LICHEN.get(), block -> createMultifaceBlockDrops(block, HAS_SHEARS));
        add(STBlocks.OCHRE_ISIDIA.get(), BlockLootSubProvider::createShearsOnlyDrop);
        add(STBlocks.RUFOUS_LICHEN.get(), block -> createMultifaceBlockDrops(block, HAS_SHEARS));
        add(STBlocks.RUFOUS_ISIDIA.get(), BlockLootSubProvider::createShearsOnlyDrop);
        add(STBlocks.VERDANT_LICHEN.get(), block -> createMultifaceBlockDrops(block, HAS_SHEARS));
        add(STBlocks.VERDANT_ISIDIA.get(), BlockLootSubProvider::createShearsOnlyDrop);
        add(STBlocks.BICE_LICHEN.get(), block -> createMultifaceBlockDrops(block, HAS_SHEARS));
        add(STBlocks.BICE_ISIDIA.get(), BlockLootSubProvider::createShearsOnlyDrop);

        add(STBlocks.REDSTONE_CRUST.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.COBBLESTONE));
        add(STBlocks.DEEPSLATE_REDSTONE_CRUST.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.COBBLED_DEEPSLATE));

//        add(STBlocks.ILLUMYCELIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.COBBLESTONE));
//        add(STBlocks.DEEPSLATE_ILLUMYCELIUM.get(), block -> createSingleItemTableWithSilkTouch(block, Blocks.COBBLED_DEEPSLATE));

        add(STBlocks.WOLFRAM_ORE.get(), block -> createOreDrop(block, STItems.RAW_WOLFRAM.get()));
        add(STBlocks.DEEPSLATE_WOLFRAM_ORE.get(), block -> createOreDrop(block, STItems.RAW_WOLFRAM.get()));
        add(STBlocks.PINK_AZALEA_LILIES.get(), createPetalsDrops(STBlocks.PINK_AZALEA_LILIES.get()));
        add(STBlocks.YELLOW_AZALEA_LILIES.get(), createPetalsDrops(STBlocks.YELLOW_AZALEA_LILIES.get()));
        add(STBlocks.WHITE_AZALEA_LILIES.get(), createPetalsDrops(STBlocks.WHITE_AZALEA_LILIES.get()));

        add(STBlocks.YELLOW_AZALEA_LEAVES.get(), (block) -> createLeavesDrops(block, STBlocks.YELLOW_AZALEA_LEAVES.get(), NORMAL_LEAVES_SAPLING_CHANCES));
        add(STBlocks.WHITE_AZALEA_LEAVES.get(), (block) -> createLeavesDrops(block, STBlocks.YELLOW_AZALEA_LEAVES.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        add(STBlocks.POTTED_YELLOW_AZALEA.get(), createPotFlowerItemTable(STBlocks.YELLOW_AZALEA.get()));
        add(STBlocks.POTTED_WHITE_AZALEA.get(), createPotFlowerItemTable(STBlocks.WHITE_AZALEA.get()));
        add(STBlocks.POTTED_GLIMMERING_ROSEBUD.get(), createPotFlowerItemTable(STBlocks.GLIMMERING_ROSEBUD.get()));
        add(STBlocks.POTTED_CITRINE_ROSE.get(), createPotFlowerItemTable(STBlocks.CITRINE_ROSE.get()));

        add(STBlocks.MOSS_SETAE.get(), BlockLootSubProvider::createShearsOnlyDrop);
        add(STBlocks.TALL_MOSS_SETAE.get(), createDoublePlantShearsDrop(STBlocks.MOSS_SETAE.get()));

        add(STBlocks.WOLFRAM_ROD.get(), this::createWolframRodDrop);

        dropWhenSilkTouch(STBlocks.REDSTONE_HEART.get());

        add(STBlocks.REDSTONE_CLUSTER.get(), createSilkTouchDispatchTable(STBlocks.REDSTONE_CLUSTER.get(), applyExplosionDecay(STBlocks.REDSTONE_CLUSTER.get(), LootItem.lootTableItem(Items.REDSTONE)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F)))
                .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE))))));

        add(STBlocks.REDSTONE_BUDS.get(), createSilkTouchDispatchTable(STBlocks.REDSTONE_BUDS.get(), this.applyExplosionDecay(STBlocks.REDSTONE_BUDS.get(), LootItem.lootTableItem(Items.REDSTONE)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE))))));

        dropWhenSilkTouch(STBlocks.ERYTHMITE_EGGS.get());

        this.add(STBlocks.CITRINE_CLUSTER.get(), (block) -> this.createSilkTouchDispatchTable(block, LootItem.lootTableItem(STItems.CITRINE_SHARD.get())
                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(4.0F)))
                .apply(ApplyBonusCount.addOreBonusCount(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                .when(MatchTool.toolMatches(net.minecraft.advancements.critereon.ItemPredicate.Builder.item().of(ItemTags.CLUSTER_MAX_HARVESTABLES)))
                .otherwise(this.applyExplosionDecay(block, LootItem.lootTableItem(STItems.CITRINE_SHARD.get())
                        .apply(SetItemCountFunction.setCount(ConstantValue.exactly(2.0F)))))));

        dropWhenSilkTouch(STBlocks.LUCENT_GLASS.get());
        dropWhenSilkTouch(STBlocks.LUCENT_GLASS_PANE.get());

        dropWhenSilkTouch(STBlocks.SMALL_CITRINE_BUD.get());
        dropWhenSilkTouch(STBlocks.MEDIUM_CITRINE_BUD.get());
        dropWhenSilkTouch(STBlocks.LARGE_CITRINE_BUD.get());
        add(STBlocks.BUDDING_CITRINE.get(), noDrop());
        add(STBlocks.BUDDING_AMETRINE.get(), noDrop());

        dropSelf(STBlocks.AMETHYST_TORCH.get());
        dropSelf(STBlocks.CITRINE_TORCH.get());
        dropSelf(STBlocks.QUARTZ_TORCH.get());
        dropSelf(STBlocks.EMERALD_TORCH.get());
        dropSelf(STBlocks.DIAMOND_TORCH.get());
        dropSelf(STBlocks.LAPIS_TORCH.get());
        dropSelf(STBlocks.ROOTWOOD_SIGN.get());
        dropSelf(STBlocks.ROOTWOOD_HANGING_SIGN.get());
        dropSelf(STBlocks.VIRID_SIGN.get());
        dropSelf(STBlocks.VIRID_HANGING_SIGN.get());
        usedBlocks.add(STBlocks.LEDGER_LECTERN.get());

        add(STBlocks.GRUS.get(), (block) -> createSilkTouchDispatchTable(block, applyExplosionCondition(block, LootItem.lootTableItem(Items.FLINT)
                .when(BonusLevelTableCondition.bonusLevelFlatChance(registryLookup.getOrThrow(Enchantments.FORTUNE),
                        0.1F, 0.14285715F, 0.25F, 1.0F)).otherwise(LootItem.lootTableItem(block)))));

        generateDefaultLootTables();

        this.add(CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get(), this.createSlabItemTable(CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get()));
        usedBlocks.add(CavernsAndChasmsIntegration.WOLFRAM_INGOT.get());
        usedBlocks.add(CavernsAndChasmsIntegration.GRAY_BRICK.get());
        //COMPAT

        var compat_content = Subterrous.COMPAT_MANAGER.CONTENT_TO_INTEGRATION.keySet().stream().map(Supplier::get).toList();
        for(Object obj : compat_content) {
            if (obj instanceof Block block)
            if(!usedBlocks.contains(block)) {
                this.dropSelf(block);
            }
        }
    }

    private LootTable.Builder createWolframRodDrop(Block rod) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(this.applyExplosionCondition(rod, LootItem.lootTableItem(rod)
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(rod)
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RodBlock.X, true))
                                        )
                                )
                        )
                )
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(this.applyExplosionCondition(rod, LootItem.lootTableItem(rod)
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(rod)
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RodBlock.Y, true))
                                        )
                                )
                        )
                )
                .withPool(LootPool.lootPool()
                        .setRolls(ConstantValue.exactly(1.0F))
                        .add(this.applyExplosionCondition(rod, LootItem.lootTableItem(rod)
                                        .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(rod)
                                                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RodBlock.Z, true))
                                        )
                                )
                        )
                );
    }
}