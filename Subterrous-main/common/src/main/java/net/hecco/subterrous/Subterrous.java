package net.hecco.subterrous;

import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.NLCompatAPI;
import net.hecco.nexuslib.lib.featureReplacementRegistry.NLFeatureReplacementRegistry;
import net.hecco.nexuslib.lib.paletteTemplateMatrixSpriteSource.PTMEvents;
import net.hecco.nexuslib.lib.selectedItemNametagRegistry.NLSelectedItemNametagRegistry;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.config.enums.StopwatchDisplayMode;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.mixin.misc.BlockEntityAccessor;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.*;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.BountifulFaresIntegration;
import net.hecco.subterrous.registry.integration.mods.FarmersDelightIntegration;
import net.hecco.subterrous.registry.misc.*;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public class Subterrous {

    public static final String MOD_ID = "subterrous";
    public static final String MOD_NAME = "Subterrous";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public static final CompatManager COMPAT_MANAGER = NLCompatAPI.createCompatManager(MOD_ID);

    public static void init() {
        STSounds.register();
        STBlocks.register();
        STArmorMaterials.register();
        STAttributes.register();
        STComponents.register();
        STItems.register();
        STEffects.register();
        STGenerationRegistries.register();
        STEntityRegistries.register();
        STDataRegistries.register();
        STBlockItemRegistries.register();
        STClientRegistries.register();
        STItemGroups.register();
        STBlockEntities.register();
        STParticles.register();
        STEntities.register();
        STRecipes.register();
        STCompat.register();
    }

    public static void commonSetup() {
        STItemGroups.registerVanilla();
        STBlockItemRegistries.ToolActions.register();
        STBlockItemRegistries.DispenserActions.register();
        STBlockItemRegistries.Flammables.register();
        STBiomes.registerBiomePlacement();
        STBlockItemRegistries.FluidInteractions.register();
        STBlockItemRegistries.DripstoneConversions.register();
        Set<Block> signs = new HashSet<>(((BlockEntityAccessor) BlockEntityType.SIGN).getValidBlocks());
        signs.add(STBlocks.ROOTWOOD_SIGN.get());
        signs.add(STBlocks.ROOTWOOD_WALL_SIGN.get());
        signs.add(STBlocks.VIRID_SIGN.get());
        signs.add(STBlocks.VIRID_WALL_SIGN.get());
        ((BlockEntityAccessor) BlockEntityType.SIGN).setValidBlocks(signs);

        Set<Block> hangingSigns = new HashSet<>(((BlockEntityAccessor) BlockEntityType.HANGING_SIGN).getValidBlocks());
        hangingSigns.add(STBlocks.ROOTWOOD_HANGING_SIGN.get());
        hangingSigns.add(STBlocks.ROOTWOOD_WALL_HANGING_SIGN.get());
        hangingSigns.add(STBlocks.VIRID_HANGING_SIGN.get());
        hangingSigns.add(STBlocks.VIRID_WALL_HANGING_SIGN.get());
        ((BlockEntityAccessor) BlockEntityType.HANGING_SIGN).setValidBlocks(hangingSigns);

        PTMEvents.registerOnTemplateDiscoveryEvent((id, resourceLocation, json) -> {
            if (id.equals(Subterrous.id("tool_cladding"))) {
                CladdingMaterials.TEMPLATE_TEXTURE_TO_TOOL.put(resourceLocation, json.get("tool"));
            }
        });
        PTMEvents.registerPaletteDiscoveryCondition((id, providerLocation, resourceLocation, json) -> {
            if (id.equals(Subterrous.id("tool_cladding"))) {
                return NLServices.PLATFORM.isModLoaded(providerLocation.getNamespace());
            }
            return true;
        });
        PTMEvents.registerTemplateDiscoveryCondition((id, providerLocation, resourceLocation, json) -> {
            if (id.equals(Subterrous.id("tool_cladding"))) {
                return NLServices.PLATFORM.isModLoaded(providerLocation.getNamespace());
            }
            return true;
        });

        NLSelectedItemNametagRegistry.register(STItems.TRANSPONDER_COMPASS.get(), new NLSelectedItemNametagRegistry.CustomItemNametag((stack, name) -> {
            List<Component> components = new ArrayList<>();
            components.add(name);
            if (stack.has(STComponents.TRANSPONDER_FREQUENCY.get())) {
                if (stack.has(STComponents.LINKED_COMPASS_INFO.get())) {
                    Component info = stack.getComponents().getOrDefault(STComponents.LINKED_COMPASS_INFO.get(), Component.empty());
                    if (!info.equals(Component.empty())) {
                        components.add(Component.literal("-> ").append(info.copy()).append("   ").withStyle(ChatFormatting.GRAY));
                    }
                } else if (stack.has(STComponents.LINKED_ENTITY_INFO.get())) {
                    Component info = stack.getComponents().getOrDefault(STComponents.LINKED_ENTITY_INFO.get(), Component.empty());
                    if (!info.equals(Component.empty())) {
                        components.add(Component.literal("-> ").append(info.copy()).append("   ").withStyle(ChatFormatting.GRAY));
                    }
                } else {
                    components.add(Component.translatable("tooltip.subterrous.transponder_compass.linked").withStyle(ChatFormatting.GRAY));
                }
            }
            return components;
        }, (stack, name) -> false));

        NLSelectedItemNametagRegistry.register(STItems.STOPWATCH.get(), new NLSelectedItemNametagRegistry.CustomItemNametag((stack, name) -> {
            List<Component> components = new ArrayList<>();
            components.add(name);
            Optional<Long> startTime = Optional.ofNullable(stack.get(STComponents.START_TIME.get()));
            Optional<Long> finishTime = Optional.ofNullable(stack.get(STComponents.FINISH_TIME.get()));
            if (startTime.isPresent()) {
                if (finishTime.isPresent()) {
                    if (Services.CONFIG.getEnumConfigValue("stopwatchTimeDisplayMode") == StopwatchDisplayMode.SECONDS) {
                        components.add(Component.translatable("tooltip.subterrous.stopwatch.seconds", String.valueOf((finishTime.get() - startTime.get())/20f)).withStyle(ChatFormatting.GRAY));
                    } else {
                        components.add(Component.translatable("tooltip.subterrous.stopwatch.ticks", String.valueOf(finishTime.get() - startTime.get())).withStyle(ChatFormatting.GRAY));
                    }                } else {
                    components.add(Component.translatable("tooltip.subterrous.stopwatch.ticking").withStyle(ChatFormatting.GRAY));

                }
            }
            return components;
        }, (stack, name) -> {
            Optional<Long> startTime = Optional.ofNullable(stack.get(STComponents.START_TIME.get()));
            return startTime.isPresent();
        }));

        NLFeatureReplacementRegistry.registerConfiguredFeatureReplacement(
                ResourceLocation.withDefaultNamespace("azalea_tree"),
                () -> Services.CONFIG.getBoolConfigValue("viridWoodAzaleaTrees"),
                Subterrous.id("azalea_tree")
        );
        NLFeatureReplacementRegistry.registerConfiguredFeatureReplacement(
                ResourceLocation.withDefaultNamespace("ore_gravel"),
                () -> Services.CONFIG.getBoolConfigValue("grusReplacesDeepslateGravel"),
                Subterrous.id("ore_gravel")
        );
        NLFeatureReplacementRegistry.registerPlacedFeatureReplacement(
                ResourceLocation.withDefaultNamespace("glow_lichen"),
                () -> Services.CONFIG.getBoolConfigValue("removeSmallGlowLichenGrowths"),
                Subterrous.id("glow_lichen_growth_small")
        );
        NLFeatureReplacementRegistry.registerPlacedFeatureReplacement(
                ResourceLocation.withDefaultNamespace("lush_caves_vegetation"),
                () -> Services.CONFIG.getBoolConfigValue("overhauledLushCavesVegetation"),
                Subterrous.id("lush_caves_vegetation")
        );
        NLFeatureReplacementRegistry.registerConfiguredFeatureReplacement(
                ResourceLocation.withDefaultNamespace("moss_patch_bonemeal"),
                () -> Services.CONFIG.getBoolConfigValue("overhauledLushCavesVegetation") && !Services.CONFIG.getBoolConfigValue("whiteYellowAzaleasCanGenerate"),
                Subterrous.id("moss_patch_flowering_bonemeal")
        );
        NLFeatureReplacementRegistry.registerConfiguredFeatureReplacement(
                ResourceLocation.withDefaultNamespace("moss_patch_bonemeal"),
                () -> Services.CONFIG.getBoolConfigValue("overhauledLushCavesVegetation") && Services.CONFIG.getBoolConfigValue("whiteYellowAzaleasCanGenerate"),
                Subterrous.id("moss_patch_flowering_all_colors_bonemeal")
        );
        NLFeatureReplacementRegistry.registerPlacedFeatureReplacement(
                Subterrous.id("azalea_yellow"),
                () -> !Services.CONFIG.getBoolConfigValue("whiteYellowAzaleasCanGenerate"),
                Subterrous.id("azalea_pink")
        );
        NLFeatureReplacementRegistry.registerPlacedFeatureReplacement(
                Subterrous.id("azalea_white"),
                () -> !Services.CONFIG.getBoolConfigValue("whiteYellowAzaleasCanGenerate"),
                Subterrous.id("azalea_pink")
        );
        NLFeatureReplacementRegistry.registerPlacedFeatureReplacement(
                Subterrous.id("azalea_lilies_yellow"),
                () -> !Services.CONFIG.getBoolConfigValue("whiteYellowAzaleasCanGenerate"),
                Subterrous.id("azalea_lilies_pink")
        );
        NLFeatureReplacementRegistry.registerPlacedFeatureReplacement(
                Subterrous.id("azalea_lilies_white"),
                () -> !Services.CONFIG.getBoolConfigValue("whiteYellowAzaleasCanGenerate"),
                Subterrous.id("azalea_lilies_pink")
        );

    }

    //throwing pih - yirmiri
    //i am pih, throw my pick - heccoB
    //sparkmite
    //STRegistries is lowk the most disgusting thing ive ever seen
}