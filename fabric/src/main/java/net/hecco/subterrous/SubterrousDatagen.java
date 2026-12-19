package net.hecco.subterrous;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.hecco.nexuslib.lib.compat.FabricNLCompatAPI;
import net.hecco.subterrous.datagen.*;
import net.hecco.subterrous.datagen.loot.STBlockLootProvider;
import net.hecco.subterrous.datagen.loot.STGameplayLootTableProvider;
import net.hecco.subterrous.datagen.loot.STEntityLootProvider;
import net.hecco.subterrous.datagen.tag.*;
import net.hecco.subterrous.registry.content.STBiomes;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class SubterrousDatagen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();
        pack.addProvider(STModelProvider::new);
        pack.addProvider(STLangProvider::new);
        pack.addProvider(STBlockTagProvider::new);
        pack.addProvider(STItemTagProvider::new);
        pack.addProvider(STEntityTagProvider::new);
        pack.addProvider(STEnchantmentTagProvider::new);
        pack.addProvider(STDataComponentTagProvider::new);
        pack.addProvider(STBlockLootProvider::new);
        pack.addProvider(STRecipeProvider::new);
        pack.addProvider(STEntityLootProvider::new);
        pack.addProvider(STAdvancementProvider::new);
        pack.addProvider(STGameplayLootTableProvider::new);
        pack.addProvider(STBiomeTagProvider::new);
        pack.addProvider(STDynamicRegistryProvider::new);

        FabricDataGenerator.Pack pack2 = generator.createPack();
        pack2.addProvider(STCompatLangProvider::new);

        FabricNLCompatAPI.generateCompatDatapacks(generator, Subterrous.COMPAT_MANAGER);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.BIOME, STBiomes::bootstrap);
    }
}
