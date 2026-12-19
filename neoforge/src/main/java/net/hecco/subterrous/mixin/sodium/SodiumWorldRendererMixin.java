package net.hecco.subterrous.mixin.sodium;

import net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(SodiumWorldRenderer.class)
public class SodiumWorldRendererMixin {
//    @Shadow
//    private RenderSectionManager renderSectionManager;
//
//    @Inject(method = "drawChunkLayer", at = @At("HEAD"), cancellable = true)
//    private void subterrous$lucentCompat(RenderType renderLayer, ChunkRenderMatrices matrices, double x, double y, double z, CallbackInfo ci) {
//        if (renderLayer == STRenderTypes.RENDER_TYPES.getFirst()) {
//            this.renderSectionManager.renderLayer(matrices, STTerrainRenderPasses.LUCENT, x, y, z);
//            ci.cancel();
//        }
//    }
}
