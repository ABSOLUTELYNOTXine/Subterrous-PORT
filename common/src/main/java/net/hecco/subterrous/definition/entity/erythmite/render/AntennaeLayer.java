package net.hecco.subterrous.definition.entity.erythmite.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class AntennaeLayer extends EyesLayer<Erythmite, HierarchicalModel<Erythmite>> {
    private static final RenderType ERYTHMITE_ANTENNAE = RenderType.entityTranslucentEmissive(Subterrous.id("textures/entity/erythmite/erythmite_antennae.png"));
    private static final RenderType ERYTHMITE_ANTENNAE_POWERED = RenderType.entityTranslucentEmissive(Subterrous.id("textures/entity/erythmite/erythmite_antennae_powered.png"));
    private static final RenderType ERYTHMITE_BABY_ANTENNAE = RenderType.entityTranslucentEmissive(Subterrous.id("textures/entity/erythmite/erythmite_baby_antennae.png"));
    private static final RenderType ERYTHMITE_BABY_ANTENNAE_POWERED = RenderType.entityTranslucentEmissive(Subterrous.id("textures/entity/erythmite/erythmite_baby_antennae_powered.png"));
    public AntennaeLayer(RenderLayerParent<Erythmite, HierarchicalModel<Erythmite>> p_116964_) {
        super(p_116964_);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, Erythmite livingEntity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (!livingEntity.isEnervated()) {
            VertexConsumer vertexconsumer = buffer.getBuffer(livingEntity.isEmittingSignal() ? livingEntity.isBaby() ? ERYTHMITE_BABY_ANTENNAE_POWERED : ERYTHMITE_ANTENNAE_POWERED : livingEntity.isBaby() ? ERYTHMITE_BABY_ANTENNAE : ERYTHMITE_ANTENNAE);
            getParentModel().renderToBuffer(poseStack, vertexconsumer, 15728640, OverlayTexture.NO_OVERLAY);
        }
    }

    public RenderType renderType() {
        return ERYTHMITE_ANTENNAE;
    }
}
