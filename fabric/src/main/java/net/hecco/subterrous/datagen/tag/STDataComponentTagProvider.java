package net.hecco.subterrous.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;

import java.util.concurrent.CompletableFuture;

public class STDataComponentTagProvider extends FabricTagProvider<DataComponentType<?>> {
    public STDataComponentTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, Registries.DATA_COMPONENT_TYPE, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        getOrCreateTagBuilder(STTags.DataComponentTags.HAND_ANIMATION_IGNORED)
                .add(STComponents.TRANSPONDER_TRACKER.get())
                .add(STComponents.START_TIME.get())
                .add(STComponents.FINISH_TIME.get())
                .add(STComponents.QUERY_SELECTION.get())
                .add(STComponents.PINGING.get())
                .add(DataComponents.DAMAGE)
        ;
    }
}