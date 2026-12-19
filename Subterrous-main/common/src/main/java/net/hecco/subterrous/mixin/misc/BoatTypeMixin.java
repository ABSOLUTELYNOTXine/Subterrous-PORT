package net.hecco.subterrous.mixin.misc;

import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

@Debug(export = true)
@Mixin(Boat.Type.class)
public abstract class BoatTypeMixin {
    @SuppressWarnings("InvokerTarget")
    @Invoker("<init>")
    private static Boat.Type newBoatType(String internalName, int ordinal, Block planks, String name) {
        throw new AssertionError();
    }

    @SuppressWarnings("ShadowTarget")
    @Shadow
    private static @Final
    @Mutable
    Boat.Type[] $VALUES;

    @Inject(method = "<clinit>", at = @At(
            value = "FIELD",
            opcode = 179,
            target = "Lnet/minecraft/world/entity/vehicle/Boat$Type;$VALUES:[Lnet/minecraft/world/entity/vehicle/Boat$Type;",
            shift = At.Shift.AFTER))
    private static void subterrous$addBoatTypes(CallbackInfo ci) {
        var boats = new ArrayList<>(Arrays.asList($VALUES));
        var last = boats.getLast();
        var i = 1;

        var st_rootwood = newBoatType(
                "SUBTERROUS_ROOTWOOD",
                last.ordinal() + i,
                Blocks.OAK_PLANKS,
                "subterrous_rootwood"
        );
        boats.add(st_rootwood);
        i++;
        var st_virid = newBoatType(
                "SUBTERROUS_VIRID",
                last.ordinal() + i,
                Blocks.OAK_PLANKS,
                "subterrous_virid"
        );
        boats.add(st_virid);
        i++;
        $VALUES = boats.toArray(new Boat.Type[0]);
    }
}
