package net.hecco.subterrous.registry;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.hecco.subterrous.definition.networking.definition_sync.CladdingMaterialsSyncPayload;
import net.hecco.subterrous.definition.networking.definition_sync.NoteChannelInstrumentsSyncPayload;
import net.hecco.subterrous.definition.networking.s2c.BulwarkBashReturnPayload;
import net.hecco.subterrous.definition.networking.s2c.EntityMiningStatePayload;
import net.hecco.subterrous.definition.networking.s2c.OpenLedgerDataPayload;
import net.hecco.subterrous.definition.networking.s2c.STS2CPackets;

public class STClientMessages {
    public static void registerS2CPackets() {
        ClientPlayNetworking.registerGlobalReceiver(CladdingMaterialsSyncPayload.ID, (payload, context) ->
                context.client().execute(() -> STS2CPackets.claddingMaterialsSync(payload)));
        ClientPlayNetworking.registerGlobalReceiver(NoteChannelInstrumentsSyncPayload.ID, (payload, context) ->
                context.client().execute(() -> STS2CPackets.noteChannelInstrumentsSync(payload)));
        ClientPlayNetworking.registerGlobalReceiver(OpenLedgerDataPayload.ID, (payload, context) ->
                context.client().execute(() -> STS2CPackets.openLedgerData(payload)));
        ClientPlayNetworking.registerGlobalReceiver(BulwarkBashReturnPayload.ID, (payload, context) ->
                context.client().execute(() -> STS2CPackets.bulwarkBash(payload)));
        ClientPlayNetworking.registerGlobalReceiver(EntityMiningStatePayload.ID, (payload, context) ->
                context.client().execute(() -> STS2CPackets.entityMiningState(payload)));
    }

    public static void registerPayloads() {
        PayloadTypeRegistry.playS2C().register(CladdingMaterialsSyncPayload.ID, CladdingMaterialsSyncPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(NoteChannelInstrumentsSyncPayload.ID, NoteChannelInstrumentsSyncPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(OpenLedgerDataPayload.ID, OpenLedgerDataPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(BulwarkBashReturnPayload.ID, BulwarkBashReturnPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(EntityMiningStatePayload.ID, EntityMiningStatePayload.CODEC);
    }
}
