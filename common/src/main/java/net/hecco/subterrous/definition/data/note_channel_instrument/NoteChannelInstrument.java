package net.hecco.subterrous.definition.data.note_channel_instrument;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

import java.util.Optional;

public record NoteChannelInstrument(String id, Optional<String> noteBlockInstrumentId, Optional<TagKey<Block>> blockTag, Optional<Holder<SoundEvent>> noteBlockSound, Holder<SoundEvent> startSound, Holder<SoundEvent> sustainSound, boolean startFade, boolean sustainFade, float releaseFadeAmount) {
    public static final Codec<NoteChannelInstrument> CODEC = RecordCodecBuilder.create(
            (instance) ->
                    instance.group(
                            Codec.STRING.fieldOf("name").forGetter(NoteChannelInstrument::id),
                            Codec.STRING.optionalFieldOf("note_block_instrument").forGetter(NoteChannelInstrument::noteBlockInstrumentId),
                            TagKey.codec(Registries.BLOCK).optionalFieldOf("block_tag").forGetter(NoteChannelInstrument::blockTag),
                            SoundEvent.CODEC.optionalFieldOf("note_block_sound").forGetter(NoteChannelInstrument::noteBlockSound),
                            SoundEvent.CODEC.fieldOf("start_sound").forGetter(NoteChannelInstrument::startSound),
                            SoundEvent.CODEC.fieldOf("sustain_sound").forGetter(NoteChannelInstrument::sustainSound),
                            Codec.BOOL.fieldOf("fade_in").forGetter(NoteChannelInstrument::startFade),
                            Codec.BOOL.fieldOf("fade_during_sustain").forGetter(NoteChannelInstrument::sustainFade),
                            Codec.FLOAT.fieldOf("release_fade_amount").forGetter(NoteChannelInstrument::releaseFadeAmount)
                    ).apply(instance, NoteChannelInstrument::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, NoteChannelInstrument> STREAM_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(NoteChannelInstrument.CODEC);

    public NoteChannelInstrument(String id, Optional<String> noteBlockInstrumentId, Optional<TagKey<Block>> blockTag, Optional<Holder<SoundEvent>> noteBlockSound, Holder<SoundEvent> startSound, Holder<SoundEvent> sustainSound, boolean startFade, boolean sustainFade, float releaseFadeAmount) {
        this.id = id;
        this.noteBlockInstrumentId = noteBlockInstrumentId;
        this.blockTag = blockTag;
        this.noteBlockSound = noteBlockSound;
        this.startSound = startSound;
        this.sustainSound = sustainSound;
        this.sustainFade = sustainFade;
        this.releaseFadeAmount = releaseFadeAmount;
        this.startFade = startFade;
    }

    public Holder<SoundEvent> getNoteBlockSound() {
        if (noteBlockInstrumentId.isPresent()) {
            for (NoteBlockInstrument instrument : NoteBlockInstrument.values()) {
                if (instrument.getSerializedName().equals(noteBlockInstrumentId.get())) return instrument.getSoundEvent();
            }
        }
        return noteBlockSound.orElseGet(NoteBlockInstrument.HARP::getSoundEvent);
    }

    public NoteBlockInstrument getNoteBlockInstrument() {
        if (noteBlockInstrumentId.isPresent()) {
            for (NoteBlockInstrument instrument : NoteBlockInstrument.values()) {
                if (instrument.getSerializedName().equals(noteBlockInstrumentId.get())) return instrument;
            }
        }
        return NoteBlockInstrument.HARP;
    }
}
