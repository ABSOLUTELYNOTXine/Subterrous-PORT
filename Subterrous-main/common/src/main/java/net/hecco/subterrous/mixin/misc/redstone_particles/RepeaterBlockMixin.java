package net.hecco.subterrous.mixin.misc.redstone_particles;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RepeaterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RepeaterBlock.class)
public abstract class RepeaterBlockMixin {
    @Inject(method = "animateTick", at = @At("HEAD"), cancellable = true)
    public void subterrous$spawnSparkParticles(BlockState state, Level world, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            if (state.getValue(BlockStateProperties.POWERED)) {
                Direction direction = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
                double d = (double) pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.2;
                double e = (double) pos.getY() + 0.4 + (random.nextDouble() - 0.5) * 0.2;
                double f = (double) pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.2;
                float g = -5.0F;
                if (random.nextBoolean()) {
                    g = (float) (state.getValue(BlockStateProperties.DELAY) * 2 - 1);
                }

                g /= 16.0F;
                double h = g * (float) direction.getStepX();
                double i = g * (float) direction.getStepZ();
                world.addParticle(STParticles.REDSTONE_GLEAM.get(), d + h, e, f + i, world.random.nextFloat() / 15 * (world.random.nextBoolean() ? 1 : -1), 0.025f * world.random.nextFloat(), world.random.nextFloat() / 15 * (world.random.nextBoolean() ? 1 : -1));
            }
            ci.cancel();
        }
    }
}
