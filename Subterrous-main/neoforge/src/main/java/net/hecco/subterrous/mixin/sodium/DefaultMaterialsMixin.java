package net.hecco.subterrous.mixin.sodium;

import net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(DefaultMaterials.class)
public class DefaultMaterialsMixin {
//    @Inject(method = "forRenderLayer", at = @At("HEAD"), cancellable = true)
//    private static void subterrous$LucentMaterial(RenderType layer, CallbackInfoReturnable<Material> cir) {
//        if (layer == STRenderTypes.RENDER_TYPES.getFirst()) {
//            cir.setReturnValue(STMaterials.LUCENT);
//            cir.cancel();
//        }
//    }
}
