package net.hecco.subterrous;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.block.RedstoneNodeBlock;
import net.hecco.subterrous.definition.block.entity.renderer.LedgerLecternRenderer;
import net.hecco.subterrous.definition.block.entity.renderer.LucentGlassRenderer;
import net.hecco.subterrous.definition.block.entity.renderer.MiasmerHeadBlockRenderer;
import net.hecco.subterrous.definition.block.entity.renderer.model.LedgerModel;
import net.hecco.subterrous.definition.block.entity.renderer.model.MiasmerHeadBlockModel;
import net.hecco.subterrous.definition.client.particle.*;
import net.hecco.subterrous.definition.entity.citrine_golem.render.CitrineGolemModel;
import net.hecco.subterrous.definition.entity.dnt.minecart.DNTMinecartRenderer;
import net.hecco.subterrous.definition.entity.erythmite.render.ErythmiteBabyModel;
import net.hecco.subterrous.definition.entity.erythmite.render.ErythmiteModel;
import net.hecco.subterrous.definition.entity.erythmite.render.ErythmiteRenderer;
import net.hecco.subterrous.definition.entity.miasmer.MiasmerModel;
import net.hecco.subterrous.definition.entity.miasmer.MiasmerRenderer;
import net.hecco.subterrous.definition.entity.dnt.DntRenderer;
import net.hecco.subterrous.definition.entity.sparkgel_arrow.SparkgelArrowRenderer;
import net.hecco.subterrous.definition.entity.sparkslime.SparkslimeModel;
import net.hecco.subterrous.definition.entity.sparkslime.SparkslimeRenderer;
import net.hecco.subterrous.definition.entity.throwing_pick.ThrowingPickRenderer;
import net.hecco.subterrous.definition.item.CitrineSpectaclesItem;
import net.hecco.subterrous.definition.item.TransponderCompassItem;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.*;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.model.MinecartModel;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import oshi.util.tuples.Pair;

@EventBusSubscriber(modid = Subterrous.MOD_ID, value = Dist.CLIENT)
public class NeoForgeClientEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ModContainer container = SubterrousNeoforge.modContainer;
        if (container != null) {
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        }

        event.enqueueWork(() -> ItemProperties.register(STItems.CITRINE_SPECTACLES.get(), ResourceLocation.parse("depleted"),
                (stack, client, living, seed) -> CitrineSpectaclesItem.isDepleted(stack) ? 1.0F : 0.0F));
    }

    @SubscribeEvent
    public static void onRegisterParticles(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(STParticles.REDSTONE_SPARK.get(), RedstoneSparkParticle.Factory::new);
        event.registerSpriteSet(STParticles.REDSTONE_GLEAM.get(), RedstoneGleamParticle.Factory::new);
        event.registerSpriteSet(STParticles.TINTED_REDSTONE_GLEAM.get(), TintedRedstoneGleamParticle.Factory::new);
        event.registerSpriteSet(STParticles.SCULK_REDSTONE_GLEAM.get(), SculkRedstoneGleamParticle.Factory::new);
        event.registerSpriteSet(STParticles.REDSTONE_AIR.get(), RedstoneAirParticle.Factory::new);
        event.registerSpriteSet(STParticles.REDSTONE_PULSE.get(), RedstonePulseParticle.Factory::new);
        event.registerSpriteSet(STParticles.AMETHYST_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        event.registerSpriteSet(STParticles.CITRINE_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        event.registerSpriteSet(STParticles.EMERALD_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        event.registerSpriteSet(STParticles.QUARTZ_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        event.registerSpriteSet(STParticles.LAPIS_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        event.registerSpriteSet(STParticles.DIAMOND_GLEAM.get(), TorchGleamParticle.Provider::new);
        event.registerSpriteSet(STParticles.EMERALD_GLEAM.get(), TorchGleamParticle.Provider::new);
        event.registerSpriteSet(STParticles.LAPIS_GLEAM.get(), TorchGleamParticle.Provider::new);
        event.registerSpriteSet(STParticles.QUARTZ_GLEAM.get(), TorchGleamParticle.Provider::new);
        event.registerSpriteSet(STParticles.AMETHYST_GLEAM.get(), TorchGleamParticle.Provider::new);
        event.registerSpriteSet(STParticles.CITRINE_GLEAM.get(), TorchGleamParticle.Provider::new);
        event.registerSpriteSet(STParticles.CITRINE_ROSE_BLOOM.get(), CitrineBloomParticle.Provider::new);
        event.registerSpriteSet(STParticles.CITRINE_GLOW.get(), CitrineGlowParticle.Provider::new);
        event.registerSpriteSet(STParticles.CITRINE_GLIMMER.get(), GlimmerParticle.Provider::new);
        event.registerSpriteSet(STParticles.REDRIFT_FLECKS.get(), RedriftFlecksParticle.Factory::new);
        event.registerSpriteSet(STParticles.REDRIFT_CLOUD.get(), RedriftCloudParticle.Factory::new);
        event.registerSpriteSet(STParticles.BILLOWING_EFFECT.get(), BillowingEffectParticle.Factory::new);
        event.registerSpriteSet(STParticles.SPARK_EXPLOSION.get(), HugeExplosionParticle.Provider::new);
        event.registerSpecial(STParticles.SPARK_EXPLOSION_EMITTER.get(), new SparkExplosionSeedParticle.Provider(2, 5, 0));

        if (NLServices.PLATFORM.isModLoaded(STCompat.CAVERNS_AND_CHASMS_MOD_ID)) {
            event.registerSpriteSet(CavernsAndChasmsIntegration.SPINEL_GLEAM.get(), TorchGleamParticle.Provider::new);
            event.registerSpriteSet(CavernsAndChasmsIntegration.ZIRCONIA_GLEAM.get(), TorchGleamParticle.Provider::new);
            event.registerSpriteSet(CavernsAndChasmsIntegration.TURQUOISE_GLEAM.get(), TorchGleamParticle.Provider::new);
        }
    }

    @SubscribeEvent
    public static void onDisplayTooltip(AddAttributeTooltipsEvent event) {
        ItemStack stack = event.getStack();
        ItemAttributeModifiers attb = stack.getAttributeModifiers();

//        for (ItemAttributeModifiers.Entry entry : attb.modifiers()) {
//            AttributeModifier modi = entry.modifier();
//            if (stack.is(STTags.ItemTags.WOLFRAM_TOOLS) && modi.is(ResourceLocation.withDefaultNamespace("base_attack_damage"))) {
//                if (stack.is(STTags.ItemTags.NEGATES_HEALTH)) {
//                    event.addTooltipLines(Component.literal(" ")
//                            .append(Component.translatable("tooltip.subterrous.health_negation").withStyle(ChatFormatting.GOLD)));
//
//                    if (stack.getItem() instanceof AxeItem) {
//                        event.addTooltipLines(Component.literal(" ")
//                                .append(Component.translatable("tooltip.subterrous.hardness_negation").withStyle(ChatFormatting.GOLD)));
//                    }
//                    break;
//                } else {
//                    event.addTooltipLines(Component.literal(" ")
//                            .append(Component.translatable("tooltip.subterrous.hardness_negation").withStyle(ChatFormatting.GOLD)));
//                    break;
//                }
//            }
//        }
    }

    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(STEntities.ERYTHMITE.get(), ErythmiteRenderer::new);
        event.registerEntityRenderer(STEntities.MIASMER.get(), MiasmerRenderer::new);
        event.registerEntityRenderer(STEntities.SPARKSLIME.get(), SparkslimeRenderer::new);
//        event.registerEntityRenderer(STEntities.CITRINE_GOLEM.get(), CitrineGolemRenderer::new);
        event.registerEntityRenderer(STEntities.LARGE_EFFECT_CLOUD.get(), NoopRenderer::new);
        event.registerEntityRenderer(STEntities.REDRIFT_CLOUD.get(), NoopRenderer::new);
        event.registerEntityRenderer(STEntities.THROWING_PICK.get(), ThrowingPickRenderer::new);
        event.registerEntityRenderer(STEntities.SPARKGEL_ARROW.get(), SparkgelArrowRenderer::new);
        event.registerEntityRenderer(STEntities.BULWARK.get(), NoopRenderer::new);
        event.registerEntityRenderer(STEntities.DNT.get(), DntRenderer::new);
        event.registerEntityRenderer(STEntities.DNT_MINECART.get(), DNTMinecartRenderer::new);
//        event.registerEntityRenderer(STEntities.WOLFRAM_BOLT.get(), WolframBoltRenderer::new);
        event.registerBlockEntityRenderer(STBlockEntities.MIASMER_HEAD.get(), MiasmerHeadBlockRenderer::new);
        event.registerBlockEntityRenderer(STBlockEntities.LEDGER_LECTERN.get(), LedgerLecternRenderer::new);
//        event.registerBlockEntityRenderer(STBlockEntities.SKULL.get(), STSkullBlockRenderer::new);
        if (Services.CONFIG.getBoolConfigValue("lucentGlassGlowRendering")) {
            event.registerBlockEntityRenderer(STBlockEntities.LUCENT_GLASS.get(), LucentGlassRenderer::new);
        }
    }

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(STModelLayers.ERYTHMITE, ErythmiteModel::getTexturedModelData);
        event.registerLayerDefinition(STModelLayers.ERYTHMITE_BABY, ErythmiteBabyModel::getTexturedModelData);
        event.registerLayerDefinition(STModelLayers.ERYTHMITE_ANTENNAE, ErythmiteModel::getTexturedModelData);
        event.registerLayerDefinition(STModelLayers.MIASMER, MiasmerModel::getTexturedModelData);
        event.registerLayerDefinition(STModelLayers.DNT_MINECART, MinecartModel::createBodyLayer);
        event.registerLayerDefinition(STModelLayers.SPARKSLIME, SparkslimeModel::getTexturedModelData);
        event.registerLayerDefinition(STModelLayers.SPARKSLIME_OUTER, SparkslimeModel::getTexturedModelData);
        event.registerLayerDefinition(STModelLayers.CITRINE_GOLEM, CitrineGolemModel::createBodyLayer);
        event.registerLayerDefinition(STModelLayers.MIASMER_HEAD, MiasmerHeadBlockModel::createEyesLayer);
        event.registerLayerDefinition(STModelLayers.LEDGER, LedgerModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onClientConnection(ClientPlayerNetworkEvent.LoggingIn event) {
        Minecraft.getInstance().gameRenderer.checkEntityPostEffect(event.getPlayer());
    }

    @SubscribeEvent
    public static void blockColorSetup(RegisterColorHandlersEvent.Block event) {
        event.register((blockState, blockAndTintGetter, blockPos, i) -> RedStoneWireBlock.getColorForPower(blockState.getValue(RedstoneNodeBlock.POWER)), STBlocks.REDSTONE_NODE.get());
    }

    @SubscribeEvent
    public static void itemColorSetup(RegisterColorHandlersEvent.Item event) {
        for (Pair<ItemColor, ItemLike> pair : SubterrousClient.itemColors) {
            event.register(pair.getA(), pair.getB());
        }

        event.register(((p_329703_, p_329704_) -> p_329704_ > 0 ? -1 : FastColor.ARGB32.opaque(p_329703_.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).getColor())), STItems.BILLOWING_POTION.get());

        event.register(((stack, tintIndex) -> {
            if (tintIndex == 0 && !(stack.get(DataComponents.CUSTOM_NAME) != null && stack.get(DataComponents.CUSTOM_NAME).getString().equalsIgnoreCase("trans compass"))) {
                return TransponderCompassItem.calculateDisplayColor(stack);
            }
            return FastColor.ARGB32.opaque(0xFFFFFF);
        }), STItems.TRANSPONDER_COMPASS.get());
    }
}
