package net.hecco.subterrous.definition.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.MiasmerHeadBlockEntity;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class MiasmerHeadBlockRenderer implements BlockEntityRenderer<MiasmerHeadBlockEntity> {
    private final ModelPart defaultModel;

    public MiasmerHeadBlockRenderer(BlockEntityRendererProvider.Context context) {
        ModelPart defaultLayer = context.bakeLayer(STModelLayers.MIASMER_HEAD);
        this.defaultModel = defaultLayer.getChild("eyes");
    }


    @Override
    public void render(MiasmerHeadBlockEntity entity, float v, PoseStack poseStack, MultiBufferSource multiBufferSource, int i, int i1) {
        BlockState state = entity.getBlockState();

        Direction direction = state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)
                ? state.getValue(BlockStateProperties.HORIZONTAL_FACING)
                : Direction.NORTH;

        poseStack.pushPose();
        poseStack.translate(0.5, 1.5, 0.5);
        poseStack.scale(-1, -1, -1);
        switch (direction) {
            case NORTH -> defaultModel.yRot = 0;
            case SOUTH -> defaultModel.yRot = (float) Math.PI;
            case WEST -> defaultModel.yRot = (float) (Math.PI * 0.5);
            case EAST -> defaultModel.yRot = (float) (Math.PI * 1.5);
        }
        VertexConsumer vertexconsumer = new Material(TextureAtlas.LOCATION_BLOCKS, ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "block/miasmer_head_eyes")).buffer(multiBufferSource, RenderType::eyes);
        int signal = entity.getSignalStrength();
        float targetBrightness = Math.clamp((signal / 15f), 0f, 1f);
        entity.brightness = Mth.lerp(0.01f, entity.brightness, targetBrightness);
        int j = FastColor.ARGB32.color(255, Mth.floor(entity.brightness * 255.0F), Mth.floor(entity.brightness * 255.0F), Mth.floor(entity.brightness * 255.0F));
        defaultModel.render(poseStack, vertexconsumer, i, i1, j);
        poseStack.popPose();
    }
}
