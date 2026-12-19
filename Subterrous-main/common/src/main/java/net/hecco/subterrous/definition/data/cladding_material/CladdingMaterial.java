package net.hecco.subterrous.definition.data.cladding_material;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;

public record CladdingMaterial(String namespace, String assetName, Item ingredient, Component description, DataComponentMap effects) {
    public static final Codec<CladdingMaterial> CODEC = RecordCodecBuilder.create(
            (instance) ->
                    instance.group(
                            ExtraCodecs.RESOURCE_PATH_CODEC.fieldOf("namespace").forGetter(CladdingMaterial::namespace),
                            ExtraCodecs.RESOURCE_PATH_CODEC.fieldOf("asset_name").forGetter(CladdingMaterial::assetName),
                            ResourceLocation.CODEC.fieldOf("ingredient").xmap(BuiltInRegistries.ITEM::get, BuiltInRegistries.ITEM::getKey).forGetter(CladdingMaterial::ingredient),
                            ComponentSerialization.CODEC.fieldOf("description").forGetter(CladdingMaterial::description),
                            ToolCladdingEffectComponents.CODEC.optionalFieldOf("effects", DataComponentMap.EMPTY)
                                    .forGetter(CladdingMaterial::effects)
                    ).apply(instance, CladdingMaterial::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, CladdingMaterial> STREAM_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(CladdingMaterial.CODEC);

    public static CladdingMaterial create(String namespace, String assetName, Item ingredient, Component description, DataComponentMap effects) {
        return new CladdingMaterial(namespace, assetName, ingredient, description, effects);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof CladdingMaterial material) {
            return material.ingredient.equals(ingredient);
        }
        return false;
    }

    public static final List<String> KNOWN_TOOLS = new ArrayList<>(List.of("pickaxe", "axe", "shovel", "hoe", "sword", "knife", "cleaver"));
    public static final List<TagKey<Item>> TOOL_TAGS = new ArrayList<>(List.of(ItemTags.PICKAXES, ItemTags.AXES, ItemTags.SHOVELS, ItemTags.HOES, ItemTags.SWORDS));

    public static String getToolNameFromId(Item item) {
        String path = BuiltInRegistries.ITEM.getKey(item).getPath();
        for (String i : KNOWN_TOOLS) {
            if (path.contains(i)) {
                return i;
            }
        }
        for (TagKey<Item> i : TOOL_TAGS) {
            if (item.getDefaultInstance().is(i)) {
                return KNOWN_TOOLS.get(TOOL_TAGS.indexOf(i));
            }
        }
        String[] parts = path.split("_");
        return parts[parts.length - 1];
    }
}
