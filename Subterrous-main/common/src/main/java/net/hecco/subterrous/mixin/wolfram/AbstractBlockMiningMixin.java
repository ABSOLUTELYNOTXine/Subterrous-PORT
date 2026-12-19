package net.hecco.subterrous.mixin.wolfram;

import net.hecco.subterrous.registry.misc.STAttributes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public abstract class AbstractBlockMiningMixin {

    @Inject(method = "getDestroyProgress", at = @At("HEAD"), cancellable = true)
    private void subterrous$addSpecialWolframTraits(BlockState state, Player player, BlockGetter world, BlockPos pos, CallbackInfoReturnable<Float> cir) {
        double hardnessNegation = player.getAttributeValue(STAttributes.GENERIC_HARDNESS_NEGATION);
        float destroySpeed = state.getDestroySpeed(world, pos);
        int correctToolSpeed = player.hasCorrectToolForDrops(state) ? 30 : 100;
        float minHardness = 1.5F;

        if (hardnessNegation != 0.0D && destroySpeed >= minHardness) {
            float value = player.getDestroySpeed(state) / (minHardness + Math.max(0.0F, destroySpeed * (1.0F - (float) hardnessNegation) / 5.0F)) / correctToolSpeed;
            if (value >= 0.85f) {
                value = 1.05f;
            }
            cir.setReturnValue(value);
            cir.cancel();
        }
    }
}
