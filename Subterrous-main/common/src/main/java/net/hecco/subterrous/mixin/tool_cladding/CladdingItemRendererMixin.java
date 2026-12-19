package net.hecco.subterrous.mixin.tool_cladding;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.hecco.subterrous.definition.client.cladding.CladdingItemModelHandler;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import java.util.Optional;

@Mixin(ItemRenderer.class)
public abstract class CladdingItemRendererMixin {

    @Shadow protected abstract void renderModelLists(BakedModel model, ItemStack stack, int combinedLight, int combinedOverlay, PoseStack poseStack, VertexConsumer buffer);

    @ModifyArgs(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;renderModelLists(Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemStack;IILcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V"))
    private void subterrous$claddingEffects(Args args) {
        ItemStack itemStack = args.get(1);

        if (itemStack.has(STComponents.TOOL_CLADDING.get())) {
            if (itemStack.get(STComponents.TOOL_CLADDING.get()).material().effects().has(ToolCladdingEffectComponents.GLOW)) {
                args.set(2, 0xF000F0);
            }
//            Optional<BakedModel> overrideModel = CladdingItemModelHandler.getCladdingOverrideEffectModel(itemStack);
//            if (overrideModel.isPresent()) {
//                args.set(0, overrideModel.get());
//            }
        }


    }

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/ItemRenderer;renderModelLists(Lnet/minecraft/client/resources/model/BakedModel;Lnet/minecraft/world/item/ItemStack;IILcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;)V", shift = At.Shift.AFTER))
    private void subterrous$renderCladdings(ItemStack itemStack, ItemDisplayContext displayContext, boolean leftHand, PoseStack poseStack, MultiBufferSource bufferSource, int combinedLight, int combinedOverlay, BakedModel model, CallbackInfo ci, @Local VertexConsumer vertexconsumer) {
        if (itemStack.has(STComponents.TOOL_CLADDING.get()) && itemStack.is(STTags.ItemTags.CLADDABLE_TOOLS)) {

            Optional<BakedModel> claddingModel = CladdingItemModelHandler.getCladdingModel(itemStack, model);
            if (claddingModel != null) {
                claddingModel.ifPresent(bakedModel -> renderModelLists(
                        bakedModel,
                        itemStack,
                        CladdingItemModelHandler.shouldGlow(itemStack, combinedLight),
                        combinedOverlay,
                        poseStack,
                        vertexconsumer)
                );
            }

//            Optional<BakedModel> overlayEffectModel = CladdingItemModelHandler.getCladdingOverlayEffectModel(itemStack);
//            if (overlayEffectModel != null) {
//                overlayEffectModel.ifPresent(bakedModel -> renderModelLists(
//                        overlayEffectModel.get(),
//                        itemStack,
//                        CladdingItemModelHandler.shouldGlow(itemStack, combinedLight),
//                        combinedOverlay,
//                        poseStack,
//                        vertexconsumer)
//                );
//            }
        }
    }

}
