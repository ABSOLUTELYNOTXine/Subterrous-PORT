package net.hecco.subterrous.definition.entity.transponder_compass;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.item.AnimalTransponderAccessor;
import net.hecco.subterrous.definition.item.TransponderCompassItem;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;

public class TransponderCompassLayer<T extends LivingEntity, M extends EntityModel<T>> extends RenderLayer<T, M> {
    private static final ModelPart compassModel = new ModelPart(List.of(new ModelPart.Cube(0, 0, -1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 2.0F, 0, 0, 0, false, 16, 16, EnumSet.allOf(Direction.class))), Map.of());
    private static final ResourceLocation COMPASS_TEXTURE = Subterrous.id("textures/entity/transponder_compass/transponder_compass.png");
    private static final ResourceLocation COMPASS_OVERLAY_TEXTURE = Subterrous.id("textures/entity/transponder_compass/transponder_compass_overlay.png");


    public TransponderCompassLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int light, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (entity.isInvisible() || !(entity instanceof AnimalTransponderAccessor accessor) || accessor.subterrous$getTransponderFrequency().isEmpty()) return;
        TransponderCompassPlacements.TransponderCompassPlacement placement = TransponderCompassPlacements.getParentPart(getParentModel(), entity);
        if (placement == null) return;
        ItemStack stack = accessor.subterrous$getTransponderFrequency();
        poseStack.pushPose();
        placement.parentTransforms().accept(poseStack);
        poseStack.translate(placement.xOffset()/16f, placement.yOffset()/16f, placement.zOffset()/16f);
        poseStack.mulPose(Axis.XP.rotationDegrees(placement.xRot()));
        poseStack.mulPose(Axis.YP.rotationDegrees(placement.yRot()));
        poseStack.mulPose(Axis.ZP.rotationDegrees(placement.zRot()));
        poseStack.scale(placement.scale(), placement.scale(), placement.scale());
        int color = TransponderCompassItem.calculateDisplayColor(stack);
        compassModel.render(poseStack, buffer.getBuffer(RenderType.entityCutout(COMPASS_TEXTURE)), light, OverlayTexture.NO_OVERLAY, color);
        compassModel.render(poseStack, buffer.getBuffer(RenderType.entityCutout(COMPASS_OVERLAY_TEXTURE)), light, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
}
