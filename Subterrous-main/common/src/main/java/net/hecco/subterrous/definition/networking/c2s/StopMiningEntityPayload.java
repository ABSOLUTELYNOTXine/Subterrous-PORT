package net.hecco.subterrous.definition.networking.c2s;

import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record StopMiningEntityPayload() implements CustomPacketPayload {
    public static final Type<StopMiningEntityPayload> ID = new Type<>(STMessages.STOP_MINING_ENTITY);
    public static final StreamCodec<RegistryFriendlyByteBuf, StopMiningEntityPayload> CODEC =
            StreamCodec.unit(new StopMiningEntityPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
