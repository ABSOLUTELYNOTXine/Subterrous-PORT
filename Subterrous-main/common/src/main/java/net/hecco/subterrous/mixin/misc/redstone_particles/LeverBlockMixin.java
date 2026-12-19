package net.hecco.subterrous.mixin.misc.redstone_particles;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LeverBlock.class)
public abstract class LeverBlockMixin {
    @Inject(method = "makeParticle", at = @At("HEAD"), cancellable = true)
    private static void subterrous$spawnSparkParticles(BlockState state, LevelAccessor world, BlockPos pos, float alpha, CallbackInfo ci) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            Direction direction2 = state.getValue(BlockStateProperties.HORIZONTAL_FACING).getOpposite();
            RandomSource random = RandomSource.create();
            if (state.getValue(BlockStateProperties.ATTACH_FACE) == AttachFace.CEILING) {
                direction2 = Direction.UP;
            } else if (state.getValue(BlockStateProperties.ATTACH_FACE) == AttachFace.FLOOR) {
                direction2 = Direction.DOWN;
            }
            Direction direction = state.getValue(BlockStateProperties.HORIZONTAL_FACING).getOpposite();
            double d = (double) pos.getX() + 0.5 + 0.1 * (double) direction.getStepX() + 0.2 * (double) direction2.getStepX();
            double e = (double) pos.getY() + 0.5 + 0.1 * (double) direction.getStepY() + 0.2 * (double) direction2.getStepY();
            double f = (double) pos.getZ() + 0.5 + 0.1 * (double) direction.getStepZ() + 0.2 * (double) direction2.getStepZ();
            world.addParticle(STParticles.REDSTONE_GLEAM.get(), d, e, f, random.nextFloat() / 15 * (random.nextBoolean() ? 1 : -1), 0.025f * random.nextFloat(), random.nextFloat() / 15 * (random.nextBoolean() ? 1 : -1));
            ci.cancel();
        }
    }
}
