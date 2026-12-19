package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnderMan.class)
public abstract class EndermanMixin {
    @Inject(method = "isLookingAtMe", at = @At("HEAD"), cancellable = true)
    private void subterrous$isLookingAtMe(Player player, CallbackInfoReturnable<Boolean> cir) {
        if (player.getInventory().getArmor(3).is(STBlocks.MIASMER_HEAD.get().asItem())) {
            cir.setReturnValue(false);
            cir.cancel();
        }
    }
}
