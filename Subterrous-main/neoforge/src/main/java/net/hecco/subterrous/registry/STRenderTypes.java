package net.hecco.subterrous.registry;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

import java.util.function.Function;

import static net.minecraft.client.renderer.RenderStateShard.*;

public class STRenderTypes {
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

    public static Matrix4f savedProjectionMatrix = null;

    public static final RenderStateShard.LayeringStateShard headOffsetLayering() {
        return new RenderStateShard.LayeringStateShard("head_offset_layering", () -> {
            RenderSystem.polygonOffset(60.0F, -10.0F);
            RenderSystem.enablePolygonOffset();
        }, () -> {
            RenderSystem.polygonOffset(0.0F, 0.0F);
            RenderSystem.disablePolygonOffset();
        });
    }

    public static final Function<ResourceLocation, RenderType> ENTITY_CUTOUT_IGNORE_DEPTH = Util.memoize((p_286173_) -> RenderType.create(
            "entity_cutout_ignore_depth",
            DefaultVertexFormat.NEW_ENTITY,
            VertexFormat.Mode.QUADS,
            1536,
            true,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(RENDERTYPE_ENTITY_CUTOUT_SHADER)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setTextureState(new TextureStateShard(p_286173_, false, false))
                    .setTransparencyState(NO_TRANSPARENCY)
                    .setLightmapState(LIGHTMAP)
                    .setOverlayState(OVERLAY)
                    .setLayeringState(headOffsetLayering())
                    .createCompositeState(true)
    ));

    public static final RenderStateShard.LayeringStateShard headOffsetLayering2() {
        return new RenderStateShard.LayeringStateShard("head_offset_layering", () -> {
            RenderSystem.polygonOffset(-60.0F, -10.0F);
            RenderSystem.enablePolygonOffset();
        }, () -> {
            RenderSystem.polygonOffset(0.0F, 0.0F);
            RenderSystem.disablePolygonOffset();
        });
    }

    public static final Function<ResourceLocation, RenderType> ENTITY_CUTOUT_IGNORE_DEPTH2 = Util.memoize((p_286173_) -> RenderType.create(
            "entity_cutout_ignore_depth",
            DefaultVertexFormat.NEW_ENTITY,
            VertexFormat.Mode.QUADS,
            1536,
            true,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(RENDERTYPE_ENTITY_CUTOUT_SHADER)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setTextureState(new TextureStateShard(p_286173_, false, false))
                    .setTransparencyState(NO_TRANSPARENCY)
                    .setLightmapState(LIGHTMAP)
                    .setOverlayState(OVERLAY)
                    .setLayeringState(headOffsetLayering2())
                    .createCompositeState(true)
    ));
}
