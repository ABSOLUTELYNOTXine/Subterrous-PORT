package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.effect.RedFeverEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import java.util.function.Supplier;

public class STEffects {

    public static final Holder<MobEffect> RED_FEVER = registerStatusEffect("red_fever", () -> new RedFeverEffect(MobEffectCategory.HARMFUL).setBlendDuration(32));

    private static Holder<MobEffect> registerStatusEffect(String name, Supplier<MobEffect> statusEffect) {
        return NLServices.REGISTRY.registerForHolder(Subterrous.MOD_ID, name, BuiltInRegistries.MOB_EFFECT, statusEffect);
    }

    public static void register() {}
}
