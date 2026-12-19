package net.hecco.subterrous.platform;

import com.google.common.collect.ImmutableMap;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public class STMixinPlugin implements IMixinConfigPlugin {
    private static final Supplier<Boolean> TRUE = () -> true;

    private static final Map<String, Supplier<Boolean>> CONDITIONS = ImmutableMap.ofEntries(
            Map.entry("net.hecco.subterrous.mixin.LevelRendererMixin", () -> {
                try {
                    Class.forName("net.caffeinemc.mods.sodium.client.SodiumClientMod");
                    return false;
                } catch (ClassNotFoundException e) {
                    return true;
                }
            }),
            Map.entry("net.hecco.subterrous.mixin.sodium.SodiumWorldRendererMixin", () -> {
                try {
                    Class.forName("net.caffeinemc.mods.sodium.client.SodiumClientMod");
                    return true;
                } catch (ClassNotFoundException e) {
                    return false;
                }
            }),
            Map.entry("net.hecco.subterrous.mixin.sodium.DefaultMaterialsMixin", () -> {
                try {
                    Class.forName("net.caffeinemc.mods.sodium.client.SodiumClientMod");
                    return true;
                } catch (ClassNotFoundException e) {
                    return false;
                }
            }),
            Map.entry("net.hecco.subterrous.mixin.sodium.DefaultTerrainRenderPassesMixin", () -> {
                try {
                    Class.forName("net.caffeinemc.mods.sodium.client.SodiumClientMod");
                    return true;
                } catch (ClassNotFoundException e) {
                    return false;
                }
            })
    );

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return CONDITIONS.getOrDefault(mixinClassName, TRUE).get();
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {

    }

    @Override
    public void onLoad(String mixinPackage) {

    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {

    }
}
