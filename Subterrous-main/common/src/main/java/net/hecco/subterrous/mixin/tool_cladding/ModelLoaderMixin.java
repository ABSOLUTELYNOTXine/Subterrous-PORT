package net.hecco.subterrous.mixin.tool_cladding;

import net.hecco.subterrous.definition.client.cladding.CladdingItemModelHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelBakery.class)
public abstract class ModelLoaderMixin {

//    @Shadow
//    protected abstract void loadSpecialItemModelAndDependencies(ModelResourceLocation modelLocation);
//
//    @Inject(method = "<init>", at = {@At(value = "INVOKE", ordinal = 0, target = "net/minecraft/client/resources/model/ModelBakery.loadSpecialItemModelAndDependencies (Lnet/minecraft/client/resources/model/ModelResourceLocation;)V")})
//    private void subterrous$addModels(CallbackInfo info) {
//        CladdingItemModelHandler.clearCladdingModelCache();
//        for (ResourceLocation id : CladdingItemModelHandler.locateToolCladdingOverlayModels(Minecraft.getInstance().getResourceManager())) {
//            loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(id));
//        }
//        for (ResourceLocation id : CladdingItemModelHandler.locateToolCladdingOverrideModels(Minecraft.getInstance().getResourceManager())) {
//            loadSpecialItemModelAndDependencies(ModelResourceLocation.inventory(id));
//        }
//    }
}