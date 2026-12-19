package net.hecco.subterrous.registry.misc;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.attribute.PercentageRangedAttribute;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

import java.util.function.Supplier;

public class STAttributes {
    public static final Holder<Attribute> GENERIC_BUOYANCY = register("generic.buoyancy_modifier",
            () -> new RangedAttribute("attribute.subterrous.buoyancy_modifier", 0, -1024.0, 1024.0)
                    .setSyncable(true));

    public static final Holder<Attribute> GENERIC_SPRINT_SPEED = register("generic.sprint_speed",
            () -> new PercentageRangedAttribute("attribute.subterrous.sprint_speed", 0, -1, 1024.0)
                    .setSyncable(true));

    public static final Holder<Attribute> GENERIC_HARDNESS_NEGATION = register("generic.hardness_negation",
            () -> new PercentageRangedAttribute("attribute.subterrous.hardness_negation", 0, -1024.0, 1024.0,
                    100.0D, true).setSyncable(true));

    public static final Holder<Attribute> GENERIC_HEALTH_NEGATION = register("generic.health_negation",
            () -> new PercentageRangedAttribute("attribute.subterrous.health_negation", 0, -1024.0, 1024.0,
                    100.0D, true).setSyncable(true));

    private static Holder<Attribute> register(String id, Supplier<Attribute> attribute) {
        return NLServices.REGISTRY.registerForHolder(Subterrous.MOD_ID, id, BuiltInRegistries.ATTRIBUTE, attribute);
    }

    public static void register() {
    }
}
