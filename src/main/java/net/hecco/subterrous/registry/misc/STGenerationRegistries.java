package net.hecco.subterrous.registry.misc;

import net.hecco.subterrous.SubterrousForge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public final class STGenerationRegistries {
    private STGenerationRegistries() {
    }

    public static final class ConfiguredFeatures {
        public static final ResourceKey<ConfiguredFeature<?, ?>> ROOTWOOD = configured("rootwood");
        public static final ResourceKey<ConfiguredFeature<?, ?>> UPSIDE_DOWN_ROOTWOOD = configured("upside_down_rootwood");
        public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_AZALEA_TREE = configured("yellow_azalea_tree");
        public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_AZALEA_TREE = configured("white_azalea_tree");

        private static ResourceKey<ConfiguredFeature<?, ?>> configured(String id) {
            return ResourceKey.create(
                    Registries.CONFIGURED_FEATURE,
                    new ResourceLocation(SubterrousForge.MOD_ID, id)
            );
        }

        private ConfiguredFeatures() {
        }
    }

    public static final class PlacedFeatures {
        public static final ResourceKey<PlacedFeature> ROOTWOOD = placed("rootwood");
        public static final ResourceKey<PlacedFeature> UPSIDE_DOWN_ROOTWOOD = placed("upside_down_rootwood");
        public static final ResourceKey<PlacedFeature> ORE_WOLFRAM = placed("ore_wolfram");
        public static final ResourceKey<PlacedFeature> CITRINE_GEODE = placed("citrine_geode");
        public static final ResourceKey<PlacedFeature> AMETRINE_GEODE = placed("ametrine_geode");
        public static final ResourceKey<PlacedFeature> REDSTONE_CRYSTAL = placed("redstone_crystal");
        public static final ResourceKey<PlacedFeature> SMALL_REDSTONE_CRYSTALS = placed("small_redstone_crystals");

        private static ResourceKey<PlacedFeature> placed(String id) {
            return ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    new ResourceLocation(SubterrousForge.MOD_ID, id)
            );
        }

        private PlacedFeatures() {
        }
    }
}
