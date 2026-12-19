package net.hecco.subterrous.mixin.minecart;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.util.STMinecartTypes;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

@Mixin(AbstractMinecart.Type.class)
public class MinecartTypeMixin
{
    @SuppressWarnings("InvokerTarget")
    @Invoker("<init>")
    private static AbstractMinecart.Type newType(String internalName, int ordinal) {
        throw new AssertionError();
    }

    @SuppressWarnings("ShadowTarget")
    @Shadow private static @Final @Mutable AbstractMinecart.Type[] $VALUES;

    @Inject(method = "<clinit>", at = @At(value = "FIELD", opcode = 179, target = "Lnet/minecraft/world/entity/vehicle/AbstractMinecart$Type;$VALUES:[Lnet/minecraft/world/entity/vehicle/AbstractMinecart$Type;", shift = At.Shift.AFTER))
    private static void st$customMinecarts(CallbackInfo ci) {
        var types = new ArrayList<>(Arrays.asList($VALUES));
        var last = types.get(types.size() - 1);
        var i = 1;

        var st_dnt = newType(
                "SUBTERROUS_DNT",
                last.ordinal() + i
        );
        STMinecartTypes.DNT = st_dnt;
        types.add(st_dnt);
        i++;

        $VALUES = types.toArray(new AbstractMinecart.Type[0]);
    }
}
