package net.hecco.subterrous.definition.networking.c2s;

import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.definition.entity.player.EntityMiningDataAccessor;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.hecco.subterrous.definition.item.LedgerItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;

public class STC2SPackets {
    public static void pingInventoryNodes(PingInventoryNodesPayload payload, ServerPlayer player) {
        if (payload.cancelling()) {
            LedgerItem.disableAllNodes(payload.ledger(), player);
        } else {
            LedgerItem.pingRelevantNodes(payload.ledger(), payload.stack(), player, payload.lecternPos());
        }
    }

    public static void requestLedgerRefresh(RequestLedgerRefreshPayload payload, ServerPlayer player) {
        LedgerItem.pingAndOpen(payload.lecternPos().isPresent() ? player.server.getLevel(payload.lecternPos().get().dimension()) : player.level(), player, payload.ledger(), payload.lecternPos());
    }

    public static void miasmerDance(MiasmerDancePayload payload, ServerPlayer player) {
        Entity entity = player.serverLevel().getEntity(payload.miasmer());
        if (entity instanceof Miasmer miasmer) {
            miasmer.handleDancePacket(payload);
        }
    }

    public static void bulwarkBash(BulwarkBashPayload payload, ServerPlayer player) {
        BulwarkItem.bash((ServerLevel) player.level(), player, payload.stack(), payload.hand());
    }

    public static void startMiningEntity(StartMiningEntityPayload payload, ServerPlayer player) {
        EntityMiningDataAccessor.getDataOf(player).start(player, payload.entityId());
    }

    public static void stopMiningEntity(StopMiningEntityPayload payload, ServerPlayer player) {
        EntityMiningDataAccessor.getDataOf(player).cancel(player);
    }
}
