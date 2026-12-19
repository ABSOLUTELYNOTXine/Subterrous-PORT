package net.hecco.subterrous.registry.misc;

import com.mojang.serialization.MapCodec;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.worldgen.feature.crust_patch.CrustPatchFeature;
import net.hecco.subterrous.definition.worldgen.feature.crust_patch.CrustPatchFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.layered_ore.LayeredOreConfiguration;
import net.hecco.subterrous.definition.worldgen.feature.layered_ore.LayeredOreFeature;
import net.hecco.subterrous.definition.worldgen.feature.lichen_growth.LichenGrowthFeature;
import net.hecco.subterrous.definition.worldgen.feature.lichen_growth.LichenGrowthFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.noise_based_selector.NoiseBasedFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.noise_based_selector.NoiseBasedSelectorFeature;
import net.hecco.subterrous.definition.worldgen.feature.redstone_crystal.RedstoneCrystalFeature;
import net.hecco.subterrous.definition.worldgen.feature.redstone_crystal.RedstoneCrystalFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.redstone_crystal.small.SmallRedstoneCrystalsFeature;
import net.hecco.subterrous.definition.worldgen.feature.redstone_crystal.small.SmallRedstoneCrystalsFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.RootwoodFeature;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.RootwoodFeatureConfig;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.UpsideDownRootwoodFeature;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.thicket.MixedLakeFeature;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.thicket.STHugeBrownMushroomFeature;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.thicket.STHugeRedMushroomFeature;
import net.hecco.subterrous.definition.worldgen.feature.strata_ore.StrataOreConfiguration;
import net.hecco.subterrous.definition.worldgen.feature.strata_ore.StrataOreFeature;
import net.hecco.subterrous.definition.worldgen.structure.dwelling.CaveDwellingPiece;
import net.hecco.subterrous.definition.worldgen.structure.dwelling.CaveDwellingStructure;
import net.hecco.subterrous.definition.worldgen.structure.mineshaft.STMineshaftStructure;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.HugeMushroomFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

public class STGenerationRegistries {

    public static void register() {
        Features.register();
        StructureTypes.register();
        StructurePieceTypes.register();
    }

    public static class ConfiguredFeatures {
        public static final ResourceKey<ConfiguredFeature<?, ?>> ROOTWOOD = registerKey("rootwood");
        public static final ResourceKey<ConfiguredFeature<?, ?>> UPSIDE_DOWN_ROOTWOOD = registerKey("upside_down_rootwood");
        public static final ResourceKey<ConfiguredFeature<?, ?>> YELLOW_AZALEA_TREE = registerKey("yellow_azalea_tree");
        public static final ResourceKey<ConfiguredFeature<?, ?>> WHITE_AZALEA_TREE = registerKey("white_azalea_tree");

        public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
            return ResourceKey.create(Registries.CONFIGURED_FEATURE, Subterrous.id(name));
        }
    }

    public static class PlacedFeatures {
        public static final ResourceKey<PlacedFeature> UPSIDE_DOWN_ROOTWOOD = registerKey("upside_down_rootwood");
        public static final ResourceKey<PlacedFeature> ROOTWOOD = registerKey("rootwood");
        public static final ResourceKey<PlacedFeature> DISK_MARL = registerKey("disk_marl");
        public static final ResourceKey<PlacedFeature> DISK_OCEAN_MARL = registerKey("disk_ocean_marl");
        public static final ResourceKey<PlacedFeature> ORE_MARL = registerKey("ore_marl");
        public static final ResourceKey<PlacedFeature> ORE_GREEN_MARLSTONE = registerKey("ore_green_marlstone");
        public static final ResourceKey<PlacedFeature> CITRINE_GEODE = registerKey("citrine_geode");
        public static final ResourceKey<PlacedFeature> AMETRINE_GEODE = registerKey("ametrine_geode");
        public static final ResourceKey<PlacedFeature> PATCH_CONFERVA = registerKey("patch_conferva");
        public static final ResourceKey<PlacedFeature> AZALEAS = registerKey("azaleas");
        public static final ResourceKey<PlacedFeature> AZALEA_LILIES = registerKey("azalea_lilies");
        public static final ResourceKey<PlacedFeature> GLIMMERING_ROSEBUD = registerKey("glimmering_rosebud");
        public static final ResourceKey<PlacedFeature> OCHRE_LICHEN_GROWTH = registerKey("ochre_lichen_growth");
        public static final ResourceKey<PlacedFeature> RUFOUS_LICHEN_GROWTH = registerKey("rufous_lichen_growth");
        public static final ResourceKey<PlacedFeature> VERDANT_LICHEN_GROWTH = registerKey("verdant_lichen_growth");
        public static final ResourceKey<PlacedFeature> BICE_LICHEN_GROWTH = registerKey("bice_lichen_growth");
        public static final ResourceKey<PlacedFeature> GLOW_LICHEN_GROWTH = registerKey("glow_lichen_growth");
        public static final ResourceKey<PlacedFeature> ORE_WOLFRAM = registerKey("ore_wolfram");
        public static final ResourceKey<PlacedFeature> ORE_WOLFRAM_BURIED = registerKey("ore_wolfram_buried");
        public static final ResourceKey<PlacedFeature> ORE_WOLFRAM_LARGE = registerKey("ore_wolfram_large");
        public static final ResourceKey<PlacedFeature> ORE_WOLFRAM_MEDIUM = registerKey("ore_wolfram_medium");
        public static final ResourceKey<PlacedFeature> ORE_DACITE = registerKey("ore_dacite");
        public static final ResourceKey<PlacedFeature> ORE_SHALE = registerKey("ore_shale");
        public static final ResourceKey<PlacedFeature> ORE_ARKOSE_STRATA = registerKey("ore_arkose_strata");
        public static final ResourceKey<PlacedFeature> ORE_GABBRO = registerKey("ore_gabbro");
        public static final ResourceKey<PlacedFeature> SHORE_SHALE = registerKey("shore_shale");
        public static final ResourceKey<PlacedFeature> PEAKS_MARLSTONE = registerKey("peaks_marlstone");
        public static final ResourceKey<PlacedFeature> PATCH_HANGING_ROOTS = registerKey("patch_hanging_roots");
        public static final ResourceKey<PlacedFeature> LAKE_ROOTWOOD_UPPER = registerKey("lake_rootwood_upper");
        public static final ResourceKey<PlacedFeature> LAKE_ROOTWOOD_LOWER = registerKey("lake_rootwood_lower");
        public static final ResourceKey<PlacedFeature> LAKE_ROOTWOOD_UPPER_EXPOSED = registerKey("lake_rootwood_upper_exposed");
        public static final ResourceKey<PlacedFeature> LAKE_ROOTWOOD_LOWER_EXPOSED = registerKey("lake_rootwood_lower_exposed");
        public static final ResourceKey<PlacedFeature> PATCH_BROWN_MUSHROOM_ROOTWOOD = registerKey("patch_brown_mushroom_rootwood");
        public static final ResourceKey<PlacedFeature> PATCH_RED_MUSHROOM_ROOTWOOD = registerKey("patch_red_mushroom_rootwood");
        public static final ResourceKey<PlacedFeature> ROOTWOOD_THICKET_HUGE_MUSHROOMS = registerKey("rootwood_thicket_huge_mushrooms");
        public static final ResourceKey<PlacedFeature> REDSTONE_CAVES_VEGETATION = registerKey("redstone_caves_vegetation");
        public static final ResourceKey<PlacedFeature> REDSTONE_CAVES_VEGETATION_CEILING = registerKey("redstone_caves_vegetation_ceiling");
        public static final ResourceKey<PlacedFeature> REDSTONE_CRYSTAL = registerKey("redstone_crystal");
        public static final ResourceKey<PlacedFeature> SMALL_REDSTONE_CRYSTALS = registerKey("small_redstone_crystals");
        public static final ResourceKey<PlacedFeature> REDSTONE_CRYSTAL_CEILING = registerKey("redstone_crystal_ceiling");
        public static final ResourceKey<PlacedFeature> SMALL_REDSTONE_CRYSTALS_CEILING = registerKey("small_redstone_crystals_ceiling");
        public static final ResourceKey<PlacedFeature> THICKET_ROOTWOOD = registerKey("thicket_rootwood");
        public static final ResourceKey<PlacedFeature> THICKET_UPSIDE_DOWN_ROOTWOOD = registerKey("thicket_upside_down_rootwood");
        public static final ResourceKey<PlacedFeature> ORE_THICKET_DIRT = registerKey("ore_thicket_dirt");

        public static ResourceKey<PlacedFeature> registerKey(String name) {
            return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, name));
        }
    }

    public static class SaplingGenerators  {
        public static final TreeGrower ROOTWOOD = new TreeGrower("rootwood", 0f,
                Optional.empty(),
                Optional.empty(),
                Optional.of(ConfiguredFeatures.ROOTWOOD),
                Optional.empty(),
                Optional.empty(),
                Optional.empty());
        public static final TreeGrower UPSIDE_DOWN_ROOTWOOD = new TreeGrower("upside_down_rootwood", 0f,
                Optional.empty(),
                Optional.empty(),
                Optional.of(ConfiguredFeatures.UPSIDE_DOWN_ROOTWOOD),
                Optional.empty(),
                Optional.empty(),
                Optional.empty());
        public static final TreeGrower YELLOW_AZALEA = new TreeGrower("yellow_azalea", 0f,
                Optional.empty(),
                Optional.empty(),
                Optional.of(ConfiguredFeatures.YELLOW_AZALEA_TREE),
                Optional.empty(),
                Optional.empty(),
                Optional.empty());
        public static final TreeGrower WHITE_AZALEA = new TreeGrower("white_azalea", 0f,
                Optional.empty(),
                Optional.empty(),
                Optional.of(ConfiguredFeatures.WHITE_AZALEA_TREE),
                Optional.empty(),
                Optional.empty(),
                Optional.empty());
    }

    public static class Features {
        public static final Supplier<Feature<NoiseBasedFeatureConfig>> NOISED_BASED_SELECTOR = register("noise_based_selector", () -> new NoiseBasedSelectorFeature(NoiseBasedFeatureConfig.CODEC));
        public static final Supplier<Feature<RootwoodFeatureConfig>> UPSIDE_DOWN_ROOTWOOD = register("upside_down_rootwood", () -> new UpsideDownRootwoodFeature(RootwoodFeatureConfig.CODEC));
        public static final Supplier<Feature<RootwoodFeatureConfig>> ROOTWOOD = register("rootwood", () -> new RootwoodFeature(RootwoodFeatureConfig.CODEC));
        public static final Supplier<Feature<RedstoneCrystalFeatureConfig>> REDSTONE_CRYSTAL = register("redstone_crystal", () -> new RedstoneCrystalFeature(RedstoneCrystalFeatureConfig.CODEC));
        public static final Supplier<Feature<SmallRedstoneCrystalsFeatureConfig>> SMALL_REDSTONE_CRYSTALS = register("small_redstone_crystals", () -> new SmallRedstoneCrystalsFeature(SmallRedstoneCrystalsFeatureConfig.CODEC));
        public static final Supplier<Feature<CrustPatchFeatureConfig>> CRUST_PATCH = register("crust_patch", () -> new CrustPatchFeature(CrustPatchFeatureConfig.CODEC));
        public static final Supplier<Feature<LichenGrowthFeatureConfig>> LICHEN_GROWTH = register("lichen_growth", () -> new LichenGrowthFeature(LichenGrowthFeatureConfig.CODEC));
        public static final Supplier<Feature<LayeredOreConfiguration>> LAYERED_ORE = register("layered_ore", () -> new LayeredOreFeature(LayeredOreConfiguration.CODEC));
        public static final Supplier<Feature<StrataOreConfiguration>> STRATA_ORE = register("strata_ore", () -> new StrataOreFeature(StrataOreConfiguration.CODEC));
        public static final Supplier<Feature<MixedLakeFeature.Configuration>> MIXED_LAKE = register("mixed_lake", () -> new MixedLakeFeature(MixedLakeFeature.Configuration.CODEC));
        //        public static final Feature<OreCavityFeatureConfig> ORE_CAVITY = register("ore_cavity", new OreCavityFeature(OreCavityFeatureConfig.CODEC));
        public static final Supplier<Feature<HugeMushroomFeatureConfiguration>> HUGE_BROWN_MUSHROOM_ROOTWOOD = register("huge_brown_mushroom_rootwood", () -> new STHugeBrownMushroomFeature(HugeMushroomFeatureConfiguration.CODEC));
        public static final Supplier<Feature<HugeMushroomFeatureConfiguration>> HUGE_RED_MUSHROOM_ROOTWOOD = register("huge_red_mushroom_rootwood", () -> new STHugeRedMushroomFeature(HugeMushroomFeatureConfiguration.CODEC));

        @SuppressWarnings("unchecked")
        private static <C extends FeatureConfiguration, T extends Feature<C>> Supplier<T> register(String name, Supplier<T> feature) {
            return NLServices.REGISTRY.register(Subterrous.MOD_ID, name, (Registry<T>) BuiltInRegistries.FEATURE, feature);
        }
        public static void register() {
        }
    }

    public static final ResourceKey<Structure> ROOTWOOD_CAVE_DWELLING_KEY = ResourceKey.create(Registries.STRUCTURE, Subterrous.id("cave_dwelling_rootwood"));

    public static class StructureTypes {
        public static final Supplier<StructureType<CaveDwellingStructure>> CAVE_DWELLING = register("cave_dwelling", CaveDwellingStructure.CODEC);
        public static final Supplier<StructureType<STMineshaftStructure>> ST_MINESHAFT = register("st_mineshaft", STMineshaftStructure.CODEC);

        private static <S extends Structure> Supplier<StructureType<S>> register(String name, MapCodec<S> codec) {
            return NLServices.REGISTRY.registerStructureType(Subterrous.MOD_ID, name, () -> codec);
        }
        public static void register() {

        }
    }

    public static class StructurePieceTypes {
        public static final Supplier<StructurePieceType> CAVE_DWELLING = setTemplatePieceId("CD", () -> CaveDwellingPiece::new);

        private static <T extends StructurePieceType> Supplier<T> register(String id, Supplier<T> type) {
            return NLServices.REGISTRY.registerStructurePiece(Subterrous.MOD_ID, "subterrous_" + id.toLowerCase(Locale.ROOT), type);
        }

        private static <T extends StructurePieceType> Supplier<T> setTemplatePieceId(String pieceId, Supplier<StructureTemplateType> templateType) {
            return (Supplier<T>) register(pieceId, templateType);
        }
        public static void register() {

        }

        public interface StructureTemplateType extends StructurePieceType {
            StructurePiece load(StructureTemplateManager var1, CompoundTag var2);

            default StructurePiece load(StructurePieceSerializationContext context, CompoundTag tag) {
                return this.load(context.structureTemplateManager(), tag);
            }
        }
    }
}
