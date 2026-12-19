package net.hecco.subterrous.definition.entity.miasmer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.Subterrous;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;

import java.util.List;

public class MiasmerEyesLayer<T extends Miasmer, M extends MiasmerModel<T>> extends RenderLayer<T, M> {
    private final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_eyes.png");
    private final ResourceLocation TEXTURE_EASTEREGG = ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_eyes_amethyst.png");
    private final AlphaFunction<T> alphaFunction;
    private final DrawSelector<T, M> drawSelector;

    public MiasmerEyesLayer(RenderLayerParent<T, M> renderer, AlphaFunction<T> alphaFunction, DrawSelector<T, M> drawSelector) {
        super(renderer);
        this.alphaFunction = alphaFunction;
        this.drawSelector = drawSelector;
    }

    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, T livingEntity, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch) {
//        if (!livingEntity.isInvisible()) {
            this.onlyDrawSelectedParts();
            ResourceLocation texture = livingEntity.isShiny() ? TEXTURE_EASTEREGG : TEXTURE;
            VertexConsumer vertexconsumer = bufferSource.getBuffer(RenderType.eyes((texture)));
            float f = this.alphaFunction.apply(livingEntity, partialTick, ageInTicks);
            int i = FastColor.ARGB32.color(255, Mth.floor(f * 255.0F), Mth.floor(f * 255.0F), Mth.floor(f * 255.0F));
            this.getParentModel().renderToBuffer(poseStack, vertexconsumer, packedLight, LivingEntityRenderer.getOverlayCoords(livingEntity, 0.0F), i);
            this.resetDrawForAllParts();
//        }

    }

    private void onlyDrawSelectedParts() {
        List<ModelPart> list = this.drawSelector.getPartsToDraw(this.getParentModel());
        this.getParentModel().root().getAllParts().forEach((p_234918_) -> p_234918_.skipDraw = true);
        list.forEach((p_234916_) -> p_234916_.skipDraw = false);
    }

    private void resetDrawForAllParts() {
        this.getParentModel().root().getAllParts().forEach((p_234913_) -> p_234913_.skipDraw = false);
    }

    public interface AlphaFunction<T extends Miasmer> {
        float apply(T var1, float var2, float var3);
    }

    public interface DrawSelector<T extends Miasmer, M extends EntityModel<T>> {
        List<ModelPart> getPartsToDraw(M var1);
    }
}
