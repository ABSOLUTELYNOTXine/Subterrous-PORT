package net.hecco.subterrous.registry;

import net.hecco.subterrous.SubterrousForge;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.RootwoodFeature;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.RootwoodFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.UpsideDownRootwoodFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;

public final class STWorldgenFeatures {
    private static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, SubterrousForge.MOD_ID);

    public static final net.minecraftforge.registries.RegistryObject<Feature<?>> ROOTWOOD =
            FEATURES.register("rootwood", () -> new RootwoodFeature(RootwoodFeatureConfig.CODEC));
    public static final net.minecraftforge.registries.RegistryObject<Feature<?>> UPSIDE_DOWN_ROOTWOOD =
            FEATURES.register("upside_down_rootwood", () -> new UpsideDownRootwoodFeature(RootwoodFeatureConfig.CODEC));

    private STWorldgenFeatures() {
    }

    public static void register(IEventBus modBus) {
        FEATURES.register(modBus);
    }
}
