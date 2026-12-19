package net.hecco.subterrous.definition.networking.c2s;

import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record StartMiningEntityPayload(int entityId) implements CustomPacketPayload {
    public static final Type<StartMiningEntityPayload> ID = new Type<>(STMessages.START_MINING_ENTITY);
    public static final StreamCodec<RegistryFriendlyByteBuf, StartMiningEntityPayload> CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.INT, StartMiningEntityPayload::entityId,
                    StartMiningEntityPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
