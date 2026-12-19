package net.hecco.subterrous;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.block.RedstoneNodeBlock;
import net.hecco.subterrous.definition.block.entity.renderer.LedgerLecternRenderer;
import net.hecco.subterrous.definition.block.entity.renderer.LucentGlassRenderer;
import net.hecco.subterrous.definition.block.entity.renderer.MiasmerHeadBlockRenderer;
import net.hecco.subterrous.definition.block.entity.renderer.model.LedgerModel;
import net.hecco.subterrous.definition.block.entity.renderer.model.MiasmerHeadBlockModel;
import net.hecco.subterrous.definition.client.particle.*;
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
import net.hecco.subterrous.registry.STClientMessages;
import net.hecco.subterrous.registry.STServerMessages;
import net.hecco.subterrous.registry.content.*;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.color.block.BlockColor;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.model.MinecartModel;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RedStoneWireBlock;
import oshi.util.tuples.Pair;

import java.awt.*;
import java.util.Objects;

@Environment(EnvType.CLIENT)
public class SubterrousFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        SubterrousClient.onInitializeClient();
        STServerMessages.registerC2SPackets();
        STClientMessages.registerS2CPackets();
        ParticleFactoryRegistry.getInstance().register(STParticles.REDSTONE_SPARK.get(), RedstoneSparkParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.REDSTONE_GLEAM.get(), RedstoneGleamParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.TINTED_REDSTONE_GLEAM.get(), TintedRedstoneGleamParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.SCULK_REDSTONE_GLEAM.get(), SculkRedstoneGleamParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.REDSTONE_AIR.get(), RedstoneAirParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.REDSTONE_PULSE.get(), RedstonePulseParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.AMETHYST_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.CITRINE_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.EMERALD_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.QUARTZ_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.LAPIS_CLADDING_EFFECT.get(), ToolCladdingParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.DIAMOND_GLEAM.get(), TorchGleamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.EMERALD_GLEAM.get(), TorchGleamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.LAPIS_GLEAM.get(), TorchGleamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.QUARTZ_GLEAM.get(), TorchGleamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.AMETHYST_GLEAM.get(), TorchGleamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.CITRINE_GLEAM.get(), TorchGleamParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.REDRIFT_FLECKS.get(), RedriftFlecksParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.REDRIFT_CLOUD.get(), RedriftCloudParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.BILLOWING_EFFECT.get(), BillowingEffectParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.CITRINE_ROSE_BLOOM.get(), CitrineBloomParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.CITRINE_GLOW.get(), CitrineGlowParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.CITRINE_GLIMMER.get(), GlimmerParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.SPARK_EXPLOSION.get(), HugeExplosionParticle.Provider::new);
        ParticleFactoryRegistry.getInstance().register(STParticles.SPARK_EXPLOSION_EMITTER.get(), new SparkExplosionSeedParticle.Provider(2, 5, 0));

        if (NLServices.PLATFORM.isModLoaded(STCompat.CAVERNS_AND_CHASMS_MOD_ID)) {
            ParticleFactoryRegistry.getInstance().register(CavernsAndChasmsIntegration.SPINEL_GLEAM.get(), TorchGleamParticle.Provider::new);
            ParticleFactoryRegistry.getInstance().register(CavernsAndChasmsIntegration.TURQUOISE_GLEAM.get(), TorchGleamParticle.Provider::new);
            ParticleFactoryRegistry.getInstance().register(CavernsAndChasmsIntegration.ZIRCONIA_GLEAM.get(), TorchGleamParticle.Provider::new);
        }

        //ENTITIES
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.ERYTHMITE, ErythmiteModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.ERYTHMITE_BABY, ErythmiteBabyModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.ERYTHMITE_ANTENNAE, ErythmiteModel::getTexturedModelData);
        EntityRendererRegistry.register(STEntities.ERYTHMITE.get(), ErythmiteRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(STModelLayers.MIASMER, MiasmerModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.DNT_MINECART, MinecartModel::createBodyLayer);
        EntityRendererRegistry.register(STEntities.MIASMER.get(), MiasmerRenderer::new);

//        EntityModelLayerRegistry.registerModelLayer(STModelLayers.CITRINE_GOLEM, CitrineGolemModel::createBodyLayer);
//        EntityRendererRegistry.register(STEntities.CITRINE_GOLEM.get(), CitrineGolemRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(STModelLayers.SPARKSLIME, SparkslimeModel::getTexturedModelData);
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.SPARKSLIME_OUTER, SparkslimeModel::getTexturedModelData);
        EntityRendererRegistry.register(STEntities.SPARKSLIME.get(), SparkslimeRenderer::new);

        EntityRendererRegistry.register(STEntities.LARGE_EFFECT_CLOUD.get(), NoopRenderer::new);
        EntityRendererRegistry.register(STEntities.REDRIFT_CLOUD.get(), NoopRenderer::new);

        BlockEntityRenderers.register(STBlockEntities.MIASMER_HEAD.get(), MiasmerHeadBlockRenderer::new);
        BlockEntityRenderers.register(STBlockEntities.LEDGER_LECTERN.get(), LedgerLecternRenderer::new);
//        BlockEntityRenderers.register(STBlockEntities.SKULL.get(), STSkullBlockRenderer::new);
        if (Services.CONFIG.getBoolConfigValue("lucentGlassGlowRendering")) {
            BlockEntityRenderers.register(STBlockEntities.LUCENT_GLASS.get(), LucentGlassRenderer::new);
        }
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.MIASMER_HEAD, MiasmerHeadBlockModel::createEyesLayer);
        EntityModelLayerRegistry.registerModelLayer(STModelLayers.LEDGER, LedgerModel::createBodyLayer);

        EntityRendererRegistry.register(STEntities.THROWING_PICK.get(), ThrowingPickRenderer::new);
        EntityRendererRegistry.register(STEntities.SPARKGEL_ARROW.get(), SparkgelArrowRenderer::new);
        EntityRendererRegistry.register(STEntities.BULWARK.get(), NoopRenderer::new);
        EntityRendererRegistry.register(STEntities.DNT.get(), DntRenderer::new);
        EntityRendererRegistry.register(STEntities.DNT_MINECART.get(), DNTMinecartRenderer::new);
//        EntityRendererRegistry.register(STEntities.WOLFRAM_BOLT.get(), WolframBoltRenderer::new);

        for (Pair<ItemColor, ItemLike> pair : SubterrousClient.itemColors) {
            ColorProviderRegistry.ITEM.register(pair.getA(), pair.getB());
        }

        ColorProviderRegistry.BLOCK.register((blockState, blockAndTintGetter, blockPos, i) -> RedStoneWireBlock.getColorForPower(blockState.getValue(RedstoneNodeBlock.POWER)), STBlocks.REDSTONE_NODE.get());

        ItemProperties.register(STItems.CITRINE_SPECTACLES.get(), ResourceLocation.parse("depleted"),
                (stack, client, living, seed) -> CitrineSpectaclesItem.isDepleted(stack) ? 1.0F : 0.0F);

        ColorProviderRegistry.ITEM.register(((p_329703_, p_329704_) -> p_329704_ > 0 ? -1 : FastColor.ARGB32.opaque(p_329703_.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).getColor())), STItems.BILLOWING_POTION.get());

        ColorProviderRegistry.ITEM.register(((stack, tintIndex) -> {
            if (tintIndex == 0 && !TransponderCompassItem.isWoke(stack)) return TransponderCompassItem.calculateDisplayColor(stack);
            return FastColor.ARGB32.opaque(0xFFFFFF);
        }), STItems.TRANSPONDER_COMPASS.get());
    }
}