//Ported from https://github.com/Yirmiri/RunicLib/blob/1.21.1/common/src/main/java/net/azurune/runiclib/core/library/integration/ReflectionUtils.java
//- Yirmiri

package net.hecco.subterrous.definition.compat.util;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.platform.Services;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class ReflectionUtils {
    /**
     * This instantiates a class from a specified path and automatically creates a fallback if it cannot be found
     * @param classPath the path of the class to instantiate
     * @param args the constructor arguments
     */
    @SuppressWarnings("unchecked")
    public static <T> T createReflection(String classPath, Object... args) {
        try {
            Class<?>[] argTypes = new Class<?>[args.length];
            for (int i = 0; i < args.length; i++) {
                argTypes[i] = args[i].getClass();
            }
            return (T) Class.forName(classPath).getConstructor(argTypes).newInstance(args);
        } catch (Exception exception) {
            if (Services.PLATFORM.isDevelopmentEnvironment()) {
                Subterrous.LOGGER.error("Failed to instantiate reflection for classpath {}: ", classPath, exception);
            }
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T createReflection(String classPath, Class<?>[] argTypes, Object... args) {
        try {
            return (T) Class.forName(classPath).getConstructor(argTypes).newInstance(args);
        } catch (Exception exception) {
            if (Services.PLATFORM.isDevelopmentEnvironment()) {
                Subterrous.LOGGER.error("Failed to instantiate reflection for classpath {}: ", classPath, exception);
            }
            return null;
        }
    }

    public static <T extends Block> T reflectBlock(String classPath, Supplier<T> supplier, Class<?>[] argTypes, Object... args) {
        T block = createReflection(classPath, argTypes, args);
        return block != null ? block : supplier.get();
    }

    public static <T extends Block> T reflectBlock(String classPath, Supplier<T> supplier, Object... args) {
        T block = createReflection(classPath, args);
        return block != null ? block : supplier.get();
    }

    public static <T extends Item> T reflectItem(String classPath, Supplier<T> supplier, Class<?>[] argTypes, Object... args) {
        T item = createReflection(classPath, argTypes, args);
        return item != null ? item : supplier.get();
    }
    public static <T extends Item> T reflectItem(String classPath, Supplier<T> supplier, Object... args) {
        T item = createReflection(classPath, args);
        return item != null ? item : supplier.get();
    }
}