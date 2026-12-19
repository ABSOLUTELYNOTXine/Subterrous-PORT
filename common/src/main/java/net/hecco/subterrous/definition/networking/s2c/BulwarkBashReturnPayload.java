package net.hecco.subterrous.definition.networking.s2c;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.InteractionHand;

import java.util.ArrayList;
import java.util.List;


public record BulwarkBashReturnPayload(String playerUUID, InteractionHand hand, List<Integer> targets) implements CustomPacketPayload {
    public static final Type<BulwarkBashReturnPayload> ID = new Type<>(STMessages.BULWARK_BASH_RETURN);
    public static final StreamCodec<RegistryFriendlyByteBuf, BulwarkBashReturnPayload> CODEC =
            StreamCodec.ofMember(
                    BulwarkBashReturnPayload::encode,
                    BulwarkBashReturnPayload::decode
            );

    private static void encode(BulwarkBashReturnPayload payload, RegistryFriendlyByteBuf buf) {
        buf.writeJsonWithCodec(Codec.STRING, payload.playerUUID);
        buf.writeJsonWithCodec(Codec.STRING, payload.hand == InteractionHand.MAIN_HAND ? "main_hand" : payload.hand == InteractionHand.OFF_HAND ? "off_hand" : "null");

        buf.writeVarInt(payload.targets.size());
        for (Integer i : payload.targets) {
            buf.writeVarInt(i);
        }
    }

    private static BulwarkBashReturnPayload decode(RegistryFriendlyByteBuf buf) {
        String playerUUID = buf.readJsonWithCodec(Codec.STRING);
        String handId = buf.readJsonWithCodec(Codec.STRING);
        InteractionHand hand = null;
        if (handId.equals("main_hand")) {
            hand = InteractionHand.MAIN_HAND;
        } else if (handId.equals("off_hand")) {
            hand = InteractionHand.OFF_HAND;
        }

        int size = buf.readVarInt();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            int j = buf.readVarInt();
            list.add(j);
        }

        return new BulwarkBashReturnPayload(playerUUID, hand, list);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
