package net.hecco.subterrous.definition.entity.wolfram_bolt;

//public class WolframBoltRenderer extends EntityRenderer<WolframBolt> {
//    public static final ResourceLocation TEXTURE = Subterrous.id("textures/entity/wolfram_bolt.png");
//
//    public WolframBoltRenderer(EntityRendererProvider.Context context) {
//        super(context);
//    }
//
//    public void render(WolframBolt entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
//        poseStack.pushPose();
//        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entity.yRotO, entity.getYRot()) - 90.0F));
//        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot())));
//        float f9 = (float)entity.shakeTime - partialTicks;
//        if (f9 > 0.0F) {
//            float f10 = -Mth.sin(f9 * 3.0F) * f9;
//            poseStack.mulPose(Axis.ZP.rotationDegrees(f10));
//        }
//
//        poseStack.mulPose(Axis.XP.rotationDegrees(45.0F));
//        poseStack.scale(0.05625F, 0.05625F, 0.05625F);
//        poseStack.translate(-4.0F, 0.0F, 0.0F);
//        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutout(this.getTextureLocation(entity)));
//        PoseStack.Pose posestack$pose = poseStack.last();
//        this.vertex(posestack$pose, vertexconsumer, -6, -2, -2, 0, 7/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, -2, 2, 0, 12/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, 2, 2, 5/32f, 12/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, 2, -2, 5/32f, 7/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, 2, -2, 5/32f, 7/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, 2, 2, 5/32f, 12/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, -2, 2, 10/32f, 12/32f, -1, 0, 0, packedLight);
//        this.vertex(posestack$pose, vertexconsumer, -6, -2, -2, 10/32f, 7/32f, -1, 0, 0, packedLight);
//
//        for(int j = 0; j < 4; ++j) {
//            poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
//            int normal = j == 0 || j == 3 ? -1 : 1;
//            this.vertex(posestack$pose, vertexconsumer, -8, -3, 0, 0.0F, 0.0F, 0, normal, 0, packedLight);
//            this.vertex(posestack$pose, vertexconsumer, 8, -3, 0, 0.5F, 0.0F, 0, normal, 0, packedLight);
//            this.vertex(posestack$pose, vertexconsumer, 8, 3, 0, 0.5F, 7/32f, 0, normal, 0, packedLight);
//            this.vertex(posestack$pose, vertexconsumer, -8, 3, 0, 0.0F, 7/32f, 0, normal, 0, packedLight);
//        }
//
//        poseStack.popPose();
//        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
//    }
//
//    public void vertex(PoseStack.Pose pose, VertexConsumer consumer, int x, int y, int z, float u, float v, int normalX, int normalY, int normalZ, int packedLight) {
//        consumer.addVertex(pose, (float)x, (float)y, (float)z).setColor(-1).setUv(u, v).setOverlay(OverlayTexture.NO_OVERLAY).setLight(packedLight).setNormal(pose, (float)normalX, (float)normalZ, (float)normalY);
//    }
//
//    @Override
//    public ResourceLocation getTextureLocation(WolframBolt bolt) {
//        return TEXTURE;
//    }
//}
