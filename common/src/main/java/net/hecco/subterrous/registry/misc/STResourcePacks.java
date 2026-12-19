package net.hecco.subterrous.registry.misc;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;

public class STResourcePacks {
    public static void register() {
        NLServices.REGISTRY.registerBuiltInResourcepack(Subterrous.MOD_ID, "st_vanilla_asset_override", "Subterrous Asset Overrides", true, true);
    }
}
