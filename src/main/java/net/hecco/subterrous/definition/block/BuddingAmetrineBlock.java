package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.config.STConfig;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AmethystBlock;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingAmetrineBlock extends AmethystBlock {
    public static final int GROW_CHANCE = 5;

    public BuddingAmetrineBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(GROW_CHANCE) != 0) {
            return;
        }

        Direction direction = UPDATE_SHAPE_ORDER[random.nextInt(UPDATE_SHAPE_ORDER.length)];
        BlockPos budPos = pos.relative(direction);
        BlockState existing = level.getBlockState(budPos);
        Block nextStage = null;

        if (canGrowIn(existing)) {
            nextStage = random.nextBoolean() ? Blocks.SMALL_AMETHYST_BUD : STBlocks.SMALL_CITRINE_BUD.get();
        } else if (existing.is(Blocks.SMALL_AMETHYST_BUD)
                && existing.getValue(AmethystClusterBlock.FACING) == direction) {
            nextStage = Blocks.MEDIUM_AMETHYST_BUD;
        } else if (existing.is(Blocks.MEDIUM_AMETHYST_BUD)
                && existing.getValue(AmethystClusterBlock.FACING) == direction) {
            nextStage = Blocks.LARGE_AMETHYST_BUD;
        } else if (existing.is(Blocks.LARGE_AMETHYST_BUD)
                && existing.getValue(AmethystClusterBlock.FACING) == direction) {
            nextStage = Blocks.AMETHYST_CLUSTER;
        } else if (existing.is(STBlocks.SMALL_CITRINE_BUD.get())
                && existing.getValue(CitrineClusterBlock.FACING) == direction) {
            nextStage = STBlocks.MEDIUM_CITRINE_BUD.get();
        } else if (existing.is(STBlocks.MEDIUM_CITRINE_BUD.get())
                && existing.getValue(CitrineClusterBlock.FACING) == direction) {
            nextStage = STBlocks.LARGE_CITRINE_BUD.get();
        } else if (existing.is(STBlocks.LARGE_CITRINE_BUD.get())
                && existing.getValue(CitrineClusterBlock.FACING) == direction) {
            nextStage = STBlocks.CITRINE_CLUSTER.get();
        }

        if (nextStage != null) {
            BlockState grown = nextStage.defaultBlockState()
                    .setValue(CitrineClusterBlock.FACING, direction)
                    .setValue(CitrineClusterBlock.WATERLOGGED, existing.getFluidState().getType() == Fluids.WATER);
            level.setBlockAndUpdate(budPos, grown);
        } else if (random.nextInt(5) == 0
                && STConfig.BUDDING_AMETRINE_CAN_CONVERT.get()
                && (existing.is(STBlocks.CITRINE_BLOCK.get()) || existing.is(Blocks.AMETHYST_BLOCK))) {
            level.setBlockAndUpdate(budPos, STBlocks.AMETRINE_BLOCK.get().defaultBlockState());
        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        RandomSource levelRandom = level.random;
        if (levelRandom.nextFloat() < 0.2F) {
            for (Direction direction : Direction.values()) {
                BlockPos adjacent = pos.relative(direction);
                if (level.getBlockState(adjacent).isSolidRender(level, adjacent)) {
                    continue;
                }

                Direction.Axis axis = direction.getAxis();
                double x = axis == Direction.Axis.X
                        ? 0.5D + 0.5625D * direction.getStepX()
                        : levelRandom.nextFloat();
                double y = axis == Direction.Axis.Y
                        ? 0.5D + 0.5625D * direction.getStepY()
                        : levelRandom.nextFloat();
                double z = axis == Direction.Axis.Z
                        ? 0.5D + 0.5625D * direction.getStepZ()
                        : levelRandom.nextFloat();

                level.addParticle(
                        STParticles.CITRINE_GLIMMER.get(),
                        pos.getX() + x, pos.getY() + y, pos.getZ() + z,
                        0.0D, 0.0D, 0.0D
                );
            }
        }

        if (random.nextFloat() < 0.006F) {
            level.playLocalSound(
                    pos, STSounds.AMETHYST_TWINKLE.get(), SoundSource.BLOCKS,
                    0.3F, 0.75F + random.nextFloat() / 2.0F, false
            );
        }
    }

    public static boolean canGrowIn(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().getAmount() == 8;
    }
}
