package net.hecco.subterrous.definition.networking.c2s;

import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

import java.util.List;
import java.util.Optional;

public record PingInventoryNodesPayload(ItemStack ledger, List<ItemStack> stack, Optional<GlobalPos> lecternPos, boolean cancelling) implements CustomPacketPayload {
    public static final Type<PingInventoryNodesPayload> ID = new Type<>(STMessages.PING_INVENTORY_NODES);
    public static final StreamCodec<RegistryFriendlyByteBuf, PingInventoryNodesPayload> CODEC =
            StreamCodec.composite(
                    ItemStack.STREAM_CODEC, PingInventoryNodesPayload::ledger,
                    ItemStack.OPTIONAL_LIST_STREAM_CODEC, PingInventoryNodesPayload::stack,
                    ByteBufCodecs.optional(GlobalPos.STREAM_CODEC), PingInventoryNodesPayload::lecternPos,
                    ByteBufCodecs.BOOL, PingInventoryNodesPayload::cancelling,
                    PingInventoryNodesPayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
