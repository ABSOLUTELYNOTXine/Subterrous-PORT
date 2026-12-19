package net.hecco.subterrous.definition.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.hecco.subterrous.Subterrous;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ToolCladdingEffectComponents {
    private static final Map<ResourceLocation, DataComponentType<?>> COMPONENTS = new HashMap<>();
    public static final Codec<DataComponentType<?>> COMPONENT_CODEC =
            ResourceLocation.CODEC.flatXmap(
                    id -> Optional.ofNullable(COMPONENTS.get(id))
                            .map(DataResult::success)
                            .orElseGet(() -> DataResult.error(() -> "Unknown cladding effect: " + id)),
                    type -> DataResult.success(getKey(type))
            );

    private static ResourceLocation getKey(DataComponentType<?> type) {
        return COMPONENTS.entrySet().stream()
                .filter(e -> e.getValue() == type)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Unknown cladding effect: " + type));
    }

    public static final Codec<DataComponentMap> CODEC = DataComponentMap.makeCodec(COMPONENT_CODEC);

    public static final DataComponentType<ParticleOptions> PARTICLE_EFFECT =
            register("particle_effect", DataComponentType.<ParticleOptions>builder().persistent(ParticleTypes.CODEC).networkSynchronized(ParticleTypes.STREAM_CODEC).build());

    public static final DataComponentType<Boolean> REMOVE_INTERACT_SOUND =
            register("remove_interact_sound", DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build());

    public static final DataComponentType<Holder<SoundEvent>> INTERACT_SOUND =
            register("interact_sound", DataComponentType.<Holder<SoundEvent>>builder().persistent(SoundEvent.CODEC).networkSynchronized(SoundEvent.STREAM_CODEC).build());

    public static final DataComponentType<Boolean> GLOW =
            register("glow", DataComponentType.<Boolean>builder().persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL).build());

//    public static final DataComponentType<ResourceLocation> MODEL_OVERLAY =
//            register("model_overlay", DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build());
//
//    public static final DataComponentType<ResourceLocation> MODEL_OVERRIDE =
//            register("model_override", DataComponentType.<ResourceLocation>builder().persistent(ResourceLocation.CODEC).networkSynchronized(ResourceLocation.STREAM_CODEC).build());

    private static <T> DataComponentType<T> register(String name, DataComponentType<T> type) {
        ResourceLocation id = Subterrous.id(name);
        COMPONENTS.put(id, type);
        return type;
    }
}
