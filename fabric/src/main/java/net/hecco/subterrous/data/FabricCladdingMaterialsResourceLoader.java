package net.hecco.subterrous.data;

import net.fabricmc.fabric.api.resource.IdentifiableResourceReloadListener;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterialResourceLoader;
import net.minecraft.resources.ResourceLocation;

public class FabricCladdingMaterialsResourceLoader extends CladdingMaterialResourceLoader implements IdentifiableResourceReloadListener {
    @Override
    public ResourceLocation getFabricId() {
        return Subterrous.id("subterrous/cladding_materials");
    }
}
