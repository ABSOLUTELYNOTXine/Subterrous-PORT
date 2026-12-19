package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.definition.entity.sparkslime.Sparkslime;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.frog.Frog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Frog.class)
public abstract class FrogMixin {
    @Inject(method = "canEat", at = @At("HEAD"), cancellable = true)
    private static void subterrous$sparkslimeCheck(LivingEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof Sparkslime slime) {
            if (slime.getSize() != 1) {
                cir.setReturnValue(false);
            }
        }
    }
}
