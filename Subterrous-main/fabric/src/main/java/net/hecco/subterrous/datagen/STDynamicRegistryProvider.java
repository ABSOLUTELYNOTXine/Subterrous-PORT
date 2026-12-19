package net.hecco.subterrous.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.hecco.subterrous.registry.content.STBiomes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;

public class STDynamicRegistryProvider extends FabricDynamicRegistryProvider {
    public STDynamicRegistryProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void configure(HolderLookup.Provider provider, Entries entries) {
        var biomeLookup = provider.lookupOrThrow(Registries.BIOME);

        entries.add(biomeLookup.getOrThrow(STBiomes.REDSTONE_CAVES));
        entries.add(biomeLookup.getOrThrow(STBiomes.ROOTWOOD_THICKET));
    }

    @Override
    public String getName() {
        return "Subterrous Registry Provider";
    }
}