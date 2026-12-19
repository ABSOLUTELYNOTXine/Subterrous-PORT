package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.platform.Services;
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
    public static final MapCodec<BuddingAmetrineBlock> CODEC = simpleCodec(BuddingAmetrineBlock::new);
    public static final int GROW_CHANCE = 5;
    private static final Direction[] DIRECTIONS = Direction.values();

    public MapCodec<BuddingAmetrineBlock> codec() {
        return CODEC;
    }
    public BuddingAmetrineBlock(Properties settings) {
        super(settings);
    }

    protected void randomTick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction direction = UPDATE_SHAPE_ORDER[random.nextInt(UPDATE_SHAPE_ORDER.length)];
            BlockPos blockPos = pos.relative(direction);
            BlockState blockState = world.getBlockState(blockPos);
            Block block = null;
            if (canGrowIn(blockState)) {
                if (random.nextBoolean()) {
                    block = Blocks.SMALL_AMETHYST_BUD;
                } else {
                    block = STBlocks.SMALL_CITRINE_BUD.get();
                }
            } else {
                if (blockState.is(Blocks.SMALL_AMETHYST_BUD) && blockState.getValue(AmethystClusterBlock.FACING) == direction) {
                    block = Blocks.MEDIUM_AMETHYST_BUD;
                } else if (blockState.is(Blocks.MEDIUM_AMETHYST_BUD) && blockState.getValue(AmethystClusterBlock.FACING) == direction) {
                    block = Blocks.LARGE_AMETHYST_BUD;
                } else if (blockState.is(Blocks.LARGE_AMETHYST_BUD) && blockState.getValue(AmethystClusterBlock.FACING) == direction) {
                    block = Blocks.AMETHYST_CLUSTER;
                } else if (blockState.is(STBlocks.SMALL_CITRINE_BUD.get()) && blockState.getValue(CitrineClusterBlock.FACING) == direction) {
                    block = STBlocks.MEDIUM_CITRINE_BUD.get();
                } else if (blockState.is(STBlocks.MEDIUM_CITRINE_BUD.get()) && blockState.getValue(CitrineClusterBlock.FACING) == direction) {
                    block = STBlocks.LARGE_CITRINE_BUD.get();
                } else if (blockState.is(STBlocks.LARGE_CITRINE_BUD.get()) && blockState.getValue(CitrineClusterBlock.FACING) == direction) {
                    block = STBlocks.CITRINE_CLUSTER.get();
                }
            }

            if (block != null) {
                BlockState blockState2 = block.defaultBlockState().setValue(CitrineClusterBlock.FACING, direction).setValue(CitrineClusterBlock.WATERLOGGED, blockState.getFluidState().getType() == Fluids.WATER);
                world.setBlockAndUpdate(blockPos, blockState2);
            } else if (random.nextInt(5) == 0 && Services.CONFIG.getBoolConfigValue("buddingAmetrineCanConvert") && blockState.is(STBlocks.CITRINE_BLOCK.get()) || blockState.is(Blocks.AMETHYST_BLOCK)) {
                world.setBlockAndUpdate(blockPos, STBlocks.AMETRINE_BLOCK.get().defaultBlockState());
            }

        }
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        RandomSource randomsource = level.random;
        if (randomsource.nextFloat() < 0.2f) {
            for (Direction direction : Direction.values()) {
                BlockPos blockpos = pos.relative(direction);
                if (!level.getBlockState(blockpos).isSolidRender(level, blockpos)) {
                    Direction.Axis direction$axis = direction.getAxis();
                    double d1 = direction$axis == Direction.Axis.X ? (double) 0.5F + (double) 0.5625F * (double) direction.getStepX() : (double) randomsource.nextFloat();
                    double d2 = direction$axis == Direction.Axis.Y ? (double) 0.5F + (double) 0.5625F * (double) direction.getStepY() : (double) randomsource.nextFloat();
                    double d3 = direction$axis == Direction.Axis.Z ? (double) 0.5F + (double) 0.5625F * (double) direction.getStepZ() : (double) randomsource.nextFloat();
                    level.addParticle(STParticles.CITRINE_GLIMMER.get(), (double) pos.getX() + d1, (double) pos.getY() + d2, (double) pos.getZ() + d3, 0.0F, 0.0F, 0.0F);
                }
            }
        }
        if (Services.CONFIG.getBoolConfigValue("buddingAmethystAmbientSounds")) {
            if (random.nextFloat() < 0.006f) {
                level.playLocalSound(pos, STSounds.AMETHYST_TWINKLE.get(), SoundSource.BLOCKS, 0.3f, 0.75f + random.nextFloat() / 2, false);
            }
        }
        super.animateTick(state, level, pos, random);
    }

    public static boolean canGrowIn(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER) && state.getFluidState().getAmount() == 8;
    }
}
