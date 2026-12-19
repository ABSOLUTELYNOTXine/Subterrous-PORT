package net.hecco.subterrous.definition.entity.citrine_golem.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.citrine_golem.CitrineGolem;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class CitrineGolemRenderer extends MobRenderer<CitrineGolem, HierarchicalModel<CitrineGolem>> {

    public CitrineGolemRenderer(EntityRendererProvider.Context context) {
        super(context, new CitrineGolemModel<>(context.bakeLayer(STModelLayers.CITRINE_GOLEM)), 0.2F);
    }

    public final int getPackedLightCoord(CitrineGolem entity, float partialTicks) {
        BlockPos blockpos = BlockPos.containing(entity.getLightProbePosition(partialTicks));
        return LightTexture.pack(Math.max(6, this.getBlockLightLevel(entity, blockpos)), this.getSkyLightLevel(entity, blockpos));
    }

    @Override
    public void render(CitrineGolem entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, getPackedLightCoord(entity, partialTicks));
    }

    @Override
    protected @Nullable RenderType getRenderType(CitrineGolem livingEntity, boolean bodyVisible, boolean translucent, boolean glowing) {
        return RenderType.entityCutout(getTextureLocation(livingEntity));
    }

    @Override
    public ResourceLocation getTextureLocation(CitrineGolem citrineGolem) {
        return Subterrous.id("textures/entity/citrine_golem/citrine_golem.png");
    }
}
