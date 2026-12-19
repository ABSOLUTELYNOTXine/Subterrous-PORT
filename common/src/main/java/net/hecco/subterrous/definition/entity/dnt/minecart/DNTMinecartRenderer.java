package net.hecco.subterrous.definition.entity.dnt.minecart;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MinecartRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;

import static net.hecco.subterrous.definition.entity.dnt.DntRenderer.EXPAND_FLOAT;
import static net.hecco.subterrous.definition.entity.dnt.DntRenderer.SPEW_FLOAT;

public class DNTMinecartRenderer extends MinecartRenderer<AbstractDNTMinecart> {
    private final BlockRenderDispatcher blockRenderer;

    public DNTMinecartRenderer(EntityRendererProvider.Context context) {
        super(context, STModelLayers.DNT_MINECART);
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    @Override
    protected void renderMinecartContents(AbstractDNTMinecart entity, float partialTicks, BlockState state, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        int fuse = entity.getFuse();
        float expandTick = 0;
        if (fuse != -999) {
            int spew = entity.getSpewTime();
            expandTick = ((float) fuse - partialTicks + 1.0F);
            float shrinkTick = ((float) spew - partialTicks + 1.0F);
            if (expandTick < EXPAND_FLOAT) {
                float expFloat = 1.0F - expandTick / EXPAND_FLOAT;
                expFloat = Mth.clamp(expFloat, 0.0F, 1.0F);
                expFloat *= expFloat;
                expFloat *= expFloat;
                float scalar1 = 1.0F + expFloat * 0.3F;

                float scalar2 = 0.0F;
                if (expandTick <= 0.0F && shrinkTick > 0.0F) {
                    float spewFloat = 1.0F - (shrinkTick / SPEW_FLOAT);
                    spewFloat = Mth.clamp(spewFloat, 0.0F, 1.0F);
                    scalar2 = (spewFloat * 0.7F);
                }

                float combo = scalar1 - scalar2;
                poseStack.translate(0.5F, 0.5F, 0.5F);
                poseStack.scale(combo, combo, combo);
                poseStack.translate(-0.5F, -0.5F, -0.5F);

                if (combo < 1.0F) {
                    poseStack.translate(0.0F, combo - 1.0F, 0.0F);
                }
            }

            if (expandTick <= 0) {
                poseStack.translate(0.5F, 0.5F, 0.5F);
                poseStack.mulPose(Axis.YP.rotationDegrees((float) (Math.cos((double) entity.tickCount * (double) 2.25F) * Math.PI * (double) 0.4F)));
                poseStack.translate(-0.5F, -0.5F, -0.5F);
            }
        }


        boolean do_white = !(expandTick <= 0) && (fuse / 5 % 2 == 0);

        renderWhiteSolidBlock(this.blockRenderer, state, poseStack, buffer, packedLight, do_white);
    }

    public static void renderWhiteSolidBlock(BlockRenderDispatcher blockRenderDispatcher, BlockState state, PoseStack poseStack, MultiBufferSource buffer, int packedLight, boolean whiteOverlay) {
        int i;
        if (whiteOverlay) {
            i = OverlayTexture.pack(OverlayTexture.u(1.0F), 10);
        } else {
            i = OverlayTexture.NO_OVERLAY;
        }

        blockRenderDispatcher.renderSingleBlock(state, poseStack, buffer, packedLight, i);
    }
}
