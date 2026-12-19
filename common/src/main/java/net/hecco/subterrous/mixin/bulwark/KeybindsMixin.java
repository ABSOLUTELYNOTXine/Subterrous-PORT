package net.hecco.subterrous.mixin.bulwark;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.hecco.subterrous.definition.networking.c2s.BulwarkBashPayload;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import static net.hecco.subterrous.definition.item.BulwarkItem.START_BLOCKING;

@Mixin(Minecraft.class)
public abstract class KeybindsMixin {
    @Shadow @Final public Options options;

    @Shadow @Nullable
    public LocalPlayer player;

    @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"))
    private boolean subterrous$bulwarkBashKeybind(KeyMapping instance, Operation<Boolean> original) {
        boolean call = original.call(instance);
        if (call && instance == options.keyAttack && this.player != null) {
            if (this.player.isUsingItem()) {
                ItemStack stack = player.getUseItem();
                if (!stack.isEmpty() && stack.getItem() instanceof BulwarkItem) {
                    InteractionHand hand = null;
                    int charged = stack.getUseDuration(player) - player.getUseItemRemainingTicks();
                    if (player.getItemInHand(InteractionHand.MAIN_HAND).is(stack.getItem())) {
                        hand = InteractionHand.MAIN_HAND;
                    } else if (player.getItemInHand(InteractionHand.OFF_HAND).is(stack.getItem())) {
                        hand = InteractionHand.OFF_HAND;
                    }
                    if (charged > START_BLOCKING.getAsInt()-4 && hand != null) {
                        subterrous$bulwarkBash(stack, hand);
                        return true;
                    } else if (hand == InteractionHand.MAIN_HAND) {
                        return false;
                    }
                }
            }
        }
        return call;
    }

    @Unique
    private void subterrous$bulwarkBash(ItemStack stack, InteractionHand hand) {
        if (!player.getCooldowns().isOnCooldown(stack.getItem())) {
            NLServices.NETWORK.sendToServer(new BulwarkBashPayload(stack, hand));
        }
    }
}
