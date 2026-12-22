package net.hecco.subterrous;

import net.hecco.subterrous.registry.STRegistries;
import net.hecco.subterrous.registry.STWorldgenFeatures;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SubterrousForge.MOD_ID)
public final class SubterrousForge {
    public static final String MOD_ID = "subterrous";
    public static final Logger LOGGER = LoggerFactory.getLogger("Subterrous");

    public SubterrousForge() {
        STSounds.register();
        STParticles.register();
        STBlocks.register();
        STItems.register();
        var modBus = FMLJavaModLoadingContext.get().getModEventBus();
        STWorldgenFeatures.register(modBus);
        STRegistries.registerAll(modBus);
        LOGGER.info("Subterrous Forge 1.20.1 No-Lib bootstrap loaded");
    }
}
