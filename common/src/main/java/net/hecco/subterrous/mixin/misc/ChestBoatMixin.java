package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.registry.content.STBoats;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.entity.vehicle.ChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestBoat.class)
public abstract class ChestBoatMixin extends Boat {
    public ChestBoatMixin(EntityType<? extends Boat> type, Level level) { super(type, level); }

    @Inject(at = @At(value = "RETURN"), method = "getDropItem", cancellable = true)
    public void subterrous$getDropItem(CallbackInfoReturnable<Item> cir) {
        if (this.getVariant() == STBoats.ROOTWOOD) {
            cir.setReturnValue(STItems.ROOTWOOD_CHEST_BOAT.get());
        }
        if (this.getVariant() == STBoats.VIRID) {
            cir.setReturnValue(STItems.VIRID_CHEST_BOAT.get());
        }
    }
}
