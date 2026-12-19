package net.hecco.subterrous.mixin.bulwark;

import net.hecco.subterrous.definition.entity.bulwark.BulwarkEntity;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(EntityRenderDispatcher.class)
public class EntityRendererDispatcherMixin {
    @ModifyArgs(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;renderHitbox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/entity/Entity;FFFF)V"))
    private static void subterrous$bulwarkCollisionBoxColor(Args args) {
        if (args.get(2) instanceof BulwarkEntity) {
            args.set(4, 0.0f);
            args.set(6, 0.0f);
        }
    }
}
