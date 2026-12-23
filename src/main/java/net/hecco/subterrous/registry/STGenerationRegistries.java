package net.hecco.subterrous.registry;

import net.hecco.subterrous.SubterrousForge;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.RootwoodTreeGrower;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class STGenerationRegistries {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ROOTWOOD =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, "rootwood"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> UPSIDE_DOWN_ROOTWOOD =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, "upside_down_rootwood"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_AZALEA_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, "yellow_azalea_tree"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_AZALEA_TREE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, "white_azalea_tree"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> CITRINE_GEODE = configuredFeature("citrine_geode");
    public static final ResourceKey<ConfiguredFeature<?, ?>> AMETRINE_GEODE = configuredFeature("ametrine_geode");

    public static final ResourceKey<PlacedFeature> ORE_ARKOSE_STRATA = placedFeature("ore_arkose_strata");
    public static final ResourceKey<PlacedFeature> ORE_DACITE = placedFeature("ore_dacite");
    public static final ResourceKey<PlacedFeature> ORE_GABBRO = placedFeature("ore_gabbro");
    public static final ResourceKey<PlacedFeature> ORE_SHALE = placedFeature("ore_shale");
    public static final ResourceKey<PlacedFeature> ORE_MARL = placedFeature("ore_marl");
    public static final ResourceKey<PlacedFeature> PEAKS_MARLSTONE = placedFeature("peaks_marlstone");
    public static final ResourceKey<PlacedFeature> SHORE_SHALE = placedFeature("shore_shale");
    public static final ResourceKey<PlacedFeature> DISK_MARL = placedFeature("disk_marl");
    public static final ResourceKey<PlacedFeature> DISK_OCEAN_MARL = placedFeature("disk_ocean_marl");
    public static final ResourceKey<PlacedFeature> CITRINE_GEODE_PLACED = placedFeature("citrine_geode");
    public static final ResourceKey<PlacedFeature> AMETRINE_GEODE_PLACED = placedFeature("ametrine_geode");
    public static final ResourceKey<PlacedFeature> AZALEAS = placedFeature("azaleas");
    public static final ResourceKey<PlacedFeature> AZALEA_LILIES = placedFeature("azalea_lilies");
    public static final ResourceKey<PlacedFeature> GLIMMERING_ROSEBUD = placedFeature("glimmering_rosebud");

    private static ResourceKey<ConfiguredFeature<?, ?>> configuredFeature(String name) {
        return ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                new ResourceLocation(SubterrousForge.MOD_ID, name)
        );
    }

    private static ResourceKey<PlacedFeature> placedFeature(String name) {
        return ResourceKey.create(
                Registries.PLACED_FEATURE,
                new ResourceLocation(SubterrousForge.MOD_ID, name)
        );
    }

    public static final AbstractTreeGrower ROOTWOOD_GROWER = new RootwoodTreeGrower(ROOTWOOD);
    public static final AbstractTreeGrower UPSIDE_DOWN_ROOTWOOD_GROWER = new RootwoodTreeGrower(UPSIDE_DOWN_ROOTWOOD);
    public static final AbstractTreeGrower YELLOW_AZALEA_GROWER = new RootwoodTreeGrower(YELLOW_AZALEA_TREE);
    public static final AbstractTreeGrower WHITE_AZALEA_GROWER = new RootwoodTreeGrower(WHITE_AZALEA_TREE);

    private STGenerationRegistries() {
    }
}
