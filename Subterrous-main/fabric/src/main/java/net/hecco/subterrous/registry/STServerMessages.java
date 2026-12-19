package net.hecco.subterrous.registry;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.hecco.subterrous.definition.networking.c2s.*;
import net.hecco.subterrous.definition.networking.c2s.STC2SPackets;

public class STServerMessages {
    public static void registerC2SPackets() {
        ServerPlayNetworking.registerGlobalReceiver(PingInventoryNodesPayload.ID, (payload, context) ->
                context.server().execute(() -> STC2SPackets.pingInventoryNodes(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(RequestLedgerRefreshPayload.ID, (payload, context) ->
                context.server().execute(() -> STC2SPackets.requestLedgerRefresh(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(MiasmerDancePayload.ID, (payload, context) ->
                context.server().execute(() -> STC2SPackets.miasmerDance(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(BulwarkBashPayload.ID, (payload, context) ->
                context.server().execute(() -> STC2SPackets.bulwarkBash(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(StartMiningEntityPayload.ID, (payload, context) ->
                context.server().execute(() -> STC2SPackets.startMiningEntity(payload, context.player())));
        ServerPlayNetworking.registerGlobalReceiver(StopMiningEntityPayload.ID, (payload, context) ->
                context.server().execute(() -> STC2SPackets.stopMiningEntity(payload, context.player())));
    }

    public static void registerPayloads() {
        PayloadTypeRegistry.playC2S().register(PingInventoryNodesPayload.ID, PingInventoryNodesPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(RequestLedgerRefreshPayload.ID, RequestLedgerRefreshPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(MiasmerDancePayload.ID, MiasmerDancePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(BulwarkBashPayload.ID, BulwarkBashPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(StartMiningEntityPayload.ID, StartMiningEntityPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(StopMiningEntityPayload.ID, StopMiningEntityPayload.CODEC);
    }
}
