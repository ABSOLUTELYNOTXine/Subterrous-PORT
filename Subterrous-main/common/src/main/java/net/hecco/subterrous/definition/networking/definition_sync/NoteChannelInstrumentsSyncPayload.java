package net.hecco.subterrous.definition.networking.definition_sync;

import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrument;
import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;


public record NoteChannelInstrumentsSyncPayload(Map<ResourceLocation, NoteChannelInstrument> instruments, Map<ResourceLocation, NoteChannelInstrument> tagInstruments) implements CustomPacketPayload {
    public static final Type<NoteChannelInstrumentsSyncPayload> ID = new Type<>(STMessages.NOTE_CHANNEL_INSTRUMENTS_SYNC);
    public static final StreamCodec<RegistryFriendlyByteBuf, NoteChannelInstrumentsSyncPayload> CODEC =
            StreamCodec.ofMember(
                    NoteChannelInstrumentsSyncPayload::encode,
                    NoteChannelInstrumentsSyncPayload::decode
            );

    private static void encode(NoteChannelInstrumentsSyncPayload payload, RegistryFriendlyByteBuf buf) {
        buf.writeVarInt(payload.instruments.size());
        for (Map.Entry<ResourceLocation, NoteChannelInstrument> def : payload.instruments.entrySet()) {
            buf.writeJsonWithCodec(ResourceLocation.CODEC, def.getKey());
            buf.writeJsonWithCodec(NoteChannelInstrument.CODEC, def.getValue());
        }
        buf.writeVarInt(payload.tagInstruments.size());
        for (Map.Entry<ResourceLocation, NoteChannelInstrument> def : payload.tagInstruments.entrySet()) {
            buf.writeJsonWithCodec(ResourceLocation.CODEC, def.getKey());
            buf.writeJsonWithCodec(NoteChannelInstrument.CODEC, def.getValue());
        }
    }

    private static NoteChannelInstrumentsSyncPayload decode(RegistryFriendlyByteBuf buf) {
        int size = buf.readVarInt();
        Map<ResourceLocation, NoteChannelInstrument> list = new HashMap<>(size);
        for (int i = 0; i < size; i++) {
            ResourceLocation id = buf.readJsonWithCodec(ResourceLocation.CODEC);
            NoteChannelInstrument def = buf.readJsonWithCodec(NoteChannelInstrument.CODEC);
            list.put(id, def);
        }
        int size2 = buf.readVarInt();
        Map<ResourceLocation, NoteChannelInstrument> list2 = new HashMap<>(size2);
        for (int i = 0; i < size2; i++) {
            ResourceLocation id = buf.readJsonWithCodec(ResourceLocation.CODEC);
            NoteChannelInstrument def = buf.readJsonWithCodec(NoteChannelInstrument.CODEC);
            list2.put(id, def);
        }
        return new NoteChannelInstrumentsSyncPayload(list, list2);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
