package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.registry.content.STBoats;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Boat.class)
public abstract class BoatMixin {
    @Shadow
    public abstract Boat.Type getVariant();

    @Inject(at = @At(value = "RETURN"), method = "getDropItem", cancellable = true)
    public void subterrous$getDropItem(CallbackInfoReturnable<Item> cir) {
        if (this.getVariant() == STBoats.ROOTWOOD) {
            cir.setReturnValue(STItems.ROOTWOOD_BOAT.get());
        }
        if (this.getVariant() == STBoats.VIRID) {
            cir.setReturnValue(STItems.VIRID_BOAT.get());
        }
    }
}