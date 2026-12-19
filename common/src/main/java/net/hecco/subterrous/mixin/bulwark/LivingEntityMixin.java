package net.hecco.subterrous.mixin.bulwark;

import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.hecco.subterrous.definition.item.BulwarkItem.START_BLOCKING;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Shadow public abstract boolean isUsingItem();

    @Shadow public abstract ItemStack getUseItem();

    @Shadow public abstract int getUseItemRemainingTicks();

    @Inject(method = "isDamageSourceBlocked", at = @At("HEAD"), cancellable = true)
    private void subterrous$considerBulwarkChannel(DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
        if (isUsingItem() && getUseItem().getItem() instanceof BulwarkItem) {
            int charged = getUseItem().getUseDuration(((LivingEntity) (Object)this)) - getUseItemRemainingTicks();
            if (charged < START_BLOCKING.getAsInt()-4) {
                cir.setReturnValue(false);
                cir.cancel();
            }
        }
    }
}
