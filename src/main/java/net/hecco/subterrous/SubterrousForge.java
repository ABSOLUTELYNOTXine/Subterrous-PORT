package net.hecco.subterrous;

import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SubterrousForge.MOD_ID)
public final class SubterrousForge {
    public static final String MOD_ID = "subterrous";
    public static final Logger LOGGER = LoggerFactory.getLogger("Subterrous");

    public SubterrousForge() {
        LOGGER.info("Subterrous Forge 1.20.1 bootstrap loaded");
    }
}
