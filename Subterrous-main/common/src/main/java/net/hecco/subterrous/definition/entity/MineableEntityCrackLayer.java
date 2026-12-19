package net.hecco.subterrous.definition.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.SheetedDecalTextureGenerator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.player.EntityMiningClient;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;

public class MineableEntityCrackLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {

    public MineableEntityCrackLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource multiBufferSource, int i, T t, float v, float v1, float v2, float v3, float v4, float v5) {
        int k = EntityMiningClient.getStage(t);
        if (k >= 0) {
            PoseStack.Pose pose = poseStack.last();
            poseStack.pushPose();
            poseStack.translate(128/32f, 128/32f, 128/32f);
            VertexConsumer vertexConsumer = new SheetedDecalTextureGenerator(multiBufferSource.getBuffer(RenderType.crumbling(Subterrous.id("textures/entity/miasmer/crumbling/" + k + ".png"))), pose, -1);
            vertexConsumer.setUv(0.8f, 0.85f);
            poseStack.popPose();
            getParentModel().renderToBuffer(poseStack, vertexConsumer, i, OverlayTexture.NO_OVERLAY, 0xFFFFFF);

        }
    }
}
