package net.hecco.subterrous.mixin.bulwark;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.definition.entity.bulwark.BulwarkAnimations;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ItemInHandRenderer.class)
public abstract class ItemInHandRendererMixin {
    @Shadow protected abstract void applyItemArmAttackTransform(PoseStack poseStack, HumanoidArm hand, float swingProgress);

    @WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 4))
    private void subterrous$bulwarkDeployAnimation(ItemInHandRenderer instance, PoseStack poseStack, HumanoidArm hand, float equippedProg, Operation<Void> original, @Local(argsOnly = true, ordinal = 0) float partialTicks, @Local(argsOnly = true, ordinal = 2) float swingProgress, @Local(argsOnly = true)AbstractClientPlayer player, @Local(argsOnly = true) ItemStack stack) {
        original.call(instance, poseStack, hand, equippedProg);
        if (stack.getItem() instanceof BulwarkItem) {
            BulwarkAnimations.render1stPersonHoist(instance, poseStack, hand, equippedProg, player, stack, partialTicks);
            BulwarkAnimations.render1stPersonCooldown(instance, poseStack, hand, equippedProg, player, stack, partialTicks);
            applyItemArmAttackTransform(poseStack, hand, swingProgress);
        }
    }

    @WrapOperation(method = "renderArmWithItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V", ordinal = 8))
    private void subterrous$bulwarkCooldownAnimation(ItemInHandRenderer instance, PoseStack poseStack, HumanoidArm hand, float equippedProg, Operation<Void> original, @Local(argsOnly = true, ordinal = 0) InteractionHand interactionHand, @Local(argsOnly = true, ordinal = 0) float partialTicks, @Local(argsOnly = true, ordinal = 2) float swingProgress, @Local(argsOnly = true)AbstractClientPlayer player, @Local(argsOnly = true) ItemStack stack) {
        original.call(instance, poseStack, hand, equippedProg);
        if (stack.getItem() instanceof BulwarkItem) {
            BulwarkAnimations.render1stPersonCooldown(instance, poseStack, hand, equippedProg, player, stack, partialTicks);
            applyItemArmAttackTransform(poseStack, hand, swingProgress);
        }
        if (player.isUsingItem() && player.getUseItemRemainingTicks() > 0 && player.getUsedItemHand() != interactionHand) {
            ItemStack bulwark = player.getItemInHand(player.getUsedItemHand());
            if (bulwark.getItem() instanceof BulwarkItem) {
                BulwarkAnimations.render1stPersonOtherHandMove(instance, poseStack, hand, equippedProg, player, bulwark, partialTicks);
            }
        }
    }
}
