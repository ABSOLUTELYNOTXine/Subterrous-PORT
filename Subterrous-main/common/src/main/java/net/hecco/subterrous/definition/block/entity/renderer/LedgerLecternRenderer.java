package net.hecco.subterrous.definition.block.entity.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.hecco.subterrous.definition.block.LedgerLecternBlock;
import net.hecco.subterrous.definition.block.entity.LedgerLecternBlockEntity;
import net.hecco.subterrous.definition.block.entity.renderer.model.LedgerModel;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

public class LedgerLecternRenderer implements BlockEntityRenderer<LedgerLecternBlockEntity> {
    private final LedgerModel bookModel;

    public LedgerLecternRenderer(BlockEntityRendererProvider.Context context) {
        this.bookModel = new LedgerModel(context.bakeLayer(STModelLayers.LEDGER));
    }

    public void render(LedgerLecternBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        BlockState blockstate = blockEntity.getBlockState();
        if (blockstate.getValue(LedgerLecternBlock.HAS_BOOK) && !blockEntity.getBook().isEmpty()) {
            poseStack.pushPose();
            poseStack.translate(0.5F, 1.0625F, 0.5F);
            float f = blockstate.getValue(LedgerLecternBlock.FACING).getClockWise().toYRot();
            poseStack.mulPose(Axis.YP.rotationDegrees(-f));
            poseStack.mulPose(Axis.ZP.rotationDegrees(67.5F));
            poseStack.translate(0.0F, -0.125F, 0.0F);
            this.bookModel.setupAnim(blockEntity.isBookPowered(), 0.0F, 0.1F, 0.9F, 1.2F);
            ResourceLocation bookId = BuiltInRegistries.ITEM.getKey(blockEntity.getBook().getItem());
            VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.entityCutout(ResourceLocation.fromNamespaceAndPath(bookId.getNamespace(), "textures/entity/lectern_ledger/" + bookId.getPath() + ".png")));
            this.bookModel.render(poseStack, vertexconsumer, packedLight, packedOverlay, -1);
            poseStack.popPose();
        }
    }
}