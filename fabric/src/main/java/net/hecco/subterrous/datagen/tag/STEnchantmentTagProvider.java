package net.hecco.subterrous.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantments;

import java.util.concurrent.CompletableFuture;

public class STEnchantmentTagProvider extends FabricTagProvider.EnchantmentTagProvider {
    public STEnchantmentTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        getOrCreateTagBuilder(EnchantmentTags.NON_TREASURE)
                .addOptional(STDataRegistries.Enchantments.BATTERING)
                .addOptional(STDataRegistries.Enchantments.CONCUSSIVE)
        ;
        getOrCreateTagBuilder(STTags.EnchantmentTags.SHIELD_BASH_EXCLUSIVE_SET)
                .addOptional(STDataRegistries.Enchantments.BATTERING)
                .addOptional(Enchantments.KNOCKBACK)
        ;
    }
}