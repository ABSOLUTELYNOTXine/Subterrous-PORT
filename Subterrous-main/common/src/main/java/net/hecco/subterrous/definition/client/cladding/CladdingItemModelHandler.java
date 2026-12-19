package net.hecco.subterrous.definition.client.cladding;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.definition.item.CladdingOverlayModel;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class CladdingItemModelHandler {
//    public static List<ResourceLocation> locateToolCladdingOverlayModels(ResourceManager resourceManager) {
//        Subterrous.LOGGER.info("Loading tool cladding overlay models...");
//        return resourceManager.listResources("models/item/subterrous/tool_cladding_material_overlay",
//                        id -> id.getPath().endsWith(".json"))
//                .keySet().stream()
//                .map(id -> {
//                    String path = id.getPath();
//
//                    if (path.startsWith("models/item/")) {
//                        path = path.substring("models/item/".length(), path.length() - 5);
//                    } else {
//                        path = path.substring(0, path.length() - 5);
//                    }
//                    Subterrous.LOGGER.debug("Automatically loaded tool cladding material overlay model: " + ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path));
//                    return ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path);
//                })
//                .toList();
//    }
//
//    public static List<ResourceLocation> locateToolCladdingOverrideModels(ResourceManager resourceManager) {
//        Subterrous.LOGGER.info("Loading tool cladding override models...");
//        return resourceManager.listResources("models/item/subterrous/tool_cladding_material_override",
//                        id -> id.getPath().endsWith(".json"))
//                .keySet().stream()
//                .map(id -> {
//                    String path = id.getPath();
//
//                    if (path.startsWith("models/item/")) {
//                        path = path.substring("models/item/".length(), path.length() - 5);
//                    } else {
//                        path = path.substring(0, path.length() - 5);
//                    }
//                    Subterrous.LOGGER.debug("Automatically loaded tool cladding material override model: " + ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path));
//                    return ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path);
//                })
//                .toList();
//    }


    private static final Map<Key, Optional<BakedModel>> CLADDING_MODELS = new Object2ObjectOpenHashMap<>();
//    private static final Map<Key, Optional<BakedModel>> CLADDING_OVERLAY_EFFECT_MODELS = new Object2ObjectOpenHashMap<>();
//    private static final Map<Key, Optional<BakedModel>> CLADDING_OVERRIDE_EFFECT_MODELS = new Object2ObjectOpenHashMap<>();

    public static void clearCladdingModelCache() {
        CLADDING_MODELS.clear();
//        CLADDING_OVERLAY_EFFECT_MODELS.clear();
//        CLADDING_OVERRIDE_EFFECT_MODELS.clear();
    }

    public static Optional<BakedModel> getCladdingModel(ItemStack itemStack, BakedModel model) {
        ToolCladding cladding = itemStack.get(STComponents.TOOL_CLADDING.get());
        if (cladding == null) {
            return Optional.empty();
        }
        return CLADDING_MODELS.computeIfAbsent(
                new Key(itemStack.getItem(), cladding.material()),
                k -> resolveCladdingModel(itemStack, model)
        );
    }

//    public static Optional<BakedModel> getCladdingOverlayEffectModel(ItemStack itemStack) {
//        ToolCladding cladding = itemStack.get(STComponents.TOOL_CLADDING.get());
//        if (cladding == null || !cladding.material().effects().has(ToolCladdingEffectComponents.MODEL_OVERLAY)) {
//            return Optional.empty();
//        }
//        return CLADDING_OVERLAY_EFFECT_MODELS.computeIfAbsent(
//                new Key(itemStack.getItem(), cladding.material()),
//                k -> resolveCladdingOverlayEffectModel(itemStack)
//        );
//    }
//
//    public static Optional<BakedModel> getCladdingOverrideEffectModel(ItemStack itemStack) {
//        ToolCladding cladding = itemStack.get(STComponents.TOOL_CLADDING.get());
//        if (cladding == null || !cladding.material().effects().has(ToolCladdingEffectComponents.MODEL_OVERRIDE)) {
//            return Optional.empty();
//        }
//        return CLADDING_OVERRIDE_EFFECT_MODELS.computeIfAbsent(
//                new Key(itemStack.getItem(), cladding.material()),
//                k -> resolveCladdingOverrideEffectModel(itemStack)
//        );
//    }

//    private static Optional<BakedModel> resolveCladdingOverlayEffectModel(ItemStack itemStack) {
//        ResourceLocation i = itemStack.get(STComponents.TOOL_CLADDING.get()).material().effects().get(ToolCladdingEffectComponents.MODEL_OVERLAY);
//        if (i != null) {
//            BakedModel missing = Minecraft.getInstance().getModelManager().getMissingModel();
//            ResourceLocation itemLocation = BuiltInRegistries.ITEM.getKey(itemStack.getItem());
//            BakedModel overlayModel = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(itemLocation.getNamespace(), "subterrous/tool_cladding_material_overlay/" + i.getPath() + "_for_" + itemLocation.getPath())));
//            if (overlayModel == missing) {
//                overlayModel = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(i.getNamespace(), "subterrous/tool_cladding_material_overlay/" + i.getPath() + "_for_" + CladdingMaterial.getToolNameFromId(itemStack.getItem()))));
//            }
//            if (overlayModel == missing) {
//                overlayModel = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(i.getNamespace(), "subterrous/tool_cladding_material_overlay/" + i.getPath())));
//            }
//            if (overlayModel != missing) {
//                return Optional.of(overlayModel);
//            }
//        }
//        return Optional.empty();
//    }
//
//    private static Optional<BakedModel> resolveCladdingOverrideEffectModel(ItemStack itemStack) {
//        ResourceLocation i = itemStack.get(STComponents.TOOL_CLADDING.get()).material().effects().get(ToolCladdingEffectComponents.MODEL_OVERRIDE);
//        if (i != null) {
//            BakedModel missing = Minecraft.getInstance().getModelManager().getMissingModel();
//            ResourceLocation itemLocation = BuiltInRegistries.ITEM.getKey(itemStack.getItem());
//            BakedModel model = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(itemLocation.getNamespace(), "subterrous/tool_cladding_material_override/" + i.getPath() + "_for_" + itemLocation.getPath())));
//            if (model == missing) {
//                model = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(i.getNamespace(), "subterrous/tool_cladding_material_override/" + i.getPath() + "_for_" + CladdingMaterial.getToolNameFromId(itemStack.getItem()))));
//            }
//            if (model == missing) {
//                model = Minecraft.getInstance().getModelManager().getModel(ModelResourceLocation.inventory(ResourceLocation.fromNamespaceAndPath(i.getNamespace(), "subterrous/tool_cladding_material_override/" + i.getPath())));
//            }
//            if (model != missing) {
//                return Optional.of(model);
//            }
//        }
//        return Optional.empty();
//    }

    private static Optional<BakedModel> resolveCladdingModel(ItemStack itemStack, BakedModel model) {
        ToolCladding cladding = itemStack.get(STComponents.TOOL_CLADDING.get());


        Function<ResourceLocation, TextureAtlasSprite> atlas = Minecraft.getInstance().getTextureAtlas(TextureAtlas.LOCATION_BLOCKS);
        TextureAtlasSprite overlay;
        Optional<ResourceLocation> templateTexture = resolveTemplateForTool(itemStack, Minecraft.getInstance().level.registryAccess().createSerializationContext(JsonOps.INSTANCE));

        if (templateTexture.isPresent()) {
            TextureAtlasSprite missing = atlas.apply(ResourceLocation.withDefaultNamespace("missingno"));
            overlay = atlas
                    .apply(
                            ResourceLocation.fromNamespaceAndPath(
                                    cladding.material().namespace(),
                                    "tool_cladding/overrides/" + cladding.material().assetName() + "/" + templateTexture.get().getNamespace() + "/" + Arrays.stream(templateTexture.get().getPath().split("/")).toList().getLast()
                            )
                    );
            if (overlay != missing) {
                return Optional.of(new CladdingOverlayModel(model, overlay));
            }
            overlay = atlas
                    .apply(
                            ResourceLocation.fromNamespaceAndPath(
                                    templateTexture.get().getNamespace(),
                                    templateTexture.get().getPath().replace("textures/", "").replace(".png", "") + "_" + cladding.material().namespace() + "_" + cladding.material().assetName()
                            )
                    );
            if (overlay != missing) {
                return Optional.of(new CladdingOverlayModel(model, overlay));
            }
        }
        return Optional.empty();
    }

    public static Optional<ResourceLocation> resolveTemplateForTool(ItemStack item, RegistryOps<JsonElement> registryOps) {
        Optional<ResourceLocation> tagTemplate = Optional.empty();
        int minTagSize = Integer.MAX_VALUE;
        for (Map.Entry<ResourceLocation, JsonElement> entry : CladdingMaterials.TEMPLATE_TEXTURE_TO_TOOL.entrySet()) {
            Optional<HolderSet<Item>> tool = RegistryCodecs.homogeneousList(Registries.ITEM).parse(registryOps, entry.getValue()).resultOrPartial(e -> {});
            if (tool.isPresent() && tool.get().contains(item.getItemHolder())) {
                if (tool.get().unwrap().right().isPresent() && tool.get().unwrap().right().get().contains(item.getItemHolder())) {
                    return Optional.of(entry.getKey());
                }
                if (tool.get().unwrap().left().isPresent() && item.is(tool.get().unwrap().left().get())) {
                    if (tool.get().size() < minTagSize) {
                        tagTemplate = Optional.of(entry.getKey());
                        minTagSize = tool.get().size();
                    }
                }
            }
        }
        return tagTemplate;
    }

    public static int shouldGlow(ItemStack itemStack, int normalLight) {
        return itemStack.get(STComponents.TOOL_CLADDING.get()).material().effects().has(ToolCladdingEffectComponents.GLOW) ? 0xF000F0 : normalLight;
    }

    private record Key(Item item, CladdingMaterial material) {
        @Override
        public boolean equals(Object obj) {
            if (obj instanceof Key(Item item1, CladdingMaterial material1)) {
                return material != null && item1.equals(item) && material.equals(material1);
            }
            return false;
        }
    }
}