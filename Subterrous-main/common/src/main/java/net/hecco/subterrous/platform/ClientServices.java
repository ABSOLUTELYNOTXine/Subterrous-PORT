package net.hecco.subterrous.platform;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.platform.services.ClientHelper;

import java.util.ServiceLoader;

public class ClientServices {

    public static final ClientHelper CLIENT = load(ClientHelper.class);

    public static <T> T load(Class<T> clazz) {
        final T loadedService = ServiceLoader.load(clazz)
                .findFirst()
                .orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        Subterrous.LOGGER.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}