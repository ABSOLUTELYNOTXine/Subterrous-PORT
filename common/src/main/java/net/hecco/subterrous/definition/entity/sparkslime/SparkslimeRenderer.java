package net.hecco.subterrous.definition.entity.sparkslime;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;

public class SparkslimeRenderer extends MobRenderer<Sparkslime, SparkslimeModel<Sparkslime>> {

    public SparkslimeRenderer(EntityRendererProvider.Context context) {
        super(context, new SparkslimeModel<>(context.bakeLayer(STModelLayers.SPARKSLIME)), 0.5F);
        this.addLayer(new SparkslimeLayer<>(this, context.getModelSet(), SparkslimeModel::getInnerParts, STModelLayers.SPARKSLIME));
        this.addLayer(new SparkslimeLayer<>(this, context.getModelSet(), SparkslimeModel::getOuterParts, STModelLayers.SPARKSLIME_OUTER));
    }

    @Override
    public void render(Sparkslime entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
      this.shadowRadius = 0.25F * (float)entity.getSize();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    protected @Nullable RenderType getRenderType(Sparkslime livingEntity, boolean bodyVisible, boolean translucent, boolean glowing) {
        return null;
    }

    protected void scale(Sparkslime livingEntity, PoseStack poseStack, float partialTickTime) {
        poseStack.scale(0.999F, 0.999F, 0.999F);
        poseStack.translate(0.0F, -0.001F, 0.0F);
        float f1 = ((livingEntity.getSize()-1)/2f)+1;
        float f2 = Mth.lerp(partialTickTime, livingEntity.oJumpSquish * 2, livingEntity.jumpSquish * 2) / (f1 * 0.5F + 1.0F);
        float f3 = 1.0F / (f2 + 1.0F);
        poseStack.scale(f3 * f1, 1.0F / f3 * f1, f3 * f1);
//        poseStack.mulPose(Axis.XN.rotationDegrees((float) Mth.lerp(partialTickTime, livingEntity.oFlop, livingEntity.flop)));
    }

    @Override
    public ResourceLocation getTextureLocation(Sparkslime entity) {
        return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/sparkslime/sparkslime.png");
    }
}
