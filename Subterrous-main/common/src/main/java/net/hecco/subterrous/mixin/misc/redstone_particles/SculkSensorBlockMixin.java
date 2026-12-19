package net.hecco.subterrous.mixin.misc.redstone_particles;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SculkSensorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.SculkSensorPhase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SculkSensorBlock.class)
public abstract class SculkSensorBlockMixin {
    @Inject(method = "animateTick", at = @At("HEAD"), cancellable = true)
    public void subterrous$spawnSparkParticles(BlockState state, Level world, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            if (SculkSensorBlock.getPhase(state) == SculkSensorPhase.ACTIVE) {
                Direction direction = Direction.getRandom(random);
                if (direction != Direction.UP && direction != Direction.DOWN) {
                    double d = (double) pos.getX() + 0.5 + (direction.getStepX() == 0 ? 0.5 - random.nextDouble() : (double) direction.getStepX() * 0.6);
                    double e = (double) pos.getY() + 0.25;
                    double f = (double) pos.getZ() + 0.5 + (direction.getStepZ() == 0 ? 0.5 - random.nextDouble() : (double) direction.getStepZ() * 0.6);
                    double g = (double) random.nextFloat() * 0.03;
                    world.addParticle(STParticles.SCULK_REDSTONE_GLEAM.get(), d, e, f, 0.0, g, 0.0);
                }
            }
            ci.cancel();
        }
    }
}
