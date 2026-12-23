package net.hecco.subterrous.definition.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

/**
 * A torch that emits the source mod's gem-specific gleam particle instead of vanilla flame.
 */
public class CrystalTorchBlock extends TorchBlock {
    protected final Supplier<SimpleParticleType> flameParticle;

    public CrystalTorchBlock(Supplier<SimpleParticleType> flameParticle, BlockBehaviour.Properties properties) {
        super(properties, flameParticle.get());
        this.flameParticle = flameParticle;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextFloat() < 0.5F) {
            double x = pos.getX() + 0.5D + (random.nextFloat() - 0.5D) / 8.0D;
            double y = pos.getY() + 0.7D + (random.nextFloat() - 0.5D) / 8.0D;
            double z = pos.getZ() + 0.5D + (random.nextFloat() - 0.5D) / 8.0D;
            level.addParticle(flameParticle.get(), x, y, z, 0.0D, 0.0D, 0.0D);
        }
    }
}
