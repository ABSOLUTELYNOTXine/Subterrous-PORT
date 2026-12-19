package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class RedstoneDustSoundTypeMixin {

    @Inject(method = "getSoundType", at = @At("HEAD"), cancellable = true)
    private void subterrous$changeSoundTypes(BlockState state, CallbackInfoReturnable<SoundType> cir) {
        if (state.is(Blocks.REDSTONE_WIRE) && Services.CONFIG.getBoolConfigValue("redstoneDustSounds")) {
            cir.setReturnValue(STSounds.REDSTONE_DUST.get());
            cir.cancel();
        }
        if (state.is(Blocks.REDSTONE_BLOCK)) {
            cir.setReturnValue(STSounds.REDSTONE_CRYSTAL.get());
            cir.cancel();
        }
    }
}
