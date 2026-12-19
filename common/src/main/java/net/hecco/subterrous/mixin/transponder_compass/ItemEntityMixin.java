package net.hecco.subterrous.mixin.transponder_compass;

import net.hecco.subterrous.definition.component.TransponderTracker;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Shadow public abstract ItemStack getItem();

    @Shadow public abstract void setItem(ItemStack stack);

    @Inject(method = "tick", at = @At("HEAD"))
    private void subterrous$transponderCompassLogic(CallbackInfo ci) {
        if (getItem().has(STComponents.TRANSPONDER_FREQUENCY.get())) {
            Level level = ((ItemEntity)(Object)this).level();
            if (!level.isClientSide() && level.getGameTime() % 40 == 0) {
                ItemStack newStack = getItem().copy();
                TransponderTracker transponderTracker = newStack.get(STComponents.TRANSPONDER_TRACKER.get());
                if (transponderTracker == null) {
                    transponderTracker = new TransponderTracker(Optional.empty());
                    newStack.set(STComponents.TRANSPONDER_TRACKER.get(), transponderTracker);
                }
                TransponderTracker transponderTracker1 = transponderTracker.tick((ServerLevel) level, newStack, newStack.get(STComponents.TRANSPONDER_FREQUENCY.get()), null);
                if (transponderTracker1 != transponderTracker) {
                    newStack.set(STComponents.TRANSPONDER_TRACKER.get(), transponderTracker1);
                }
                setItem(newStack);
            }
        }
    }
}
