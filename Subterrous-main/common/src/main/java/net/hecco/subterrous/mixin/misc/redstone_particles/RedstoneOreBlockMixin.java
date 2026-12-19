package net.hecco.subterrous.mixin.misc.redstone_particles;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RedStoneOreBlock.class)
public abstract class RedstoneOreBlockMixin {
    @Inject(method = "spawnParticles", at = @At("HEAD"), cancellable = true)
    private static void subterrous$spawnSparkParticles(Level world, BlockPos pos, CallbackInfo ci) {
        if (world.isClientSide && Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            RandomSource random = world.random;
            Direction[] var5 = Direction.values();
            for (Direction direction : var5) {
                if (world.random.nextBoolean()) {
                    BlockPos blockPos = pos.relative(direction);
                    if (!world.getBlockState(blockPos).isSolidRender(world, blockPos)) {
                        Direction.Axis axis = direction.getAxis();
                        double e = axis == Direction.Axis.X ? 0.5 + 0.5625 * (double) direction.getStepX() : (double) random.nextFloat();
                        double f = axis == Direction.Axis.Y ? 0.5 + 0.5625 * (double) direction.getStepY() : (double) random.nextFloat();
                        double g = axis == Direction.Axis.Z ? 0.5 + 0.5625 * (double) direction.getStepZ() : (double) random.nextFloat();
                        world.addParticle(STParticles.REDSTONE_GLEAM.get(), (double) pos.getX() + e, (double) pos.getY() + f, (double) pos.getZ() + g, world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1), 0.05f * world.random.nextFloat(), world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1));
                    }
                }
            }
            ci.cancel();
        }
    }

    @Unique
    public void onBroken(LevelAccessor world, BlockPos pos, BlockState state) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            if (state.getValue(BlockStateProperties.LIT)) {
                for (int i = 0; i < 20; i++) {
                    world.addParticle(STParticles.REDSTONE_SPARK.get(), (double) pos.getX() + world.getRandom().nextFloat(), (double) pos.getY() + world.getRandom().nextFloat(), (double) pos.getZ() + world.getRandom().nextFloat(), 0.0, 0.0, 0.0);
                }
            }
        }
    }
    @Unique
    protected void scheduledTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (Services.CONFIG.getBoolConfigValue("revampedRedstoneComponentParticles")) {
            world.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, true));
        }
    }
}
