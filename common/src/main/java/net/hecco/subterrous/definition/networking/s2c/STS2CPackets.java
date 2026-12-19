package net.hecco.subterrous.definition.networking.s2c;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.block.entity.NoteChannelBlockEntity;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.definition.client.gui.screen.ledger.LedgerScreen;
import net.hecco.subterrous.definition.entity.player.EntityMiningClient;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.hecco.subterrous.definition.networking.definition_sync.CladdingMaterialsSyncPayload;
import net.hecco.subterrous.definition.networking.definition_sync.NoteChannelInstrumentsSyncPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import oshi.util.tuples.Pair;

import java.util.*;

public class STS2CPackets {
    public static void claddingMaterialsSync(CladdingMaterialsSyncPayload payload) {
        if (NLServices.PLATFORM.isClientSide()) {
            CladdingMaterials.clear();
            CladdingMaterials.CLADDINGS.putAll(payload.materials());
            Map<CladdingMaterial, ResourceLocation> reverse = new HashMap<>();
            for (Map.Entry<ResourceLocation, CladdingMaterial> entry : payload.materials().entrySet()) {
                reverse.put(entry.getValue(), entry.getKey());
            }
            CladdingMaterials.CLADDINGS_TO_IDS.putAll(reverse);
        }
    }

    public static void noteChannelInstrumentsSync(NoteChannelInstrumentsSyncPayload payload) {
        if (NLServices.PLATFORM.isClientSide()) {
            payload.instruments().forEach((i, j) -> NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.put(Arrays.stream(NoteBlockInstrument.values()).filter((k) -> k.getSerializedName().equals(j.noteBlockInstrumentId().get())).findFirst().get(), j));
            NoteChannelBlockEntity.INSTRUMENTS.putAll(payload.instruments());
            payload.tagInstruments().forEach((i, j) -> NoteChannelBlockEntity.BLOCK_TAG_TO_INSTRUMENT.put(j.blockTag().get(), j));
            NoteChannelBlockEntity.TAG_INSTRUMENTS.putAll(payload.tagInstruments());
        }
    }

    public static void openLedgerData(OpenLedgerDataPayload payload) {
        if (NLServices.PLATFORM.isClientSide()) {
            List<LedgerScreen.ItemCount> items = new ArrayList<>();
            for (Pair<ItemStack, Integer> pair : payload.stacks()) {
                items.add(new LedgerScreen.ItemCount(pair.getA(), pair.getB()));
            }
            if (Minecraft.getInstance().screen instanceof LedgerScreen ledgerScreen) {
                ledgerScreen.refresh(items, payload.containers(), payload.lecternPos());
            } else {
                Minecraft.getInstance().setScreen(new LedgerScreen(payload.ledger(), items, payload.containers(), payload.lecternPos()));
            }
        }
    }

    public static void bulwarkBash(BulwarkBashReturnPayload payload) {
        if (NLServices.PLATFORM.isClientSide()) {
            if (payload.hand() != null) {
                BulwarkItem.bashEffects(Minecraft.getInstance().level, payload.playerUUID(), payload.hand(), payload.targets());
            }
        }
    }

    public static void entityMiningState(EntityMiningStatePayload payload) {
        if (NLServices.PLATFORM.isClientSide()) {
            if (Minecraft.getInstance().player != null && Minecraft.getInstance().level != null) {
                if (Minecraft.getInstance().player.getId() == payload.playerId()) {
                    if (payload.state() == -1) {
                        if (EntityMiningClient.isMining(payload.entityId())) {
                            EntityMiningClient.reset();
                        }
                    } else {
                        EntityMiningClient.state = payload.state();
                    }
                } else {
                    if (payload.state() < 0) {
                        EntityMiningClient.otherPlayerDestroyStates.remove(payload.playerId());
                    } else {
                        EntityMiningClient.otherPlayerDestroyStates.put(payload.playerId(), new EntityMiningClient.DestroyInstance(payload.entityId(), payload.state(), Minecraft.getInstance().level.getGameTime()));
                    }
                }
            }
        }
    }
}
