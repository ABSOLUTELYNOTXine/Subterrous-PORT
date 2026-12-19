package net.hecco.subterrous.definition.data.cladding_material;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class CladdingMaterialResourceLoader extends SimpleJsonResourceReloadListener {

    private static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().disableHtmlEscaping().create();
    private final Map<ResourceLocation, CladdingMaterial> definitions = new HashMap<>();
    private final Map<CladdingMaterial, ResourceLocation> definitions_reverse = new HashMap<>();

    public CladdingMaterialResourceLoader() {
        super(GSON, "subterrous/cladding_materials");
    }

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> resourceLocationJsonElementMap, ResourceManager resourceManager, ProfilerFiller profilerFiller) {
        definitions.clear();
        definitions_reverse.clear();
        for (var entry : resourceLocationJsonElementMap.entrySet()) {
            ResourceLocation id = entry.getKey();
            try {
                CladdingMaterial def = CladdingMaterial.CODEC.parse(JsonOps.INSTANCE, entry.getValue()).getOrThrow();
                if (def.ingredient() == null) {
                    Subterrous.LOGGER.error("Failed to load cladding material '{}', ingredient item was not found", id);
                } else {
//                    if (def.effects().has(ToolCladdingEffectComponents.MODEL_OVERLAY) && def.effects().has(ToolCladdingEffectComponents.MODEL_OVERRIDE)) {
//                        Subterrous.LOGGER.error("Failed to load cladding material '{}', there cannot be both model overlay and model override effects for the same material! Pick one, damn, so indecisive...", id);
//                    } else {
                        definitions.put(id, def);
                        definitions_reverse.put(def, id);
//                    }
                }
            } catch (Exception exception) {
                Subterrous.LOGGER.error("Failed to load cladding material '{}'", id, exception);
            }
        }
        CladdingMaterials.CLADDINGS.putAll(definitions);
        CladdingMaterials.CLADDINGS_TO_IDS.putAll(definitions_reverse);
    }

    public Collection<CladdingMaterial> getAllDefinitions() {
        return this.definitions.values();
    }
}
