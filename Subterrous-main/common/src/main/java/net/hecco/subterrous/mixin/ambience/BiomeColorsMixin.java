package net.hecco.subterrous.mixin.ambience;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBiomes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FastColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.time.LocalDate;
import java.time.Month;

@Mixin(BiomeColors.class)
public abstract class BiomeColorsMixin {

    @ModifyReturnValue(method = "getAverageWaterColor", at = @At("RETURN"))
    private static int subterrous$depthWater(int original, @Local(argsOnly = true) BlockPos pos) {
        if (Services.CONFIG.getBoolConfigValue("depthWaterColorFade") && Minecraft.getInstance().level != null && Minecraft.getInstance().level.dimension() == Level.OVERWORLD) {
            if (Minecraft.getInstance().level.getBiome(pos).is(STBiomes.ROOTWOOD_THICKET)) {
                if (LocalDate.now().getMonth() == Month.APRIL && LocalDate.now().getDayOfMonth() == 1) {
                    return 0xdfd41d;
                }
            }
            return FastColor.ARGB32.lerp(1 - ((float) (Math.clamp(pos.getY(), -16, 24) + 16) / (24 + 16)), original, FastColor.ARGB32.lerp(0.8f, original,0x616468));
        }
        return original;
    }
}
