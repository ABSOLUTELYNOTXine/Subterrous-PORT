package net.hecco.subterrous.definition.networking.c2s;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public record BulwarkBashPayload(ItemStack stack, InteractionHand hand) implements CustomPacketPayload {
    public static final Type<BulwarkBashPayload> ID = new Type<>(STMessages.BULWARK_BASH);
    public static final StreamCodec<RegistryFriendlyByteBuf, BulwarkBashPayload> CODEC =
            StreamCodec.ofMember(
                    BulwarkBashPayload::encode,
                    BulwarkBashPayload::decode
            );

    private static void encode(BulwarkBashPayload payload, RegistryFriendlyByteBuf buf) {
        ItemStack.STREAM_CODEC.encode(buf, payload.stack);
        buf.writeJsonWithCodec(Codec.STRING, payload.hand == InteractionHand.MAIN_HAND ? "main_hand" : payload.hand == InteractionHand.OFF_HAND ? "off_hand" : "null");
    }

    private static BulwarkBashPayload decode(RegistryFriendlyByteBuf buf) {
        ItemStack stack = ItemStack.STREAM_CODEC.decode(buf);
        String handId = buf.readJsonWithCodec(Codec.STRING);
        InteractionHand hand = null;
        if (handId.equals("main_hand")) {
            hand = InteractionHand.MAIN_HAND;
        } else if (handId.equals("off_hand")) {
            hand = InteractionHand.OFF_HAND;
        }
        return new BulwarkBashPayload(stack, hand);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
