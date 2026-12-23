package net.hecco.subterrous.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class STConfig {
    public static final ForgeConfigSpec COMMON_SPEC;
    public static final ForgeConfigSpec CLIENT_SPEC;
    public static final ForgeConfigSpec.BooleanValue LUCENT_GLASS_GLOW_RENDERING;
    public static final ForgeConfigSpec.IntValue LUCENT_GLASS_GLOW_RENDER_DISTANCE;
    public static final ForgeConfigSpec.BooleanValue COLORED_LICHENS_GENERATE;
    public static final ForgeConfigSpec.BooleanValue CONFERVA_CAN_GENERATE;
    public static final ForgeConfigSpec.BooleanValue OVERHAULED_LUSH_CAVES_VEGETATION;
    public static final ForgeConfigSpec.BooleanValue AZALEA_LILIES_CAN_GENERATE;
    public static final ForgeConfigSpec.BooleanValue ARKOSE_STRATA_CAN_GENERATE;
    public static final ForgeConfigSpec.BooleanValue CITRINE_GEODES_CAN_GENERATE;
    public static final ForgeConfigSpec.BooleanValue AMETRINE_GEODES_CAN_GENERATE;
    public static final ForgeConfigSpec.BooleanValue BUDDING_AMETRINE_CAN_CONVERT;
    public static final ForgeConfigSpec.BooleanValue GLIMMERING_ROSEBUD_CAN_GENERATE;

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
        OVERHAULED_LUSH_CAVES_VEGETATION = builder
                .comment("Allow the custom azalea vegetation patches to generate in lush caves.")
                .worldRestart()
                .define("overhauled_lush_caves_vegetation", true);
        AZALEA_LILIES_CAN_GENERATE = builder
                .comment("Allow colored azalea lilies to generate in lush caves.")
                .worldRestart()
                .define("azalea_lilies_can_generate", true);
        ARKOSE_STRATA_CAN_GENERATE = builder
                .comment("Allow arkose strata to generate in dripstone caves.")
                .worldRestart()
                .define("dripstone_caves_arkose_strata_can_generate", true);
        builder.pop();

        builder.push("amethyst_and_citrine");
        CITRINE_GEODES_CAN_GENERATE = builder
                .comment("Allow citrine geodes to generate in Subterrous caves.")
                .worldRestart()
                .define("citrine_geodes_can_generate", true);
        AMETRINE_GEODES_CAN_GENERATE = builder
                .comment("Allow ametrine geodes to generate in Subterrous caves.")
                .worldRestart()
                .define("ametrine_geodes_can_generate", true);
        BUDDING_AMETRINE_CAN_CONVERT = builder
                .comment("Allow budding ametrine to convert nearby amethyst and citrine blocks.")
                .worldRestart()
                .define("budding_ametrine_can_convert", false);
        builder.pop();

        builder.push("citrine_roses");
        GLIMMERING_ROSEBUD_CAN_GENERATE = builder
                .comment("Allow glimmering rosebuds to generate in lush caves.")
                .worldRestart()
                .define("glimmering_rosebud_can_generate", true);
        builder.pop();
        COMMON_SPEC = builder.build();

        ForgeConfigSpec.Builder clientBuilder = new ForgeConfigSpec.Builder();
        clientBuilder.push("rendering");
        LUCENT_GLASS_GLOW_RENDERING = clientBuilder
                .comment("Enable the additional near-camera glow pass for Lucent Glass.")
                .define("lucent_glass_glow_rendering", true);
        LUCENT_GLASS_GLOW_RENDER_DISTANCE = clientBuilder
                .comment("Maximum distance at which Lucent Glass uses its additional glow pass.")
                .defineInRange("lucent_glass_glow_render_distance", 128, 16, 256);
        clientBuilder.pop();
        CLIENT_SPEC = clientBuilder.build();
    }

    private STConfig() {
    }
}
