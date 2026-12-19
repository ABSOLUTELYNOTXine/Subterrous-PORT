package net.hecco.subterrous.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.definition.block.SparkgelBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(PistonStructureResolver.class)
public abstract class PistonStructureResolverMixin {

    @Shadow @Final private Direction pushDirection;

    @Inject(method = "isSticky", at = @At("HEAD"), cancellable = true)
    private static void subterrous$sparkgelBlockStickiness(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.is(STBlocks.SPARKGEL_BLOCK.get())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "canStickToEachOther", at = @At("HEAD"), cancellable = true)
    private static void subterrous$sparkgelBlockOtherStickBehavior(BlockState state1, BlockState state2, CallbackInfoReturnable<Boolean> cir) {
        if (state1.is(STBlocks.SPARKGEL_BLOCK.get())) {
            cir.setReturnValue(true);
        } else if (state2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            cir.setReturnValue(true);
        }
    }

    @ModifyExpressionValue(method = "addBranchingBlocks", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/piston/PistonStructureResolver;canStickToEachOther(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean subterrous$sparkgelBranchingBehavior(boolean original, @Local(ordinal = 0) BlockState blockState, @Local(ordinal = 1) BlockState blockState2, @Local Direction direction) {
        if (blockState.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return direction != subterrous$getSparkgelDirection(blockState);
        }

        if (blockState2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return direction.getOpposite() != subterrous$getSparkgelDirection(blockState2);
        }

        return original;
    }

    @Unique
    private static Direction subterrous$getSparkgelDirection(BlockState state) {
        return switch (state.getValue(SparkgelBlock.FACE)) {
            case FLOOR -> Direction.UP;
            case CEILING -> Direction.DOWN;
            case WALL -> state.getValue(SparkgelBlock.FACING);
        };
    }

    @ModifyExpressionValue(method = "addBlockLine", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/piston/PistonStructureResolver;canStickToEachOther(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean subterrous$sparkgelBlockLineBehavior(boolean original, @Local(ordinal = 1) BlockState blockState2, @Local(ordinal = 0) BlockState blockState) {
        if (blockState.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return pushDirection != subterrous$getSparkgelDirection(blockState);
        }
        if (blockState2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return pushDirection != subterrous$getSparkgelDirection(blockState2).getOpposite();
        }
        return original;
    }
}

