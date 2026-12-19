package net.hecco.subterrous.loot;

import com.google.common.base.Suppliers;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;

import java.util.function.Supplier;

public class ReplaceItemModifier extends AddTableLootModifier {
    public static final Supplier<MapCodec<ReplaceItemModifier>> CODEC = Suppliers.memoize(() -> RecordCodecBuilder
            .mapCodec(inst -> codecStart(inst).and(ResourceKey.codec(Registries.LOOT_TABLE).fieldOf("lootTable")
            .forGetter((smothingaboutlootmodifier) -> smothingaboutlootmodifier.lootTable)).apply(inst, ReplaceItemModifier::new)));
    private final ResourceKey<LootTable> lootTable;

    protected ReplaceItemModifier(LootItemCondition[] lootItemConditions, ResourceKey<LootTable> key) {
        super(lootItemConditions, key);
        this.lootTable = key;
    }

    @Override
    protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> list, LootContext ctx) {
        return list;
    }
}