package net.hecco.subterrous.mixin.transponder_compass.compat;

import net.hecco.subterrous.definition.entity.transponder_compass.compat.HamsterEntityAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Invoker;

@Pseudo
@Mixin(targets = "com.ninni.spawn.server.entity.mob.mammal.Hamster", remap = false)
public interface HamsterMixin extends HamsterEntityAccessor {
    @Invoker("isStanding")
    boolean subterrous$isStanding();
}
