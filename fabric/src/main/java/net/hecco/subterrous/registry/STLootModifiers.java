package net.hecco.subterrous.registry;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

public class STLootModifiers {
    private static final ResourceKey<LootTable> ABANDONED_MINESHAFT = BuiltInLootTables.ABANDONED_MINESHAFT;
    private static final ResourceKey<LootTable> ABANDONED_ROOTWOOD_MINESHAFT = STDataRegistries.LootKeys.ABANDONED_ROOTWOOD_MINESHAFT;
    private static final ResourceKey<LootTable> DUNGEON = BuiltInLootTables.SIMPLE_DUNGEON;

    public static void modify() {
        LootTableEvents.MODIFY.register((key, tableBuilder, source, wrapperLookup) -> {
            if (ABANDONED_MINESHAFT.equals(key) || ABANDONED_ROOTWOOD_MINESHAFT.equals(key) || DUNGEON.equals(key)) {
                tableBuilder.withPool(
                        LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0F))
                                .add(EmptyLootItem.emptyItem().setWeight(3))
                                .add(LootItem.lootTableItem(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get()).setWeight(1))
                );
            }
        });
    }
}
