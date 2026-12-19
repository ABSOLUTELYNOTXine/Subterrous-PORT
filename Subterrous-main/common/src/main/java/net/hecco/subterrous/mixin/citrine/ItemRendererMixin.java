package net.hecco.subterrous.mixin.citrine;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.FastColor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @Shadow public abstract void render(ItemStack itemStack, ItemDisplayContext displayContext, boolean leftHand, PoseStack poseStack, MultiBufferSource bufferSource, int combinedLight, int combinedOverlay, BakedModel model);

    @Inject(method = "renderStatic(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;ZLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/world/level/Level;III)V", at = @At("HEAD"), cancellable = true)
    public void subterrous$renderSunGlasses(LivingEntity entity, ItemStack stack, ItemDisplayContext displayContext, boolean leftHand, PoseStack poseStack, MultiBufferSource bufferSource, Level level, int combinedLight, int combinedOverlay, int seed, CallbackInfo ci) {
        if (stack.is(STItems.CITRINE_SPECTACLES.get()) && displayContext == ItemDisplayContext.HEAD) {
            BakedModel model = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("citrine_spectacles_head_frame")));
            BakedModel lensModel = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("citrine_spectacles_head_lenses")));
            int i = stack.getComponents().getOrDefault(STComponents.SUN_CHARGE.get(), 0);
            if (i == 0) {
                lensModel = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(Subterrous.id("citrine_spectacles_head_lenses_depleted")));
            }
            if (entity instanceof Player player && (player.getGameProfile().getId().toString().equals("1cedf927-5c8f-4650-95e9-808fc8f94d00") || player.getGameProfile().getId().toString().equals("abb421d6-af98-4f57-a746-d082cb5cda37"))) {
                poseStack.pushPose();
                poseStack.translate(0.0D, -0.13D, 0.0D);
            }

            render(stack, displayContext, leftHand, poseStack, bufferSource, combinedLight, combinedOverlay, model);
            render(stack, displayContext, leftHand, poseStack, bufferSource, i != 0 ? FastColor.ARGB32.lerp((float) Math.clamp(i, 0, 32) /32, combinedLight, 0xF000F0) : combinedLight, combinedOverlay, lensModel);

            if (entity instanceof Player player && (player.getGameProfile().getId().toString().equals("1cedf927-5c8f-4650-95e9-808fc8f94d00") || player.getGameProfile().getId().toString().equals("abb421d6-af98-4f57-a746-d082cb5cda37"))) {
                poseStack.popPose();
            }
            ci.cancel();
        }
    }
}
