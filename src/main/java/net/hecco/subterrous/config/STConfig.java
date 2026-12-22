package net.hecco.subterrous.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class STConfig {
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final ForgeConfigSpec.BooleanValue COLORED_LICHENS_GENERATE;
    public static final ForgeConfigSpec.BooleanValue CONFERVA_CAN_GENERATE;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("generation");
        COLORED_LICHENS_GENERATE = builder
                .comment("Allow colored cave lichen variants to generate in temperature-matched biomes.")
                .worldRestart()
                .define("colored_lichens_generate", true);
        CONFERVA_CAN_GENERATE = builder
                .comment("Allow Conferva patches to generate in lush caves.")
                .worldRestart()
                .define("conferva_can_generate", true);
        builder.pop();
        COMMON_SPEC = builder.build();
    }

    private STConfig() {
    }
}
