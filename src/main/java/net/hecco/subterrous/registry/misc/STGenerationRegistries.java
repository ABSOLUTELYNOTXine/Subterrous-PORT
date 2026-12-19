package net.hecco.subterrous.registry.misc;

import net.hecco.subterrous.SubterrousForge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.Optional;

public final class STGenerationRegistries {
    private STGenerationRegistries() {
    }

    public static final class ConfiguredFeatures {
        public static final ResourceKey<ConfiguredFeature<?, ?>> ROOTWOOD = configured("rootwood");
        public static final ResourceKey<ConfiguredFeature<?, ?>> UPSIDE_DOWN_ROOTWOOD = configured("upside_down_rootwood");
        public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_AZALEA_TREE = configured("yellow_azalea_tree");
        public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_AZALEA_TREE = configured("white_azalea_tree");

        private static ResourceKey<ConfiguredFeature<?, ?>> configured(String name) {
            return ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, name));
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

        private static ResourceKey<PlacedFeature> placed(String name) {
            return ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, name));
        }

        private PlacedFeatures() {
        }
    }

    public static final class SaplingGenerators {
        public static final TreeGrower ROOTWOOD = grower("rootwood", ConfiguredFeatures.ROOTWOOD);
        public static final TreeGrower UPSIDE_DOWN_ROOTWOOD = grower("upside_down_rootwood", ConfiguredFeatures.UPSIDE_DOWN_ROOTWOOD);
        public static final TreeGrower YELLOW_AZALEA = grower("yellow_azalea", ConfiguredFeatures.YELLOW_AZALEA_TREE);
        public static final TreeGrower WHITE_AZALEA = grower("white_azalea", ConfiguredFeatures.WHITE_AZALEA_TREE);

        private static TreeGrower grower(String name, ResourceKey<ConfiguredFeature<?, ?>> feature) {
            return new TreeGrower(
                    name,
                    0.0F,
                    Optional.empty(),
                    Optional.empty(),
                    Optional.of(feature),
                    Optional.empty(),
                    Optional.empty(),
                    Optional.empty()
            );
        }

        private SaplingGenerators() {
        }
    }
}
