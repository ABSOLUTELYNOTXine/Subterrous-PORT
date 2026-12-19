package net.hecco.subterrous.mixin.misc;

import net.minecraft.world.entity.animal.axolotl.Axolotl;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

@Debug(export = true)
@Mixin(Axolotl.Variant.class)
public abstract class AxolotlMixin {
    @SuppressWarnings("InvokerTarget")
    @Invoker("<init>")
    private static Axolotl.Variant newAxolotlVariant(String internalName, int ordinal, int id, String name, boolean common) {
        throw new AssertionError();
    }

    @SuppressWarnings("ShadowTarget")
    @Shadow
    private static @Final
    @Mutable
    Axolotl.Variant[] $VALUES;

    @Inject(method = "<clinit>", at = @At(
            value = "FIELD",
            opcode = 179,
            target = "Lnet/minecraft/world/entity/animal/axolotl/Axolotl$Variant;$VALUES:[Lnet/minecraft/world/entity/animal/axolotl/Axolotl$Variant;",
            shift = At.Shift.AFTER))
    private static void subterrous$addAxolotlVariants(CallbackInfo ci) {
        var values = new ArrayList<>(Arrays.asList($VALUES));
        var last = values.getLast();
        var i = 1;

        var st_dark = newAxolotlVariant(
                "SUBTERROUS_DARK",
                last.ordinal() + i,
                last.getId() + i,
                "subterrous_dark",
                true
        );
        values.add(st_dark);
        i++;
        var st_light = newAxolotlVariant(
                "SUBTERROUS_LIGHT",
                last.ordinal() + i,
                last.getId() + i,
                "subterrous_light",
                true
        );
        values.add(st_light);
        i++;
        var st_lime = newAxolotlVariant(
                "SUBTERROUS_LIME",
                last.ordinal() + i,
                last.getId() + i,
                "subterrous_lime",
                true
        );
        values.add(st_lime);
        i++;
        var st_copper = newAxolotlVariant(
                "SUBTERROUS_COPPER",
                last.ordinal() + i,
                last.getId() + i,
                "subterrous_copper",
                true
        );
        values.add(st_copper);
        i++;
        var st_axanthic = newAxolotlVariant(
                "SUBTERROUS_AXANTHIC",
                last.ordinal() + i,
                last.getId() + i,
                "subterrous_axanthic",
                true
        );
        values.add(st_axanthic);
        i++;
        var st_melanoid = newAxolotlVariant(
                "SUBTERROUS_MELANOID",
                last.ordinal() + i,
                last.getId() + i,
                "subterrous_melanoid",
                true
        );
        values.add(st_melanoid);
        i++;

        $VALUES = values.toArray(new Axolotl.Variant[0]);
    }
}
