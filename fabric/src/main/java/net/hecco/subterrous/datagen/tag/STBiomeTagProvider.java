package net.hecco.subterrous.datagen.tag;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STBiomes;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;

import java.util.concurrent.CompletableFuture;

public class STBiomeTagProvider extends BiomeTagsProvider {
    public STBiomeTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(STTags.BiomeTags.CAVE_DWELLING_BLOCKING)
                .add(Biomes.DEEP_DARK)
        ;
        tag(BiomeTags.IS_OVERWORLD)
                .add(STBiomes.ROOTWOOD_THICKET)
                .add(STBiomes.REDSTONE_CAVES)
        ;
    }
}
