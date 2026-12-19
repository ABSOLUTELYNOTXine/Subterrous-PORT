package net.hecco.subterrous.mixin.sodium;

import net.caffeinemc.mods.sodium.client.render.chunk.terrain.DefaultTerrainRenderPasses;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(DefaultTerrainRenderPasses.class)
public class DefaultTerrainRenderPassesMixin {
//    @Mutable
//    @Shadow @Final public static TerrainRenderPass[] ALL;
//
//    @Inject(method = "<clinit>", at = @At("TAIL"))
//    private static void subterrous$lucentPass(CallbackInfo ci) {
//        Subterrous.LOGGER.info("ran clinit pass");
//        TerrainRenderPass[] old = ALL;
//        TerrainRenderPass[] extended = Arrays.copyOf(old, old.length + 1);
//        extended[old.length] = STTerrainRenderPasses.LUCENT;
//
//        ALL = extended;
//        Subterrous.LOGGER.info(Arrays.toString(ALL));
//    }
}
