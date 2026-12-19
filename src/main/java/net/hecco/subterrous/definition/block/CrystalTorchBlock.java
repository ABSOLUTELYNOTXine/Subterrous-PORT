package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.Supplier;

public class CrystalTorchBlock extends BaseTorchBlock {
    protected final Supplier<SimpleParticleType> flameParticle;

    public CrystalTorchBlock(Supplier<SimpleParticleType> flameParticle, BlockBehaviour.Properties properties) {
        super(properties);
        this.flameParticle = flameParticle;
    }

    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextFloat() < 0.5f) {
            double d0 = (double) pos.getX() + (double) 0.5F;
            double d1 = (double) pos.getY() + 0.7;
            double d2 = (double) pos.getZ() + (double) 0.5F;
            level.addParticle(flameParticle.get(), d0 + ((random.nextFloat() - 0.5f) / 8), d1 + ((random.nextFloat() - 0.5f) / 8), d2 + ((random.nextFloat() - 0.5f) / 8), 0.0F, 0.0F, 0.0F);
        }
    }

    @Override
    protected MapCodec<? extends CrystalTorchBlock> codec() {
        return null;
    }
}
