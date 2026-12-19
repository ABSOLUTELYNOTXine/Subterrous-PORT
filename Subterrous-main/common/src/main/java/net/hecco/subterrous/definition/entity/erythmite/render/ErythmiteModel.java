package net.hecco.subterrous.definition.entity.erythmite.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.minecraft.client.model.AgeableHierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class ErythmiteModel<T extends Erythmite> extends AgeableHierarchicalModel<T> {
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

    public ErythmiteModel(ModelPart root) {
        super(0.6F, 16.02F);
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
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition modelPartData = modelData.getRoot();

        PartDefinition body = modelPartData.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 6).addBox(-5.5F, -2.5F, -5.0F, 11.0F, 5.0F, 13.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 20.5F, -1.0F));

        PartDefinition head = modelPartData.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -1.0F, -3.0F, 7.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 21.0F, -6.0F));

        head.addOrReplaceChild("left_antenna", CubeListBuilder.create().texOffs(0, 24).addBox(-3.0F, -7.0F, 0.0F, 3.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(-1.5F, -1.0F, -2.0F));
        head.addOrReplaceChild("right_antenna", CubeListBuilder.create().texOffs(6, 24).addBox(0.0F, -7.0F, 0.0F, 3.0F, 7.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(1.5F, -1.0F, -2.0F));

        modelPartData.addOrReplaceChild("left_front_leg", CubeListBuilder.create().texOffs(0, 31).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, 22.0F, -4.0F, 0.0F, 0.0F, -0.5236F));

        modelPartData.addOrReplaceChild("right_front_leg", CubeListBuilder.create().texOffs(0, 31).mirror().addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.5F, 22.0F, -4.0F, 0.0F, 0.0F, 0.5236F));

        modelPartData.addOrReplaceChild("left_middle_leg", CubeListBuilder.create().texOffs(0, 34).addBox(-4.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, 22.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

        modelPartData.addOrReplaceChild("right_middle_leg", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(0.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.5F, 22.0F, 0.0F, 0.0F, 0.0F, 0.3491F));

        modelPartData.addOrReplaceChild("left_back_leg", CubeListBuilder.create().texOffs(0, 34).addBox(-4.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, 22.0F, 4.0F, 0.0F, 0.0F, -0.3491F));

        modelPartData.addOrReplaceChild("right_back_leg", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(0.0F, 0.0F, -1.0F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.5F, 22.0F, 4.0F, 0.0F, 0.0F, 0.3491F));
        return LayerDefinition.create(modelData, 64, 64);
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
        if (!entity.isEnervated()) this.animate(entity.danceAnimationState, ErythmiteAnimations.DANCE, ageInTicks, 1f);
        this.animateWalk(ErythmiteAnimations.WALK, limbSwing / 2.5f, limbSwingAmount, 10F, 2.5F);

        if (!entity.hasAntennae()) {
            this.right_antenna.visible = false;
            this.left_antenna.visible = false;
        } else {
            this.right_antenna.visible = true;
            this.left_antenna.visible = true;
        }

        if (!entity.danceAnimationState.isStarted()) {
            this.right_antenna.xRot += 0.23256F * Mth.sin(0.174F * ageInTicks + 1) * Mth.sin(0.264F * ageInTicks + 1) - 0.1f;
            this.right_antenna.yRot += 0.13452F * Mth.cos(0.2F * ageInTicks + 1) - 0.3491F;

            this.left_antenna.xRot += 0.214F * Mth.sin(0.2F * ageInTicks + 2) * Mth.sin(0.164F * ageInTicks + 1) - 0.1f;
            this.left_antenna.yRot += 0.12354F * Mth.cos(0.2F * ageInTicks + 2) + 0.3491F;
        }

        this.head.xRot += Mth.clamp(headPitch, -22.5F, 25.0F) * ((float)Math.PI / 180F);
        this.head.yRot += Mth.clamp(netHeadYaw, -22.5F, 22.5F) * ((float)Math.PI / 180F);
        this.head.zRot += -Mth.clamp(netHeadYaw, -12.5F, 12.5F) * ((float)Math.PI / 180F);
    }
}
