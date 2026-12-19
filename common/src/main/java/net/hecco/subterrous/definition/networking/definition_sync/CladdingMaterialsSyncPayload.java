package net.hecco.subterrous.definition.networking.definition_sync;

import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.registry.misc.STMessages;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;


public record CladdingMaterialsSyncPayload(Map<ResourceLocation, CladdingMaterial> materials) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<CladdingMaterialsSyncPayload> ID = new CustomPacketPayload.Type<>(STMessages.CLADDING_MATERIALS_SYNC);
    public static final StreamCodec<RegistryFriendlyByteBuf, CladdingMaterialsSyncPayload> CODEC =
            StreamCodec.ofMember(
                    CladdingMaterialsSyncPayload::encode,
                    CladdingMaterialsSyncPayload::decode
            );

    private static void encode(CladdingMaterialsSyncPayload payload, RegistryFriendlyByteBuf buf) {
        buf.writeVarInt(payload.materials.size());
        for (Map.Entry<ResourceLocation, CladdingMaterial> def : payload.materials.entrySet()) {
            buf.writeJsonWithCodec(ResourceLocation.CODEC, def.getKey());
            buf.writeJsonWithCodec(CladdingMaterial.CODEC, def.getValue());
        }
    }

    private static CladdingMaterialsSyncPayload decode(RegistryFriendlyByteBuf buf) {
        int size = buf.readVarInt();
        Map<ResourceLocation, CladdingMaterial> list = new HashMap<>(size);
        for (int i = 0; i < size; i++) {
            ResourceLocation id = buf.readJsonWithCodec(ResourceLocation.CODEC);
            CladdingMaterial def = buf.readJsonWithCodec(CladdingMaterial.CODEC);
            list.put(id, def);
        }
        return new CladdingMaterialsSyncPayload(list);
    }

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}
