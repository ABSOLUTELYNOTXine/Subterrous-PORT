package net.hecco.subterrous.registry;

import net.hecco.subterrous.SubterrousForge;
import net.hecco.subterrous.definition.worldgen.feature.rootwood.RootwoodTreeGrower;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public final class STGenerationRegistries {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ROOTWOOD =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, "rootwood"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> UPSIDE_DOWN_ROOTWOOD =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(SubterrousForge.MOD_ID, "upside_down_rootwood"));

    public static final AbstractTreeGrower ROOTWOOD_GROWER = new RootwoodTreeGrower(ROOTWOOD);
    public static final AbstractTreeGrower UPSIDE_DOWN_ROOTWOOD_GROWER = new RootwoodTreeGrower(UPSIDE_DOWN_ROOTWOOD);

    private STGenerationRegistries() {
    }
}
