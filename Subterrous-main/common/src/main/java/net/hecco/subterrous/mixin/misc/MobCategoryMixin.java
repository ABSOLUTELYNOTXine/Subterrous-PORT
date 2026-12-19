package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.registry.misc.STEntityRegistries;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.minecraft.world.entity.MobCategory;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Arrays;

@Mixin(MobCategory.class)
public abstract class MobCategoryMixin {
    @Invoker("<init>")
    private static MobCategory subterrous$init(String id, int ordinal, String name, int max, boolean isFriendly, boolean isPersistent, int despawnDistance) {
        throw new AssertionError();
    }

    @Mutable
    @Shadow
    @Final
    private static MobCategory[] $VALUES;

    @Inject(method = "<clinit>", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/MobCategory;$VALUES:[Lnet/minecraft/world/entity/MobCategory;", shift = At.Shift.AFTER))
    private static void subterrous$clinit(CallbackInfo ci) {
        var categories = new ArrayList<>(Arrays.asList($VALUES));
        var last = categories.get(categories.size() - 1);
        int i = 1;

        var ERYTHMITE_ST = subterrous$init(STEntityRegistries.MobCategories.ERYTHMITE_ST, last.ordinal() + i, "erythmite_st",
                15, true, false, 48);
        categories.add(ERYTHMITE_ST);

        $VALUES = categories.toArray(new MobCategory[0]);
    }
}