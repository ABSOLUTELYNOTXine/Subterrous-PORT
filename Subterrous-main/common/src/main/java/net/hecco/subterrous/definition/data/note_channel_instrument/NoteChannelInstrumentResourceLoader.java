package net.hecco.subterrous.definition.data.note_channel_instrument;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.NoteChannelBlockEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.tags.TagKey;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

import java.util.*;
import java.util.stream.Stream;

public class NoteChannelInstrumentResourceLoader extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();
    private final Map<ResourceLocation, NoteChannelInstrument> definitions = new HashMap<>();
    private final Map<ResourceLocation, NoteChannelInstrument> tagDefinitions = new HashMap<>();

    public NoteChannelInstrumentResourceLoader() {
        super(GSON, "subterrous/note_channel_instruments");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> resourceLocationJsonElementMap, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        definitions.clear();
        tagDefinitions.clear();
        NoteChannelBlockEntity.INSTRUMENTS.clear();
        NoteChannelBlockEntity.TAG_INSTRUMENTS.clear();
        NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.clear();
        NoteChannelBlockEntity.BLOCK_TAG_TO_INSTRUMENT.clear();
        for (var entry : resourceLocationJsonElementMap.entrySet()) {
            ResourceLocation id = entry.getKey();
            try {
                NoteChannelInstrument def = NoteChannelInstrument.CODEC.parse(JsonOps.INSTANCE, entry.getValue()).getOrThrow();

                Optional<String> instrument = def.noteBlockInstrumentId();
                Optional<TagKey<Block>> blockTag = def.blockTag();
                if (blockTag.isPresent()) {
                    if (instrument.isPresent()) throw new RuntimeException("Note Channel instrument " + id.toString() + " cannot have both a base Note Block instrument and a block tag!");

                    tagDefinitions.put(id, def);
                } else {
                    if (instrument.isEmpty() || Arrays.stream(NoteBlockInstrument.values()).noneMatch((k) -> k.getSerializedName().equals(def.noteBlockInstrumentId().get()))) {
                        throw new RuntimeException("Note Block instrument equivalent for " + id.toString() + " was not found!");
                    } else {
                        definitions.put(id, def);
                    }
                }
            } catch (Exception e) {
                Subterrous.LOGGER.error("Failed to load Note Channel instrument '{}'", id, e);
            }
        }
        definitions.forEach((i, j) -> NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.put(Arrays.stream(NoteBlockInstrument.values()).filter((k) -> k.getSerializedName().equals(j.noteBlockInstrumentId().get())).findFirst().get(), j));
        NoteChannelBlockEntity.INSTRUMENTS.putAll(definitions);
        tagDefinitions.forEach((i, j) -> NoteChannelBlockEntity.BLOCK_TAG_TO_INSTRUMENT.put(j.blockTag().get(), j));
        NoteChannelBlockEntity.TAG_INSTRUMENTS.putAll(tagDefinitions);
    }

    public Collection<NoteChannelInstrument> getAllDefinitions() {
        return Stream.concat(definitions.values().stream(), tagDefinitions.values().stream()).toList();
    }
}
