package net.hecco.subterrous.definition.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.definition.block.entity.LucentGlassBlockEntity;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.misc.STClientRegistries;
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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class LucentGlassRenderer implements BlockEntityRenderer<LucentGlassBlockEntity> {

    public LucentGlassRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(LucentGlassBlockEntity blockEntity, float v, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        BlockRenderDispatcher dispatcher = Minecraft.getInstance().getBlockRenderer();
        ModelBlockRenderer renderer = dispatcher.getModelRenderer();

        BlockState state = blockEntity.getBlockState();
        BakedModel model = dispatcher.getBlockModel(state);

        RandomSource random = RandomSource.create(state.getSeed(blockEntity.getBlockPos()));
        renderer.tesselateBlock(
                blockEntity.getLevel(),
                model,
                state,
                blockEntity.getBlockPos(),
                poseStack,
                buffer.getBuffer(STClientRegistries.RenderTypes.LUCENT.apply(ResourceLocation.fromNamespaceAndPath(blockEntity.texture_name.getNamespace(), "textures/block/" + blockEntity.texture_name.getPath().replace("_pane", "") + ".png"))),
                true,
                random,
                state.getSeed(blockEntity.getBlockPos()),
                packedOverlay
        );
        if (Vec3.atCenterOf(blockEntity.getBlockPos()).closerThan(Minecraft.getInstance().cameraEntity.position(), getViewDistance() * 0.75f)) {
            renderer.tesselateBlock(
                    blockEntity.getLevel(),
                    model,
                    state,
                    blockEntity.getBlockPos(),
                    poseStack,
                    buffer.getBuffer(STClientRegistries.RenderTypes.LUCENT.apply(ResourceLocation.fromNamespaceAndPath(blockEntity.texture_name.getNamespace(), "textures/block/" + blockEntity.texture_name.getPath().replace("_pane", "") + ".png"))),
                    true,
                    random,
                    state.getSeed(blockEntity.getBlockPos()),
                    packedOverlay
            );
        }
    }

    @Override
    public int getViewDistance() {
        return Services.CONFIG.getIntConfigValue("lucentGlassGlowRenderDistance");
    }

    @Override
    public boolean shouldRender(LucentGlassBlockEntity blockEntity, Vec3 cameraPos) {
        BlockPos pos = blockEntity.getBlockPos();
        Level level = blockEntity.getLevel();

        if (level == null) return true;

        boolean allCovered = true;
        for (Direction dir : Direction.values()) {
            if (!Block.shouldRenderFace(level.getBlockState(pos), level, pos, dir, pos)) {
                allCovered = false;
                break;
            }
        }

        return BlockEntityRenderer.super.shouldRender(blockEntity, cameraPos) && !allCovered;
    }

    @Override
    public boolean shouldRenderOffScreen(LucentGlassBlockEntity blockEntity) {
        return BlockEntityRenderer.super.shouldRenderOffScreen(blockEntity);
    }
}
