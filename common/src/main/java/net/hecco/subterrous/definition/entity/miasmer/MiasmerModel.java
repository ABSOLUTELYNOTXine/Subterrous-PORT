package net.hecco.subterrous.definition.entity.miasmer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

import java.util.Collections;
import java.util.List;

public class MiasmerModel<T extends Miasmer> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart eyes;
    private final ModelPart jaw;
    private final ModelPart leg1;
    private final ModelPart leg2;
    private final ModelPart leg3;
    private final ModelPart leg4;

    public MiasmerModel(ModelPart root) {
        this.root = root;
        this.body = root.getChild("body");
        this.eyes = this.body.getChild("eyes");
        this.jaw = this.body.getChild("jaw");
        this.leg1 = root.getChild("leg1");
        this.leg2 = root.getChild("leg2");
        this.leg3 = root.getChild("leg3");
        this.leg4 = root.getChild("leg4");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -48.0F, -8.0F, 16.0F, 48.0F, 16.0F, new CubeDeformation(0.0F))
                .texOffs(0, 82).addBox(-8.0F, -43.0F, -7.95F, 16.0F, 26.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        PartDefinition eyes = body.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(16, 80).addBox(-6.0F, -1.0F, 0.025F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -41.0F, -8.0F));

        PartDefinition jaw = body.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(0, 64).addBox(-3.0F, -36.0F, -7.975F, 6.0F, 18.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leg1 = partdefinition.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(64, 40).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 12.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-9.0F, 19.0F, -8.0F));

        PartDefinition leg2 = partdefinition.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(64, 40).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 15.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(10.0F, 16.0F, -7.0F));

        PartDefinition leg3 = partdefinition.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(64, 40).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 13.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(8.0F, 18.0F, 9.0F));

        PartDefinition leg4 = partdefinition.addOrReplaceChild("leg4", CubeListBuilder.create().texOffs(64, 40).addBox(-4.0F, -3.0F, -4.0F, 8.0F, 10.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(-8.0F, 21.0F, 11.0F));

        return LayerDefinition.create(meshdefinition, 128, 128);
    }

    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);

        if (!entity.dancingAnimationState.isStarted()) {
            this.eyes.x = -(Math.clamp(netHeadYaw, -45, 45) / 40);
            this.eyes.y = (Math.clamp(headPitch, -45, 0) / 40) - 41;
        }
        float offset = -4;
        if (entity.getDanceSpeed() != 0) {
            this.animate(entity.dancingAnimationState, MiasmerAnimations.DANCING, (ageInTicks + offset) * entity.getDanceSpeed());
        }
        this.animate(entity.redriftingAnimationState, MiasmerAnimations.REDRIFTING, ageInTicks);
//
        this.eyes.x = Math.round(this.eyes.x*2f)/2f;
        this.eyes.y = Math.round(this.eyes.y*2f)/2f;
        this.jaw.x = Math.round(this.jaw.x);
        this.jaw.y = Math.round(this.jaw.y);
    }

    @Override
    public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        body.render(matrices, vertices, light, overlay, color);
        leg1.render(matrices, vertices, light, overlay, color);
        leg2.render(matrices, vertices, light, overlay, color);
        leg3.render(matrices, vertices, light, overlay, color);
        leg4.render(matrices, vertices, light, overlay, color);
    }

    public static List<ModelPart> getEyes(EntityModel entityModel) {
        return Collections.singletonList(((MiasmerModel<?>) entityModel).eyes);
    }
}
