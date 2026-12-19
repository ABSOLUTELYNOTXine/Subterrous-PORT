package net.hecco.subterrous.platform;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.config.ConfigValues;
import net.hecco.subterrous.platform.services.IPlatformHelper;

import java.util.ServiceLoader;

public class Services {

    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);
    public static final ConfigValues CONFIG = load(ConfigValues.class);

    public static <T> T load(Class<T> clazz) {
        final T loadedService = ServiceLoader.load(clazz)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        Subterrous.LOGGER.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}