package net.hecco.subterrous.definition.networking.s2c;

import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import oshi.util.tuples.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public record OpenLedgerDataPayload(ItemStack ledger, List<Pair<ItemStack, Integer>> stacks, List<Block> containers, Optional<GlobalPos> lecternPos) implements CustomPacketPayload {
    public static final Type<OpenLedgerDataPayload> ID = new Type<>(STMessages.OPEN_LEDGER_DATA);
    public static final StreamCodec<RegistryFriendlyByteBuf, OpenLedgerDataPayload> CODEC =
            StreamCodec.ofMember(
                    OpenLedgerDataPayload::encode,
                    OpenLedgerDataPayload::decode
            );

    private static void encode(OpenLedgerDataPayload payload, RegistryFriendlyByteBuf buf) {
        ItemStack.STREAM_CODEC.encode(buf, payload.ledger);

        buf.writeVarInt(payload.stacks.size());
        for (Pair<ItemStack, Integer> def : payload.stacks) {
            ItemStack.STREAM_CODEC.encode(buf, def.getA());
            buf.writeVarInt(def.getB());
        }

        buf.writeVarInt(payload.containers.size());
        for (Block block : payload.containers) {
            buf.writeJsonWithCodec(BlockState.CODEC, block.defaultBlockState());
        }

        buf.writeBoolean(payload.lecternPos.isPresent());
        payload.lecternPos.ifPresent(pos ->
                buf.writeJsonWithCodec(GlobalPos.CODEC, pos)
        );
    }

    private static OpenLedgerDataPayload decode(RegistryFriendlyByteBuf buf) {
        ItemStack ledger = ItemStack.STREAM_CODEC.decode(buf);

        int size = buf.readVarInt();
        List<Pair<ItemStack, Integer>> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            ItemStack stack = ItemStack.STREAM_CODEC.decode(buf);
            int count = buf.readVarInt();
            list.add(new Pair<>(stack, count));
        }

        int size2 = buf.readVarInt();
        List<Block> blocks = new ArrayList<>();
        for (int i = 0; i < size2; i++) {
            blocks.add(buf.readJsonWithCodec(BlockState.CODEC).getBlock());
        }

        Optional<GlobalPos> lecternPos = Optional.empty();
        if (buf.readBoolean()) {
            lecternPos = Optional.of(buf.readJsonWithCodec(GlobalPos.CODEC));
        }

        return new OpenLedgerDataPayload(ledger, list, blocks, lecternPos);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
