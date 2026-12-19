package net.hecco.subterrous.mixin.misc.redstone_particles;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RedstoneTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RedstoneTorchBlock.class)
public abstract class RedstoneTorchBlockMixin {
    @Inject(method = "animateTick", at = @At("HEAD"), cancellable = true)
    public void subterrous$spawnSparkParticles(BlockState state, Level world, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            if (state.getValue(BlockStateProperties.LIT)) {
                double d = (double) pos.getX() + 0.5 + (random.nextDouble() - 0.5) * 0.2;
                double e = (double) pos.getY() + 0.7 + (random.nextDouble() - 0.5) * 0.2;
                double f = (double) pos.getZ() + 0.5 + (random.nextDouble() - 0.5) * 0.2;
                world.addParticle(STParticles.REDSTONE_GLEAM.get(), d, e, f, world.random.nextFloat() / 15 * (world.random.nextBoolean() ? 1 : -1), 0.025f * world.random.nextFloat(), world.random.nextFloat() / 15 * (world.random.nextBoolean() ? 1 : -1));
            }
            ci.cancel();
        }
    }
}
