package net.hecco.subterrous.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

//    @Shadow @Nullable private ClientLevel level;
//
//    @Shadow protected abstract void renderSectionLayer(RenderType renderType, double x, double y, double z, Matrix4f frustrumMatrix, Matrix4f projectionMatrix);
//
//    @Inject(method = "renderLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/LevelRenderer;renderSectionLayer(Lnet/minecraft/client/renderer/RenderType;DDDLorg/joml/Matrix4f;Lorg/joml/Matrix4f;)V", ordinal = 6, shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILHARD)
//    private void subterrous$addRenderTypes(DeltaTracker deltaTracker, boolean renderBlockOutline, Camera camera, GameRenderer gameRenderer, LightTexture lightTexture, Matrix4f frustumMatrix, Matrix4f projectionMatrix, CallbackInfo ci) {
//        this.level.getProfiler().popPush("subterrous_rendertypes");
//        for (RenderType type : STRenderTypes.RENDER_TYPES) {
//            renderSectionLayer(type, camera.getPosition().x, camera.getPosition().y, camera.getPosition().z, frustumMatrix, projectionMatrix);
//        }
//    }
//
//    @Inject(method = "renderSectionLayer", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/VertexBuffer;draw()V", shift = At.Shift.AFTER))
//    private void subterrous$renderBrightPass(RenderType renderType, double x, double y, double z, Matrix4f frustrumMatrix, Matrix4f projectionMatrix, CallbackInfo ci, @Local(ordinal = 0) SectionRenderDispatcher.RenderSection section) {
//        if (renderType == STRenderTypes.RENDER_TYPES.getFirst()) {
//            VertexBuffer vb = section.getBuffer(renderType);
//            RenderSystem.depthMask(false);
//            RenderSystem.enableBlend();
//            RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.DST_COLOR, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.DST_ALPHA, GlStateManager.DestFactor.ONE_MINUS_DST_ALPHA);
//            vb.bind();
//            vb.draw();
//            vb.draw();
//            RenderSystem.defaultBlendFunc();
//            RenderSystem.depthMask(true);
//        }
//    }
}
