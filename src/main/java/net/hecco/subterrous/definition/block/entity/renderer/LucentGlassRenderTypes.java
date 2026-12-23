package net.hecco.subterrous.definition.block.entity.renderer;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.Util;

import java.util.function.Function;

public final class LucentGlassRenderTypes {
    private static final Function<ResourceLocation, RenderType> LUCENT =
            Util.memoize(LucentGlassRenderTypes::create);

    private LucentGlassRenderTypes() {
    }

    public static RenderType get(ResourceLocation texture) {
        return LUCENT.apply(texture);
    }

    private static RenderType create(ResourceLocation texture) {
        RenderType.CompositeState state = RenderStateAccess.createCompositeState(texture);
        return RenderType.create(
                "subterrous_lucent_glass",
                DefaultVertexFormat.BLOCK,
                VertexFormat.Mode.QUADS,
                786432,
                true,
                true,
                state
        );
    }

    /**
     * The vanilla render-state constants used by this layer are protected in 1.20.1.
     * Exposing them through a subclass avoids reflective access and keeps the custom
     * blend state local to the Lucent Glass renderer.
     */
    private static final class RenderStateAccess extends RenderStateShard {
        private RenderStateAccess() {
            super("subterrous_lucent_state_access", () -> { }, () -> { });
        }

        private static RenderType.CompositeState createCompositeState(ResourceLocation texture) {
            return RenderType.CompositeState.builder()
                    .setShaderState(RENDERTYPE_TRANSLUCENT_SHADER)
                    .setTextureState(new TextureStateShard(texture, false, false))
                    .setTransparencyState(new TransparencyStateShard(
                            "subterrous_lucent_transparency",
                            () -> {
                                RenderSystem.depthMask(false);
                                RenderSystem.enableBlend();
                                RenderSystem.blendFuncSeparate(
                                        GlStateManager.SourceFactor.DST_COLOR,
                                        GlStateManager.DestFactor.ONE,
                                        GlStateManager.SourceFactor.DST_ALPHA,
                                        GlStateManager.DestFactor.ONE
                                );
                            },
                            () -> {
                                RenderSystem.defaultBlendFunc();
                                RenderSystem.disableBlend();
                                RenderSystem.depthMask(true);
                            }
                    ))
                    .setLightmapState(LIGHTMAP)
                    .setOutputState(TRANSLUCENT_TARGET)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .createCompositeState(true);
        }
    }
}
