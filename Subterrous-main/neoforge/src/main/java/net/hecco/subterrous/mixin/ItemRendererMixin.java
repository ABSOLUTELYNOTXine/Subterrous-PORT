package net.hecco.subterrous.mixin;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ItemBlockRenderTypes.class)
public abstract class ItemRendererMixin {

//    @Inject(method = "getRenderType(Lnet/minecraft/world/item/ItemStack;Z)Lnet/minecraft/client/renderer/RenderType;", at = @At("HEAD"), cancellable = true)
//    private static void subterrous$lucentItemRendering(ItemStack stack, boolean cull, CallbackInfoReturnable<RenderType> cir) {
////        RenderType rendertype = ItemBlockRenderTypes.getChunkRenderType(state);
//        Subterrous.LOGGER.info(stack + "");
////        if (rendertype == STRenderTypes.RENDER_TYPES.getFirst()) {
////            cir.setReturnValue(Sheets.translucentItemSheet());
////            cir.cancel();
////        }
//    }
}
