package net.hecco.subterrous.definition.client.cladding;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;

public record CladdingMaterialResourceProvider(ResourceLocation claddingMaterial, ResourceLocation paletteLocation) {
    public static final Codec<CladdingMaterialResourceProvider> CODEC = RecordCodecBuilder.create(
            (instance) ->
                    instance.group(
                            ResourceLocation.CODEC.fieldOf("cladding_material").forGetter(CladdingMaterialResourceProvider::claddingMaterial),
                            ResourceLocation.CODEC.fieldOf("palette_location").forGetter(CladdingMaterialResourceProvider::paletteLocation)
                    ).apply(instance, CladdingMaterialResourceProvider::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, CladdingMaterialResourceProvider> STREAM_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(CladdingMaterialResourceProvider.CODEC);
}
