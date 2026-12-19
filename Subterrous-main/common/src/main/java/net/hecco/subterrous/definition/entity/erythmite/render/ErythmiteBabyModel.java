package net.hecco.subterrous.definition.entity.erythmite.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;

public class ErythmiteBabyModel<T extends Erythmite> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart body;
    private final ModelPart head;
    private final ModelPart left_antenna;
    private final ModelPart right_antenna;
    private final ModelPart left_front_leg;
    private final ModelPart right_front_leg;
    private final ModelPart left_middle_leg;
    private final ModelPart right_middle_leg;
    private final ModelPart left_back_leg;
    private final ModelPart right_back_leg;

    public ErythmiteBabyModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.root = root;
        this.body = root.getChild("body");
        this.head = root.getChild("head");
        this.left_antenna = this.head.getChild("left_antenna");
        this.right_antenna = this.head.getChild("right_antenna");
        this.left_front_leg = root.getChild("left_front_leg");
        this.right_front_leg = root.getChild("right_front_leg");
        this.left_middle_leg = root.getChild("left_middle_leg");
        this.right_middle_leg = root.getChild("right_middle_leg");
        this.left_back_leg = root.getChild("left_back_leg");
        this.right_back_leg = root.getChild("right_back_leg");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 4).addBox(-2.5F, -1.5F, -1.5F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.0F, -0.5F));

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 22.5F, -2.0F));

        PartDefinition left_antenna = head.addOrReplaceChild("left_antenna", CubeListBuilder.create().texOffs(20, 4).addBox(-2.0F, -3.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.0F, -1.0F, -1.0F));

        PartDefinition right_antenna = head.addOrReplaceChild("right_antenna", CubeListBuilder.create().texOffs(20, 7).addBox(0.0F, -3.0F, 0.0F, 2.0F, 3.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.0F, -1.0F, -1.0F));

        PartDefinition left_front_leg = partdefinition.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(-1, 12).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 23.0F, -1.0F, 0.0F, 0.0F, -0.5236F));

        PartDefinition right_front_leg = partdefinition.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(3, 12).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 23.0F, -1.0F, 0.0F, 0.0F, 0.5236F));

        PartDefinition left_middle_leg = partdefinition.addOrReplaceChild("left_middle_leg", CubeListBuilder.create().texOffs(-1, 13).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 23.0F, 0.75F, 0.0F, 0.0F, -0.5236F));

        PartDefinition right_middle_leg = partdefinition.addOrReplaceChild("right_middle_leg", CubeListBuilder.create().texOffs(3, 13).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 23.0F, 0.75F, 0.0F, 0.0F, 0.5236F));

        PartDefinition left_back_leg = partdefinition.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(-1, 14).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.5F, 23.0F, 2.5F, 0.0F, 0.0F, -0.5236F));

        PartDefinition right_back_leg = partdefinition.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(3, 14).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, 23.0F, 2.5F, 0.0F, 0.0F, 0.5236F));

        return LayerDefinition.create(meshdefinition, 32, 32);
    }

    @Override
    public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        super.renderToBuffer(matrices, vertices, light, overlay, color);
//        body.render(matrices, vertices, light, overlay, color);
//        head.render(matrices, vertices, light, overlay, color);
//        left_front_leg.render(matrices, vertices, light, overlay, color);
//        right_front_leg.render(matrices, vertices, light, overlay, color);
//        left_middle_leg.render(matrices, vertices, light, overlay, color);
//        right_middle_leg.render(matrices, vertices, light, overlay, color);
//        left_back_leg.render(matrices, vertices, light, overlay, color);
//        right_back_leg.render(matrices, vertices, light, overlay, color);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(Erythmite entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.animate(entity.glowingAntennaeAnimationState, ErythmiteAnimations.SIGNAL, ageInTicks, 1.0F);
        if (!entity.isEnervated()) this.animate(entity.danceAnimationState, ErythmiteAnimations.DANCE_GRUB, ageInTicks, 1.0F);
        this.animateWalk(ErythmiteAnimations.WALK, limbSwing / 2.5f, limbSwingAmount, 4F, 2.5F);
//        if (!entity.danceAnimationState.isStarted()) {
            this.right_antenna.xRot += 0.23256F * Mth.sin(0.174F * ageInTicks + 1) * Mth.sin(0.264F * ageInTicks + 1) - 0.1f;
            this.right_antenna.yRot += 0.13452F * Mth.cos(0.2F * ageInTicks + 1) - 0.3491F;

            this.left_antenna.xRot += 0.214F * Mth.sin(0.2F * ageInTicks + 2) * Mth.sin(0.164F * ageInTicks + 1) - 0.1f;
            this.left_antenna.yRot += 0.12354F * Mth.cos(0.2F * ageInTicks + 2) + 0.3491F;
//        }
        if (!entity.danceAnimationState.isStarted()) {
            this.head.xRot += Mth.clamp(headPitch, -22.5F, 25.0F) * ((float) Math.PI / 180F);
            this.head.yRot += Mth.clamp(netHeadYaw, -22.5F, 22.5F) * ((float) Math.PI / 180F);
            this.head.zRot += -Mth.clamp(netHeadYaw, -12.5F, 12.5F) * ((float) Math.PI / 180F);
        } else {
            entity.yBodyRot = 0;
            entity.yBodyRotO = 0;
        }
    }
}
