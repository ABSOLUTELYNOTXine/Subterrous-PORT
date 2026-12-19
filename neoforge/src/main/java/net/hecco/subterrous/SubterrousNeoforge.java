package net.hecco.subterrous;


import net.hecco.subterrous.config.STNeoforgeConfigValues;
import net.hecco.subterrous.definition.networking.c2s.*;
import net.hecco.subterrous.definition.networking.definition_sync.CladdingMaterialsSyncPayload;
import net.hecco.subterrous.definition.networking.definition_sync.NoteChannelInstrumentsSyncPayload;
import net.hecco.subterrous.definition.networking.s2c.BulwarkBashReturnPayload;
import net.hecco.subterrous.definition.networking.s2c.EntityMiningStatePayload;
import net.hecco.subterrous.definition.networking.s2c.OpenLedgerDataPayload;
import net.hecco.subterrous.definition.networking.s2c.STS2CPackets;
import net.hecco.subterrous.loot.STLootModifiers;
import net.hecco.subterrous.registry.STBiomeModifiers;
import net.hecco.subterrous.registry.STPoIs;
import net.hecco.subterrous.registry.misc.*;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.DirectionalPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(Subterrous.MOD_ID)
public class SubterrousNeoforge {

    public static ModContainer modContainer;

    public SubterrousNeoforge(IEventBus eventBus, ModContainer container) {
        STConfiguration.register();
        STNeoforgeConfigValues.register(container);

        Subterrous.init();
        eventBus.addListener(this::clientSetup);
        eventBus.addListener(this::onCommonSetup);
        STBiomeModifiers.BIOME_MODIFIERS.register(eventBus);
        STLootModifiers.REGISTER.register(eventBus);
        STPoIs.POIS.register(eventBus);
        eventBus.addListener(this::payloadHandlersSetup);
        modContainer = container;

        STResourcePacks.register();
    }

    @SubscribeEvent
    public void clientSetup(FMLClientSetupEvent event) {
        SubterrousClient.onInitializeClient();
    }

    @SubscribeEvent
    public void onCommonSetup(FMLCommonSetupEvent event) {
        Subterrous.commonSetup();
    }

    @SubscribeEvent
    public void payloadHandlersSetup(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(Subterrous.MOD_ID);
        if (true) {
            registrar.playBidirectional(
                    CladdingMaterialsSyncPayload.ID,
                    CladdingMaterialsSyncPayload.CODEC,
                    new DirectionalPayloadHandler<>(
                            (payload, ctx) -> ctx.enqueueWork(() -> {
                                STS2CPackets.claddingMaterialsSync(payload);
                            }),
                            (payload, ctx) -> {
                            }
                    )
            );
            registrar.playBidirectional(
                    NoteChannelInstrumentsSyncPayload.ID,
                    NoteChannelInstrumentsSyncPayload.CODEC,
                    new DirectionalPayloadHandler<>(
                            (payload, ctx) -> ctx.enqueueWork(() -> {
                                STS2CPackets.noteChannelInstrumentsSync(payload);
                            }),
                            (payload, ctx) -> {
                            }
                    )
            );
            registrar.playBidirectional(
                    OpenLedgerDataPayload.ID,
                    OpenLedgerDataPayload.CODEC,
                    new DirectionalPayloadHandler<>(
                            (payload, ctx) -> ctx.enqueueWork(() -> {
                                STS2CPackets.openLedgerData(payload);
                            }),
                            (payload, ctx) -> {
                            }
                    )
            );
            registrar.playBidirectional(
                    BulwarkBashReturnPayload.ID,
                    BulwarkBashReturnPayload.CODEC,
                    new DirectionalPayloadHandler<>(
                            (payload, ctx) -> ctx.enqueueWork(() -> {
                                STS2CPackets.bulwarkBash(payload);
                            }),
                            (payload, ctx) -> {
                            }
                    )
            );
            registrar.playBidirectional(
                    EntityMiningStatePayload.ID,
                    EntityMiningStatePayload.CODEC,
                    new DirectionalPayloadHandler<>(
                            (payload, ctx) -> ctx.enqueueWork(() -> {
                                STS2CPackets.entityMiningState(payload);
                            }),
                            (payload, ctx) -> {
                            }
                    )
            );
            registrar.playToServer(
                    PingInventoryNodesPayload.ID,
                    PingInventoryNodesPayload.CODEC,
                    (payload, ctx) -> {
                        ctx.enqueueWork(() -> {
                            STC2SPackets.pingInventoryNodes(payload, (ServerPlayer) ctx.player());
                        });
                    }
            );
            registrar.playToServer(
                    RequestLedgerRefreshPayload.ID,
                    RequestLedgerRefreshPayload.CODEC,
                    (payload, ctx) -> {
                        ctx.enqueueWork(() -> {
                            STC2SPackets.requestLedgerRefresh(payload, (ServerPlayer) ctx.player());
                        });
                    }
            );
            registrar.playToServer(
                    MiasmerDancePayload.ID,
                    MiasmerDancePayload.CODEC,
                    (payload, ctx) -> {
                        ctx.enqueueWork(() -> {
                            STC2SPackets.miasmerDance(payload, (ServerPlayer) ctx.player());
                        });
                    }
            );
            registrar.playToServer(
                    BulwarkBashPayload.ID,
                    BulwarkBashPayload.CODEC,
                    (payload, ctx) -> {
                        ctx.enqueueWork(() -> {
                            STC2SPackets.bulwarkBash(payload, (ServerPlayer) ctx.player());
                        });
                    }
            );
            registrar.playToServer(
                    StartMiningEntityPayload.ID,
                    StartMiningEntityPayload.CODEC,
                    (payload, ctx) -> {
                        ctx.enqueueWork(() -> {
                            STC2SPackets.startMiningEntity(payload, (ServerPlayer) ctx.player());
                        });
                    }
            );
            registrar.playToServer(
                    StopMiningEntityPayload.ID,
                    StopMiningEntityPayload.CODEC,
                    (payload, ctx) -> {
                        ctx.enqueueWork(() -> {
                            STC2SPackets.stopMiningEntity(payload, (ServerPlayer) ctx.player());
                        });
                    }
            );
        }
    }

}