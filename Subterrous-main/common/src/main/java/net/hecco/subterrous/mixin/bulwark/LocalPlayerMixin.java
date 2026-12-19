package net.hecco.subterrous.mixin.bulwark;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.client.player.Input;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import static net.hecco.subterrous.definition.item.BulwarkItem.START_BLOCKING;

@Mixin(LocalPlayer.class)
public class LocalPlayerMixin {
    @Shadow public Input input;

    @Shadow protected int sprintTriggerTime;

    @WrapOperation(method = "aiStep", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isUsingItem()Z"))
    private boolean subterrous$removeBulwarkChannelSlow(LocalPlayer instance, Operation<Boolean> original) {
        Boolean call = original.call(instance);
        if (call && instance.getUseItem().getItem() instanceof BulwarkItem) {
            int charged = instance.getUseItem().getUseDuration(instance) - instance.getUseItemRemainingTicks();
            Input input = this.input;
            if (charged > START_BLOCKING.getAsInt()-4) {
                input.leftImpulse *= 0.1F;
                input.forwardImpulse *= 0.1F;
            } else {
                input.leftImpulse *= 0.6F;
                input.forwardImpulse *= 0.6F;
            }
            this.sprintTriggerTime = 0;
            return false;
        }
        return call;
    }
}
