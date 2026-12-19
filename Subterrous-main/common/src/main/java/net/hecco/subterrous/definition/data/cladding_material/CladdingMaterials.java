package net.hecco.subterrous.definition.data.cladding_material;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CladdingMaterials {
    public static final Map<ResourceLocation, CladdingMaterial> CLADDINGS = new HashMap<>();
    public static final Map<CladdingMaterial, ResourceLocation> CLADDINGS_TO_IDS = new HashMap<>();

    public static final Map<ResourceLocation, JsonElement> TEMPLATE_TEXTURE_TO_TOOL = new HashMap<>();

    public static void clear() {
        CLADDINGS.clear();
        CLADDINGS_TO_IDS.clear();
    }

    public static Optional<CladdingMaterial> getFromIngredient(ItemStack ingredient) {
        return CLADDINGS.values().stream().filter((material) -> ingredient.is(material.ingredient())).findFirst();
    }
}
