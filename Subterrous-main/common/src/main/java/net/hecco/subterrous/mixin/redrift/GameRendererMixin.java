package net.hecco.subterrous.mixin.redrift;

import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Shadow @Final private Minecraft minecraft;

    @ModifyVariable(method = "renderLevel", at = @At("STORE"), ordinal = 0)
    private int subterrous$redriftScreenEffect(int value) {
        if (Minecraft.getInstance().player != null && Minecraft.getInstance().player.hasEffect(STEffects.RED_FEVER)) {
            return 3;
        }
        return value;
    }
}
