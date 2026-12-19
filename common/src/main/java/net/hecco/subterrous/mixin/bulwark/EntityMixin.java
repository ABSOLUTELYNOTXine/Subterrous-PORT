package net.hecco.subterrous.mixin.bulwark;

import net.hecco.subterrous.definition.entity.bulwark.BulwarkEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "canCollideWith", at = @At(value = "HEAD"), cancellable = true)
    private void subterrous$bulwarkSelfCollisionFix(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof BulwarkEntity bulwark) {
            if (((Entity)(Object)this) instanceof LivingEntity livingEntity) {
                if (bulwark.getOwnerId() != -1 && bulwark.getOwnerId() == livingEntity.getId()) {
                    cir.setReturnValue(false);
                    cir.cancel();
                }
            }
        }
    }
}
