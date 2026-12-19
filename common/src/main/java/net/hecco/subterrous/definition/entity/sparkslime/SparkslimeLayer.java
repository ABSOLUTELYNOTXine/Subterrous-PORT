package net.hecco.subterrous.definition.entity.sparkslime;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.FastColor;

import java.util.List;

public class SparkslimeLayer<T extends Sparkslime, M extends SparkslimeModel<T>> extends RenderLayer<T, M> {
    private final EntityModel<T> model;
    private final DrawSelector<T, M> drawSelector;
    private final ModelLayerLocation modelLayerLocation;

    public SparkslimeLayer(RenderLayerParent<T, M> renderer, EntityModelSet modelSet, DrawSelector<T, M> drawSelector, ModelLayerLocation modelLayerLocation) {
        super(renderer);
        this.drawSelector = drawSelector;
        this.model = new SparkslimeModel<>(modelSet.bakeLayer(modelLayerLocation));
        this.modelLayerLocation = modelLayerLocation;
    }

    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T livingEntity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (livingEntity instanceof Sparkslime sparkslime) {
            Minecraft minecraft = Minecraft.getInstance();
            boolean flag = minecraft.shouldEntityAppearGlowing(livingEntity) && livingEntity.isInvisible();
            if (!livingEntity.isInvisible() || flag) {
                VertexConsumer vertexconsumer;
                if (flag) {
                    vertexconsumer = buffer.getBuffer(RenderType.outline(this.getTextureLocation(livingEntity)));
                } else {
                    if (modelLayerLocation == STModelLayers.SPARKSLIME_OUTER) {
                        vertexconsumer = buffer.getBuffer(RenderType.entityTranslucent(this.getTextureLocation(livingEntity)));
                    } else {
                        vertexconsumer = buffer.getBuffer(RenderType.entityCutout(this.getTextureLocation(livingEntity)));
                    }
                }

                this.getParentModel().copyPropertiesTo(this.model);
                onlyDrawSelectedParts();
                this.model.prepareMobModel(livingEntity, limbSwing, limbSwingAmount, partialTicks);
                this.model.setupAnim(livingEntity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
                int i = FastColor.ARGB32.color(255, 255, 255, 255);
                this.getParentModel().renderToBuffer(poseStack, vertexconsumer, packedLight, LivingEntityRenderer.getOverlayCoords(livingEntity, 0.0F), i);

                float glow = sparkslime.getGlowFactor(partialTicks);
                if (glow > 0.01F && sparkslime.hurtTime <= 0 && !sparkslime.isDeadOrDying()) {
                    int v = (int) ((int) (glow * 255) * (1-((Math.sin(ageInTicks) * 0.5 + 0.5)*0.2)));
                    int glowColor = FastColor.ARGB32.color(255, v, v, v);
                    VertexConsumer glowConsumer = buffer.getBuffer(RenderType.eyes(this.getTextureLocation(livingEntity)));
                    this.getParentModel().renderToBuffer(poseStack, glowConsumer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, glowColor);
                }

                this.resetDrawForAllParts();
            }
        }
    }
    private void onlyDrawSelectedParts() {
        List<ModelPart> list = this.drawSelector.getPartsToDraw(this.getParentModel());
        (this.getParentModel()).root().getAllParts().forEach((p_234918_) -> p_234918_.skipDraw = true);
        list.forEach((p_234916_) -> p_234916_.skipDraw = false);
    }

    private void resetDrawForAllParts() {
        (this.getParentModel()).root().getAllParts().forEach((p_234913_) -> p_234913_.skipDraw = false);
    }

    public interface DrawSelector<T extends Sparkslime, M extends EntityModel<T>> {
        List<ModelPart> getPartsToDraw(M var1);
    }
}