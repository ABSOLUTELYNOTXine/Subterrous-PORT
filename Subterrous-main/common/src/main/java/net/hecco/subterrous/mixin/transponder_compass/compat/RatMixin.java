package net.hecco.subterrous.mixin.transponder_compass.compat;

import net.hecco.subterrous.definition.entity.transponder_compass.compat.HamsterEntityAccessor;
import net.hecco.subterrous.definition.entity.transponder_compass.compat.RatEntityAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@Mixin(targets = "com.teamabnormals.caverns_and_chasms.common.entity.animal.rat.Rat", remap = false)
public interface RatMixin extends RatEntityAccessor {
    @Invoker("isSitting")
    boolean subterrous$isSitting();
}
