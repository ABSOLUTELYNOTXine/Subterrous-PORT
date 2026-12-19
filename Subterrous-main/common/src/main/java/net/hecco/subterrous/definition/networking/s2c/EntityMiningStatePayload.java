package net.hecco.subterrous.definition.networking.s2c;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record EntityMiningStatePayload(int playerId, int entityId, int state) implements CustomPacketPayload {
    public static final Type<EntityMiningStatePayload> ID = new Type<>(STMessages.MINING_ENTITY_STATE);
    public static final StreamCodec<RegistryFriendlyByteBuf, EntityMiningStatePayload> CODEC =
            StreamCodec.ofMember(
                    EntityMiningStatePayload::encode,
                    EntityMiningStatePayload::decode
            );

    private static void encode(EntityMiningStatePayload payload, RegistryFriendlyByteBuf buf) {
        buf.writeJsonWithCodec(Codec.INT, payload.playerId);
        buf.writeJsonWithCodec(Codec.INT, payload.entityId);
        buf.writeJsonWithCodec(Codec.INT, payload.state);
    }

    private static EntityMiningStatePayload decode(RegistryFriendlyByteBuf buf) {
        int playerUUID = buf.readJsonWithCodec(Codec.INT);
        int entityId = buf.readJsonWithCodec(Codec.INT);
        int state = buf.readJsonWithCodec(Codec.INT);

        return new EntityMiningStatePayload(playerUUID, entityId, state);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
