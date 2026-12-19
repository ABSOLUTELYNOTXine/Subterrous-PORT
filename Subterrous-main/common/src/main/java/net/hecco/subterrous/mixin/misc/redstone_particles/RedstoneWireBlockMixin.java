package net.hecco.subterrous.mixin.misc.redstone_particles;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RedStoneWireBlock.class)
public abstract class RedstoneWireBlockMixin {
    @Inject(method = "spawnParticlesAlongLine", at = @At("HEAD"), cancellable = true)
    private void subterrous$spawnSparkParticles(Level world, RandomSource random, BlockPos pos, Vec3 color, Direction direction, Direction direction2, float f, float g, CallbackInfo ci) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            float h = g - f;
            if (!(random.nextFloat() >= 0.2F * h)) {
                float j = f + h * random.nextFloat();
                double d = 0.5 + (double) (0.4375F * (float) direction.getStepX()) + (double) (j * (float) direction2.getStepX());
                double e = 0.5 + (double) (0.4375F * (float) direction.getStepY()) + (double) (j * (float) direction2.getStepY());
                double k = 0.5 + (double) (0.4375F * (float) direction.getStepZ()) + (double) (j * (float) direction2.getStepZ());
                world.addParticle(STParticles.TINTED_REDSTONE_GLEAM.get(), (double) pos.getX() + d, (double) pos.getY() + e, (double) pos.getZ() + k, (double) world.getBlockState(pos).getValue(BlockStateProperties.POWER) / 15, 0.0, 0.0);
            }
            ci.cancel();
        }
    }
}
