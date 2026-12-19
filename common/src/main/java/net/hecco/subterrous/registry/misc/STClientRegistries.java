package net.hecco.subterrous.registry.misc;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.hecco.nexuslib.lib.itemModels.NLItemModelOverrideRegistry;
import net.hecco.nexuslib.lib.itemModels.NLModelLoadingRegistry;
import net.hecco.nexuslib.lib.postProcessShaderRegistry.NLPostProcessShaderRegistry;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.definition.item.CitrineSpectaclesItem;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.Util;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;

import java.util.Arrays;
import java.util.function.Function;

import static net.minecraft.client.renderer.RenderStateShard.LIGHTMAP;

public class STClientRegistries {

    public static void register() {
        PostProcessEffects.registerPostProcessEffects();
    }

    public static class PostProcessEffects {
        public static void registerPostProcessEffects() {
            NLPostProcessShaderRegistry.add(
                    (entity) -> entity instanceof Miasmer
                            || (!NLServices.PLATFORM.isModLoaded("supplementaries") && entity instanceof Player player && player.getInventory().getArmor(3).is(STBlocks.MIASMER_HEAD.get().asItem()))
                    ,
                    ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID,
                            "shaders/post/miasmer.json"), (player) -> true
            );
            NLPostProcessShaderRegistry.add(
                    (entity) -> entity instanceof Erythmite && Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON,
                    Subterrous.id("shaders/post/erythmite.json"),
                    (player) -> true
            );
            NLPostProcessShaderRegistry.add(
                    (entity) -> entity instanceof LivingEntity entity1 && entity1.getType().is(EntityTypeTags.UNDEAD) && !(NLServices.PLATFORM.isModLoaded("supplementaries")),
                    Subterrous.id("shaders/post/blighted.json"),
                    (player) -> true
            );
            NLPostProcessShaderRegistry.add(
                    CitrineSpectaclesItem::canLookThrough,
                    Subterrous.id("shaders/post/sun_glasses.json"),
                    Player::isSpectator
            );
        }
    }

    public static class ItemModels {
        public static void register() {
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("pink_azalea_crown_head")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("yellow_azalea_crown_head")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("white_azalea_crown_head")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("crossbow_sparkgel_arrow")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("citrine_spectacles_head_frame")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("citrine_spectacles_head_lenses")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("citrine_spectacles_head_lenses_depleted")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("dealmaker_head_frame")));
            NLModelLoadingRegistry.add(ModelResourceLocation.inventory(Subterrous.id("dealmaker_head_lenses")));
            for (DyeColor color : Arrays.stream(DyeColor.values()).limit(16).toList()) {
                NLModelLoadingRegistry.add(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(BuiltInRegistries.ITEM.getKey(STItems.LEDGERS.get(color).get()).getNamespace(), color.getName() + "_ledger_powered")));
                NLItemModelOverrideRegistry.add(((stack, itemDisplayContext, leftHand) -> {
                    if (stack.is(STItems.LEDGERS.get(color).get()) && Boolean.TRUE.equals(stack.get(STComponents.PINGING.get()))) {
                        return Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(BuiltInRegistries.ITEM.getKey(STItems.LEDGERS.get(color).get()).getNamespace(), color.getName() + "_ledger_powered")));
                    }
                    return null;
                }));
            }

            NLItemModelOverrideRegistry.add(((stack, itemDisplayContext, leftHand) -> {
                if (stack.is(STItems.PINK_AZALEA_CROWN.get()) && itemDisplayContext == ItemDisplayContext.HEAD) {
                    return Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("pink_azalea_crown_head")));
                }
                return null;
            }));
            NLItemModelOverrideRegistry.add(((stack, itemDisplayContext, leftHand) -> {
                if (stack.is(STItems.YELLOW_AZALEA_CROWN.get()) && itemDisplayContext == ItemDisplayContext.HEAD) {
                    return Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("yellow_azalea_crown_head")));
                }
                return null;
            }));
            NLItemModelOverrideRegistry.add(((stack, itemDisplayContext, leftHand) -> {
                if (stack.is(STItems.WHITE_AZALEA_CROWN.get()) && itemDisplayContext == ItemDisplayContext.HEAD) {
                    return Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("white_azalea_crown_head")));
                }
                return null;
            }));
            NLItemModelOverrideRegistry.add(((stack, itemDisplayContext, leftHand) -> {
                if (stack.is(Items.CROSSBOW) && stack.get(DataComponents.CHARGED_PROJECTILES) != null && stack.get(DataComponents.CHARGED_PROJECTILES).contains(STItems.SPARKGEL_ARROW.get())) {
                    return Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("crossbow_sparkgel_arrow")));
                }
                return null;
            }));
        }
    }

    public static class RenderTypes {
        public static final Function<ResourceLocation, RenderType> LUCENT = Util.memoize((p_286155_) -> RenderType.create(
                "lucent",
                DefaultVertexFormat.BLOCK,
                VertexFormat.Mode.QUADS,
                786432,
                true,
                true,
                RenderType.CompositeState.builder()
                        .setShaderState(RenderStateShard.RENDERTYPE_TRANSLUCENT_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(p_286155_, false, false))
                        .setTransparencyState(new RenderStateShard.TransparencyStateShard(
                                "subterrous_lucent_transparency", () -> {
                            RenderSystem.depthMask(false);
                            RenderSystem.enableBlend();
                            RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.DST_COLOR, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.DST_ALPHA, GlStateManager.DestFactor.ONE);
                        }, () -> {
                            RenderSystem.defaultBlendFunc();
                            RenderSystem.disableBlend();
                            RenderSystem.depthMask(true);
                        }))
                        .setLightmapState(LIGHTMAP)
                        .setOutputState(RenderStateShard.TRANSLUCENT_TARGET)
                        .setDepthTestState(RenderStateShard.LEQUAL_DEPTH_TEST)
                        .createCompositeState(true)
        ));
    }
}
