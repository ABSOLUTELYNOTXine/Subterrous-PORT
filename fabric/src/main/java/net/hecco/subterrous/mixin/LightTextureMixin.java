package net.hecco.subterrous.mixin;

import net.hecco.subterrous.definition.item.CitrineSpectaclesItem;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LightTexture.class)
public class LightTextureMixin {
    @Shadow @Final private Minecraft minecraft;

    @ModifyVariable(method = "updateLightTexture", at = @At(value = "STORE"), ordinal = 6)
    private float subterrous$sunGlassesGamma(float value) {
        if (CitrineSpectaclesItem.canLookThrough(minecraft.player)) {
            return (float) (Math.clamp( (0.4f + (100 - minecraft.options.gamma().get())/200), 0, 1) *  minecraft.player.getInventory().getArmor(3).get(STComponents.SUN_CHARGE.get()) / CitrineSpectaclesItem.getMaxCharge());
        }
        return value;
    }
}
