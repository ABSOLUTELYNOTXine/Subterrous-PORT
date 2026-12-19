package net.hecco.subterrous.data;

import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrumentResourceLoader;
import net.minecraft.resources.ResourceLocation;

public class FabricNoteChannelInstrumentResourceLoader extends NoteChannelInstrumentResourceLoader implements IdentifiableResourceReloadListener {
    @Override
    public ResourceLocation getFabricId() {
        return Subterrous.id("subterrous/note_channel_instruments");
    }
}
