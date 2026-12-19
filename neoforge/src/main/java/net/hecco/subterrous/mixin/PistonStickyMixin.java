package net.hecco.subterrous.mixin;

import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.extensions.IBlockExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(IBlockExtension.class)
public interface PistonStickyMixin {

    @Inject(method = "isStickyBlock", at = @At("HEAD"), cancellable = true)
    default void subterrous$sparkgelBlockStickiness(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.is(STBlocks.SPARKGEL_BLOCK.get())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "canStickTo", at = @At("HEAD"), cancellable = true)
    default void subterrous$sparkgelBlockOtherStickBehavior(BlockState state1, BlockState state2, CallbackInfoReturnable<Boolean> cir) {
        if (state1.is(STBlocks.SPARKGEL_BLOCK.get())) {
            cir.setReturnValue(true);
        } else if (state2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            cir.setReturnValue(true);
        }
    }

}

