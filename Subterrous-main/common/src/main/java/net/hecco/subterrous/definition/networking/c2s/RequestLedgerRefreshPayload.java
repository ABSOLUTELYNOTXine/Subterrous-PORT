package net.hecco.subterrous.definition.networking.c2s;

import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;


public record RequestLedgerRefreshPayload(ItemStack ledger, Optional<GlobalPos> lecternPos) implements CustomPacketPayload {
    public static final Type<RequestLedgerRefreshPayload> ID = new Type<>(STMessages.REQUEST_LEDGER_REFRESH);
    public static final StreamCodec<RegistryFriendlyByteBuf, RequestLedgerRefreshPayload> CODEC =
            StreamCodec.ofMember(
                    RequestLedgerRefreshPayload::encode,
                    RequestLedgerRefreshPayload::decode
            );

    private static void encode(RequestLedgerRefreshPayload payload, RegistryFriendlyByteBuf buf) {
        ItemStack.STREAM_CODEC.encode(buf, payload.ledger);
        payload.lecternPos.ifPresent(globalPos -> buf.writeJsonWithCodec(GlobalPos.CODEC, globalPos));
    }

    private static RequestLedgerRefreshPayload decode(RegistryFriendlyByteBuf buf) {
        ItemStack ledger = ItemStack.STREAM_CODEC.decode(buf);
        Optional<GlobalPos> lecternPos = Optional.empty();
        try {
            GlobalPos pos = buf.readJsonWithCodec(GlobalPos.CODEC);
            lecternPos = Optional.of(pos);
        } catch (Exception ignored) {}
        return new RequestLedgerRefreshPayload(ledger, lecternPos);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
