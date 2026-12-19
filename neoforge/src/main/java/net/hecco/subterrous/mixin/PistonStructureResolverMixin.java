package net.hecco.subterrous.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.definition.block.SparkgelBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.piston.PistonStructureResolver;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PistonStructureResolver.class)
public abstract class PistonStructureResolverMixin {

    @Shadow public abstract Direction getPushDirection();

    @Unique
    private static Direction subterrous$getSparkgelDirection(BlockState state) {
        return switch (state.getValue(SparkgelBlock.FACE)) {
            case FLOOR -> Direction.UP;
            case CEILING -> Direction.DOWN;
            case WALL -> state.getValue(SparkgelBlock.FACING);
        };
    }

    @ModifyExpressionValue(method = "addBranchingBlocks", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canStickTo(Lnet/minecraft/world/level/block/state/BlockState;)Z", ordinal = 0))
    private boolean subterrous$sparkgelBranchingBehavior(boolean original, @Local(ordinal = 0) BlockState blockState, @Local(ordinal = 1) BlockState blockState2, @Local Direction direction) {
        if (blockState.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return direction != subterrous$getSparkgelDirection(blockState);
        }

        if (blockState2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return direction.getOpposite() != subterrous$getSparkgelDirection(blockState2);
        }

        return original;
    }

    @ModifyExpressionValue(method = "addBranchingBlocks", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canStickTo(Lnet/minecraft/world/level/block/state/BlockState;)Z", ordinal = 1))
    private boolean subterrous$sparkgelBranchingBehavior2(boolean original, @Local(ordinal = 0) BlockState blockState, @Local(ordinal = 1) BlockState blockState2, @Local Direction direction) {
        if (blockState.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return direction != subterrous$getSparkgelDirection(blockState);
        }

        if (blockState2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return direction.getOpposite() != subterrous$getSparkgelDirection(blockState2);
        }

        return original;
    }

    @ModifyExpressionValue(method = "addBlockLine", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canStickTo(Lnet/minecraft/world/level/block/state/BlockState;)Z", ordinal = 0))
    private boolean subterrous$sparkgelBlockLineBehavior(boolean original, @Local(ordinal = 1) BlockState blockState2, @Local(ordinal = 0) BlockState blockState) {
        if (blockState.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return getPushDirection() != subterrous$getSparkgelDirection(blockState);
        }
        if (blockState2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return getPushDirection() != subterrous$getSparkgelDirection(blockState2).getOpposite();
        }
        return original;
    }

    @ModifyExpressionValue(method = "addBlockLine", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;canStickTo(Lnet/minecraft/world/level/block/state/BlockState;)Z", ordinal = 1))
    private boolean subterrous$sparkgelBlockLineBehavior2(boolean original, @Local(ordinal = 1) BlockState blockState2, @Local(ordinal = 0) BlockState blockState) {
        if (blockState.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return getPushDirection() != subterrous$getSparkgelDirection(blockState);
        }
        if (blockState2.is(STBlocks.SPARKGEL_BLOCK.get())) {
            return getPushDirection() != subterrous$getSparkgelDirection(blockState2).getOpposite();
        }
        return original;
    }
}
