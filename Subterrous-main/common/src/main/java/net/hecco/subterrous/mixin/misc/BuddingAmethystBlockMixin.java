package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BuddingAmethystBlock.class)
public abstract class BuddingAmethystBlockMixin extends AmethystBlock {

    public BuddingAmethystBlockMixin(Properties p_151999_) {
        super(p_151999_);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (Services.CONFIG.getBoolConfigValue("buddingAmethystAmbientSounds")) {
            if (state.is(Blocks.BUDDING_AMETHYST)) {
                if (random.nextFloat() < 0.006f) {
                    level.playLocalSound(pos, STSounds.AMETHYST_TWINKLE.get(), SoundSource.BLOCKS, 0.3f, 0.75f + random.nextFloat() / 2, false);
                }
            }
        }
        super.animateTick(state, level, pos, random);
    }
}
