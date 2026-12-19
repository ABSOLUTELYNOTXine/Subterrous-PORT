package net.hecco.subterrous.definition.entity.sparkslime;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

import java.util.List;

public class SparkslimeModel<T extends Sparkslime> extends HierarchicalModel<T> {
    private final ModelPart root;
    private final ModelPart outer;
    private final ModelPart inner;
    private final ModelPart left_eye;
    private final ModelPart right_eye;
    private final ModelPart mouth;

//    public SparkslimeModel(ModelPart root) {
//        super();
//        this.root = root;
//        this.inner = root.getChild("inner");
//        this.left_eye = this.inner.getChild("left_eye");
//        this.right_eye = this.inner.getChild("right_eye");
//        this.mouth = this.inner.getChild("mouth");
//    }
public SparkslimeModel(ModelPart root) {
    super();
    this.root = root;
    this.outer = root.getChild("outer");
    this.inner = root.getChild("inner");
    this.left_eye = this.inner.getChild("left_eye");
    this.right_eye = this.inner.getChild("right_eye");
    this.mouth = this.inner.getChild("mouth");
}

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition outer = partdefinition.addOrReplaceChild("outer", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -7.0F, -7.0F, 14.0F, 8.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 23.0F, 0.0F));

        PartDefinition inner = partdefinition.addOrReplaceChild("inner", CubeListBuilder.create().texOffs(0, 22).addBox(-4.0F, -3.75F, -4.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 21.75F, 0.0F));

        PartDefinition left_eye = inner.addOrReplaceChild("left_eye", CubeListBuilder.create().texOffs(32, 22).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(-2.5F, -1.75F, -4.0F));

        PartDefinition right_eye = inner.addOrReplaceChild("right_eye", CubeListBuilder.create().texOffs(32, 26).addBox(-1.0F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(2.5F, -3.0F, -4.0F));

        PartDefinition mouth = inner.addOrReplaceChild("mouth", CubeListBuilder.create().texOffs(32, 30).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.5F, -0.5F, -4.0F));

        return LayerDefinition.create(meshdefinition, 64, 64);
    }

    @Override
    public void renderToBuffer(PoseStack matrices, VertexConsumer vertices, int light, int overlay, int color) {
        root.render(matrices, vertices, light, overlay, color);
    }

    @Override
    public ModelPart root() {
        return this.root;
    }

    @Override
    public void setupAnim(Sparkslime entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        this.animate(entity.leapingAnimationState, SparkslimeAnimations.leap, ageInTicks, entity.getSize() > 2 ? 0.99f : 1f);
        this.left_eye.x += Mth.sin(0.06F * ageInTicks + 1)/3;
        this.left_eye.xScale -= (float) Math.pow(Math.abs(Mth.sin(0.06F * ageInTicks - 8)/3), 2);
        this.left_eye.y += Mth.cos(0.03F * ageInTicks + 1.2f)/3;
        this.left_eye.yScale -= (float) Math.pow(Mth.cos(0.03F * ageInTicks + 1.2f-9)/3, 2);

        this.right_eye.x += Mth.sin(0.04F * ageInTicks + 30)/3;
        this.right_eye.xScale -= (float) Math.pow(Math.abs(Mth.sin(0.04F * ageInTicks +30 - 9)/3), 2);
        this.right_eye.y += Mth.cos(0.05F * ageInTicks + 40f)/3;
        this.right_eye.yScale -= (float) Math.pow(Mth.cos(0.05F * ageInTicks + 40f-9)/3, 2);
        this.inner.y -= (float) entity.getDeltaMovement().y;


        //pitch
        this.left_eye.y += (Math.clamp(headPitch, 0, 52)/30);
        this.left_eye.z += Math.clamp(headPitch-45, 0, 60-45)/5;
        this.right_eye.y += (Math.clamp(headPitch, 0, 55)/20);
        this.right_eye.z += Math.clamp(headPitch-48, 0, 60-48)/8;
        this.mouth.y += (Math.clamp(headPitch, 0, 30)/50);
        this.mouth.z += Math.clamp(headPitch-30, 0, 35)/6;
    }

    public List<ModelPart> getOuterParts() {
        return List.of(outer);
    }

    public List<ModelPart> getInnerParts() {
        return root.getAllParts().filter((part) -> part != outer).toList();
    }
}
