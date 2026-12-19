package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.registry.misc.STTerrainAdjustmentTypes;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

@Debug(export = true)
@Mixin(TerrainAdjustment.class)
public abstract class TerrainAdjustmentMixin {
    @SuppressWarnings("InvokerTarget")
    @Invoker("<init>")
    private static TerrainAdjustment newTerrainAdjustmentType(String internalName, int ordinal, String name) {
        throw new AssertionError();
    }

    @SuppressWarnings("ShadowTarget")
    @Shadow
    private static @Final
    @Mutable
    TerrainAdjustment[] $VALUES;

    @Inject(method = "<clinit>", at = @At(
            value = "FIELD",
            opcode = 179,
            target = "Lnet/minecraft/world/level/levelgen/structure/TerrainAdjustment;$VALUES:[Lnet/minecraft/world/level/levelgen/structure/TerrainAdjustment;",
            shift = At.Shift.AFTER))
    private static void subterrous$addTerrainAdjustmentTypes(CallbackInfo ci) {
        var types = new ArrayList<>(Arrays.asList($VALUES));
        var last = types.getLast();
        var i = 1;

        var st_beard_thinner = newTerrainAdjustmentType(
                "SUBTERROUS_BEARD_THINNER",
                last.ordinal() + i,
                "subterrous_beard_thinner"
        );
        STTerrainAdjustmentTypes.BEARD_THINNER = st_beard_thinner;
        types.add(st_beard_thinner);
        i++;
        $VALUES = types.toArray(new TerrainAdjustment[0]);
    }
}
