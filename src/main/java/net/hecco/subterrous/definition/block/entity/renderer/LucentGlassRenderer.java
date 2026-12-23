package net.hecco.subterrous.definition.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.config.STConfig;
import net.hecco.subterrous.definition.block.entity.LucentGlassBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class LucentGlassRenderer implements BlockEntityRenderer<LucentGlassBlockEntity> {
    public LucentGlassRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(
            LucentGlassBlockEntity blockEntity,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            int packedOverlay
    ) {
        Level level = blockEntity.getLevel();
        if (level == null) {
            return;
        }

        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
        ModelBlockRenderer renderer = dispatcher.getModelRenderer();
        BlockState state = blockEntity.getBlockState();
        BlockPos pos = blockEntity.getBlockPos();
        BakedModel model = dispatcher.getBlockModel(state);
        RandomSource random = RandomSource.create(state.getSeed(pos));
        ResourceLocation texture = new ResourceLocation(
                blockEntity.textureName.getNamespace(),
                "textures/block/" + blockEntity.textureName.getPath().replace("_pane", "") + ".png"
        );

        renderer.tesselateBlock(
                level, model, state, pos, poseStack,
                buffer.getBuffer(LucentGlassRenderTypes.get(texture)),
                true, random, state.getSeed(pos), packedOverlay
        );

        Entity camera = Minecraft.getInstance().cameraEntity;
        if (STConfig.LUCENT_GLASS_GLOW_RENDERING.get()
                && camera != null
                && Vec3.atCenterOf(pos).closerThan(
                        camera.position(),
                        STConfig.LUCENT_GLASS_GLOW_RENDER_DISTANCE.get() * 0.75D
                )) {
            renderer.tesselateBlock(
                    level, model, state, pos, poseStack,
                    buffer.getBuffer(LucentGlassRenderTypes.get(texture)),
                    true, random, state.getSeed(pos), packedOverlay
            );
        }
    }

    @Override
    public int getViewDistance() {
        return STConfig.LUCENT_GLASS_GLOW_RENDER_DISTANCE.get();
    }

    @Override
    public boolean shouldRender(LucentGlassBlockEntity blockEntity, Vec3 cameraPos) {
        BlockPos pos = blockEntity.getBlockPos();
        Level level = blockEntity.getLevel();
        if (level == null) {
            return true;
        }

        boolean allCovered = true;
        for (Direction direction : Direction.values()) {
            if (!Block.shouldRenderFace(level.getBlockState(pos), level, pos, direction, pos)) {
                allCovered = false;
                break;
            }
        }

        return BlockEntityRenderer.super.shouldRender(blockEntity, cameraPos) && !allCovered;
    }
}
