package net.hecco.subterrous.registry.misc;

import net.hecco.subterrous.definition.config.enums.StopwatchDisplayMode;
import net.hecco.subterrous.platform.Services;
import net.minecraft.world.item.DyeColor;

import java.util.ArrayList;
import java.util.List;

public class STConfiguration {
    //todo wolfram max hp % as damage (+ a second config for the reduction version)
    //todo wolfram max hp % as damage cap config, maybe? (default false but great for mods that dont want their 1000hp boss to be progression skipped, relying on immune tag is tough cuz most devs will ignore most other mod's tags)
    public static void register() {
        //COMMON
        String GENERATION_CATEGORY = Services.CONFIG.createCategory("generation", true, false, new ArrayList<>(), new ArrayList<>(List.of())); //Categories need to be created before the entries are, to ensure that they are correctly displayed in config viewers
//        Services.CONFIG.registerBoolConfigValue(GENERATION_CATEGORY, "redstoneCavesCanGenerate", "redstone_caves_can_generate", true, true);
//        Services.CONFIG.registerBoolConfigValue(GENERATION_CATEGORY, "rootwoodThicketCanGenerate", "rootwood_thicket_can_generate", true, true);
        Services.CONFIG.registerBoolConfigValue(GENERATION_CATEGORY, "removeSmallGlowLichenGrowths", "remove_small_glow_lichen_growths", true, false);
        Services.CONFIG.registerBoolConfigValue(GENERATION_CATEGORY, "coloredLichensGenerate", "colored_lichens_generate", true, true);
        Services.CONFIG.registerBoolConfigValue(GENERATION_CATEGORY, "grusReplacesDeepslateGravel", "grus_replaces_deepslate_gravel", true, false);
        Services.CONFIG.registerBoolConfigValue(GENERATION_CATEGORY, "dripstoneCavesArkoseStrataCanGenerate", "dripstone_caves_arkose_strata_can_generate", true, true);

        String REDSTONE_CATEGORY = Services.CONFIG.createCategory("redstone", true, false, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerBoolConfigValue(REDSTONE_CATEGORY, "redstoneHeartPulses", "redstone_heart_pulses", true, false);
        Services.CONFIG.registerIntConfigValue(REDSTONE_CATEGORY, "redstoneNodeRange", "redstone_node_range", 7, 63, 15, false);
        Services.CONFIG.registerIntConfigValue(REDSTONE_CATEGORY, "transponderCompassUpdateInterval", "transponder_compass_update_interval", 1, 200, 15, false);
        Services.CONFIG.registerIntConfigValue(REDSTONE_CATEGORY, "transponderCompassPetRadius", "transponder_compass_pet_radius", 1, 2048, 512, false);
        Services.CONFIG.registerIntConfigValue(REDSTONE_CATEGORY, "ledgerNodeQueryRadius", "ledger_node_query_radius", 1, 64, 16, false);
        Services.CONFIG.registerIntConfigValue(REDSTONE_CATEGORY, "ledgerNodeQueryLimit", "ledger_node_query_limit", 1, 256, 64, false);

        String LUSH_CAVES_CATEGORY = Services.CONFIG.createCategory("lush_caves", true, false, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "viridWoodAzaleaTrees", "virid_wood_azalea_trees", true, false);
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "overhauledLushCavesVegetation", "overhauled_lush_caves_vegetation", true, true);
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "whiteYellowAzaleasCanGenerate", "white_yellow_azaleas_can_generate", true, false);
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "azaleaLiliesCanGenerate", "azalea_lilies_can_generate", true, true);
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "confervaCanGenerate", "conferva_can_generate", true, true);
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "azaleaCollisionChanges", "azalea_collision_changes", true, false);
        Services.CONFIG.registerBoolConfigValue(LUSH_CAVES_CATEGORY, "bigDripleafCollisionChanges", "big_dripleaf_collision_changes", true, false);

        String AMETHYST_AND_CITRINE_CATEGORY = Services.CONFIG.createCategory("amethyst_and_citrine", true, false, new ArrayList<>(), new ArrayList<>(List.of("citrine_spectacles", "lucent_glass", "citrine_roses")));
        Services.CONFIG.registerBoolConfigValue(AMETHYST_AND_CITRINE_CATEGORY, "citrineGeodesCanGenerate", "citrine_geodes_can_generate", true, true);
        Services.CONFIG.registerBoolConfigValue(AMETHYST_AND_CITRINE_CATEGORY, "ametrineGeodesCanGenerate", "ametrine_geodes_can_generate", true, true);
        Services.CONFIG.registerBoolConfigValue(AMETHYST_AND_CITRINE_CATEGORY, "buddingAmetrineCanConvert", "budding_ametrine_can_convert", true, false);

        String CITRINE_SPECTACLES_CATEGORY = Services.CONFIG.createCategory("citrine_spectacles", true, false, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerIntConfigValue(CITRINE_SPECTACLES_CATEGORY, "citrineSpectaclesMaxCharge", "citrine_spectacles_max_charge", 16, 640, 256, true);

        String CITRINE_ROSE_CATEGORY = Services.CONFIG.createCategory("citrine_roses", true, false, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerBoolConfigValue(CITRINE_ROSE_CATEGORY, "glimmeringRosebudCanGenerate", "glimmering_rosebud_can_generate", true, false);
        Services.CONFIG.registerIntConfigValue(CITRINE_ROSE_CATEGORY, "citrineRoseRadius", "citrine_rose_radius", 0, 48, 16, false);
        Services.CONFIG.registerIntConfigValue(CITRINE_ROSE_CATEGORY, "citrineRoseChargeDepletionChance", "citrine_rose_charge_depletion_chance", 0, 100, 10, false);

        String MISC_CATEGORY = Services.CONFIG.createCategory("misc", true, false, new ArrayList<>(), new ArrayList<>(List.of("throwing_picks", "bulwarks")));
        Services.CONFIG.registerBoolConfigValue(MISC_CATEGORY, "moreWaterLavaStoneGeneration", "more_water_lava_stone_generation", true, true);
        Services.CONFIG.registerEnumConfigValue(MISC_CATEGORY, "stopwatchTimeDisplayMode", "stopwatch_time_display_mode", StopwatchDisplayMode.class, StopwatchDisplayMode.SECONDS, false);

        String THROWING_PICKS_CATEGORY = Services.CONFIG.createCategory("throwing_picks", true, false, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerIntConfigValue(THROWING_PICKS_CATEGORY, "throwingPickCooldownAmount", "throwing_pick_cooldown_amount", 0, 40, 15, false);
        Services.CONFIG.registerIntConfigValue(THROWING_PICKS_CATEGORY, "throwingPickThrowDistance", "throwing_pick_throw_distance", 5, 25, 13, false);
        Services.CONFIG.registerIntConfigValue(THROWING_PICKS_CATEGORY, "throwingPickBreakChance", "throwing_pick_break_chance", 0, 100, 0, false);
        Services.CONFIG.registerIntConfigValue(THROWING_PICKS_CATEGORY, "throwingPickMaxTimeInBlock", "throwing_pick_max_time_in_block", 0, 10, 5, false);
        Services.CONFIG.registerBoolConfigValue(THROWING_PICKS_CATEGORY, "throwingPickDirectPickup", "throwing_pick_direct_pickup", false, false);

        String BULWARKS_CATEGORY = Services.CONFIG.createCategory("bulwarks", true, false, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerIntConfigValue(BULWARKS_CATEGORY, "bulwarkDeployTime", "bulwark_deploy_time", 5, 40, 16, false);
        Services.CONFIG.registerIntConfigValue(BULWARKS_CATEGORY, "bulwarkBashCooldown", "bulwark_bash_cooldown", 20, 256, 100, false);
        Services.CONFIG.registerFloatConfigValue(BULWARKS_CATEGORY, "bulwarkBashBaseDamage", "bulwark_bash_base_damage", 0, 20, 3, false);
        Services.CONFIG.registerFloatConfigValue(BULWARKS_CATEGORY, "batteringDamagePerLevel", "battering_damage_per_level", 0, 5, 1.5f, false);

        Services.CONFIG.createCategory("common", false, false, new ArrayList<>(), new ArrayList<>(List.of(
                GENERATION_CATEGORY, REDSTONE_CATEGORY, LUSH_CAVES_CATEGORY, AMETHYST_AND_CITRINE_CATEGORY, MISC_CATEGORY
        )));




        String AMBIENCE_CLIENT_CATEGORY = Services.CONFIG.createCategory("ambience_client", true, true, new ArrayList<>(), new ArrayList<>(List.of(
                "cave_fog"
        )));
        Services.CONFIG.registerBoolConfigValue(AMBIENCE_CLIENT_CATEGORY, "depthWaterColorFade", "depth_water_color_fade", true, false);
        String FOG_CATEGORY = Services.CONFIG.createCategory("cave_fog", true, true, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerBoolConfigValue(FOG_CATEGORY, "caveFogRenders", "cave_fog_renders", true, false);
        Services.CONFIG.registerIntConfigValue(FOG_CATEGORY, "caveFogDensity", "cave_fog_density", 1, 16, 8, false);
        Services.CONFIG.registerBoolConfigValue(FOG_CATEGORY, "lushCavesFog", "lush_caves_fog", true, false);
        Services.CONFIG.registerBoolConfigValue(FOG_CATEGORY, "dripstoneCavesFog", "dripstone_caves_fog", true, false);
        Services.CONFIG.registerBoolConfigValue(FOG_CATEGORY, "deepDarkFog", "deep_dark_fog", true, false);
        Services.CONFIG.registerBoolConfigValue(FOG_CATEGORY, "spectatorCaveFog", "spectator_cave_fog", false, false);

        String REDSTONE_CLIENT_CATEGORY = Services.CONFIG.createCategory("redstone_client", true, true, new ArrayList<>(), new ArrayList<>(List.of(
                "ledgers_client"
        )));
        Services.CONFIG.registerBoolConfigValue(REDSTONE_CLIENT_CATEGORY, "redstoneDustSounds", "redstone_dust_sounds", true, false);
        Services.CONFIG.registerBoolConfigValue(REDSTONE_CLIENT_CATEGORY, "redstoneHeartAmbientParticles", "redstone_heart_ambient_particles", true, false);
        Services.CONFIG.registerBoolConfigValue(REDSTONE_CLIENT_CATEGORY, "redstoneHeartAmbience", "redstone_heart_ambience", true, false);
        Services.CONFIG.registerBoolConfigValue(REDSTONE_CLIENT_CATEGORY, "redstoneCrystalPulseParticles", "redstone_crystal_pulse_particles", true, false);
        Services.CONFIG.registerBoolConfigValue(REDSTONE_CLIENT_CATEGORY, "transponderCompassEntityOutline", "transponder_compass_entity_outline", true, false);

        String LEDGER_CLIENT_CATEGORY = Services.CONFIG.createCategory("ledgers_client", true, true, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerIntConfigValue(LEDGER_CLIENT_CATEGORY, "ledgerHighlightBounceRate", "ledger_highlight_bounce_rate", 0, 10, 6, false);
        Services.CONFIG.registerIntConfigValue(LEDGER_CLIENT_CATEGORY, "ledgerHighlightColorFlashRate", "ledger_highlight_color_flash_rate", 0, 10, 0, false);
        Services.CONFIG.registerIntConfigValue(LEDGER_CLIENT_CATEGORY, "ledgerHighlightColorOpacity", "ledger_highlight_color_opacity", 0, 100, 50, false);
        Services.CONFIG.registerEnumConfigValue(LEDGER_CLIENT_CATEGORY, "ledgerHighlightColor", "ledger_highlight_color", DyeColor.class, DyeColor.RED, false);

        Services.CONFIG.registerBoolConfigValue(REDSTONE_CLIENT_CATEGORY, "revampedRedstoneComponentParticles", "revamped_redstone_component_particles", true, false);

        String AMETHYST_AND_CITRINE_CLIENT_CATEGORY = Services.CONFIG.createCategory("amethyst_and_citrine_client", true, true, new ArrayList<>(), new ArrayList<>(List.of("lucent_glass_client")));

        Services.CONFIG.registerBoolConfigValue(AMETHYST_AND_CITRINE_CLIENT_CATEGORY, "buddingAmethystAmbientSounds", "budding_amethyst_ambient_sounds", true, false);

        String LUCENT_GLASS_CLIENT_CATEGORY = Services.CONFIG.createCategory("lucent_glass_client", true, true, new ArrayList<>(), new ArrayList<>(List.of()));
        Services.CONFIG.registerBoolConfigValue(LUCENT_GLASS_CLIENT_CATEGORY, "lucentGlassGlowRendering", "lucent_glass_glow_rendering", true, true);
        Services.CONFIG.registerIntConfigValue(LUCENT_GLASS_CLIENT_CATEGORY, "lucentGlassGlowRenderDistance", "lucent_glass_glow_render_distance", 64, 200, 128, false);


        //CLIENT
        Services.CONFIG.createCategory("client", false, true, new ArrayList<>(), new ArrayList<>(List.of(
                AMBIENCE_CLIENT_CATEGORY, REDSTONE_CLIENT_CATEGORY, AMETHYST_AND_CITRINE_CLIENT_CATEGORY
        )));
    }
}
