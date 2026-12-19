package net.hecco.subterrous.registry.integration;

import net.hecco.subterrous.registry.integration.mods.*;

import static net.hecco.subterrous.Subterrous.COMPAT_MANAGER;

public class STCompat {
    public static final String COMMON_MOD_ID = "c";
    public static final String DELICATE_DYES_MOD_ID = "delicate_dyes";
    public static final String FARMERS_DELIGHT_MOD_ID = "farmersdelight";
    public static final String DUNGEONS_DELIGHT_MOD_ID = "dungeonsdelight";
    public static final String BOUNTIFUL_FARES_MOD_ID = "bountifulfares";
    public static final String CAVERNS_AND_CHASMS_MOD_ID = "caverns_and_chasms";
    public static final String NO_MANS_LAND_MOD_ID = "nomansland";
    public static final String SPAWN_MOD_ID = "spawn";
    public static final String PET_CEMETERY_MOD_ID = "pet_cemetery";
    public static final String TWILIGHT_FOREST_MOD_ID = "twilightforest";
    public static final String SABLE_MOD_ID = "sable";
    public static final String SUPPLEMENTARIES_MOD_ID = "supplementaries";
    public static final String EVERY_COMPAT_MOD_ID = "everycomp";

    public static void register() {
        COMPAT_MANAGER.addIntegration(new DelicateDyesIntegration());
        COMPAT_MANAGER.addIntegration(new FarmersDelightIntegration());
        COMPAT_MANAGER.addIntegration(new DungeonsDelightIntegration());
        COMPAT_MANAGER.addIntegration(new CavernsAndChasmsIntegration());
        COMPAT_MANAGER.addIntegration(new NoMansLandIntegration());
        COMPAT_MANAGER.addIntegration(new BountifulFaresIntegration());

        COMPAT_MANAGER.registerCompatContent();
    }
}
