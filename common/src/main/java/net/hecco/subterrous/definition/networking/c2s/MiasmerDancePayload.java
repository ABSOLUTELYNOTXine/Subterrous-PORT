package net.hecco.subterrous.definition.networking.c2s;

import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import java.util.UUID;

public record MiasmerDancePayload(UUID miasmer, GlobalPos jukeboxPos) implements CustomPacketPayload {
    public static final Type<MiasmerDancePayload> ID = new Type<>(STMessages.MIASMER_DANCE);
    public static final StreamCodec<RegistryFriendlyByteBuf, MiasmerDancePayload> CODEC =
            StreamCodec.ofMember(
                    MiasmerDancePayload::encode,
                    MiasmerDancePayload::decode
            );

    private static void encode(MiasmerDancePayload payload, RegistryFriendlyByteBuf buf) {
        buf.writeJsonWithCodec(UUIDUtil.CODEC, payload.miasmer);
        buf.writeJsonWithCodec(GlobalPos.CODEC, payload.jukeboxPos);
    }

    private static MiasmerDancePayload decode(RegistryFriendlyByteBuf buf) {
        UUID miasmer = buf.readJsonWithCodec(UUIDUtil.CODEC);
        GlobalPos pos = buf.readJsonWithCodec(GlobalPos.CODEC);
        return new MiasmerDancePayload(miasmer, pos);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
