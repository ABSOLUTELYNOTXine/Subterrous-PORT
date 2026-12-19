package net.hecco.subterrous.loot;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.Subterrous;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class STLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> REGISTER = DeferredRegister.create(NeoForgeRegistries.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Subterrous.MOD_ID);

    public static final Supplier<MapCodec<? extends IGlobalLootModifier>> REPLACE_ITEM = REGISTER.register("replace_item", ReplaceItemModifier.CODEC);
}
