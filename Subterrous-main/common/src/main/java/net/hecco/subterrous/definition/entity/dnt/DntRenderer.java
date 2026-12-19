package net.hecco.subterrous.definition.entity.dnt;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.TntMinecartRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class DntRenderer extends EntityRenderer<DntEntity> {
    public static final float EXPAND_FLOAT = 10.0F;
    public static final float SPEW_FLOAT = 200.0F;
    private final BlockRenderDispatcher blockRenderer;

    public DntRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.5F;
        this.blockRenderer = context.getBlockRenderDispatcher();
    }

    public void render(DntEntity entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        poseStack.translate(0.0F, 0.5F, 0.0F);

        int fuse = entity.getFuse();
        int spew = entity.getSpewTime();
        float expandTick = ((float)fuse - partialTicks + 1.0F);
        float shrinkTick = ((float)spew - partialTicks + 1.0F);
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
            poseStack.scale(combo, combo, combo);

            if (combo < 1.0F) {
                poseStack.translate(0.0F, combo - 1.0F, 0.0F);
            }
        }

        if (expandTick <= 0) {
            poseStack.mulPose(Axis.YP.rotationDegrees((float) (Math.cos((double)entity.tickCount * (double)2.25F) * Math.PI * (double)0.4F)));
        }

        poseStack.mulPose(Axis.YP.rotationDegrees(-90.0F));
        poseStack.translate(-0.5F, -0.5F, 0.5F);
        poseStack.mulPose(Axis.YP.rotationDegrees(90.0F));

        boolean do_white = !(expandTick <= 0) && (fuse / 5 % 2 == 0);

        TntMinecartRenderer.renderWhiteSolidBlock(this.blockRenderer, entity.getBlockState(), poseStack, buffer, packedLight, do_white);

        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    public ResourceLocation getTextureLocation(DntEntity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
