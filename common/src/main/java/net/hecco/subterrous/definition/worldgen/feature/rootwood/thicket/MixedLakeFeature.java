package net.hecco.subterrous.definition.worldgen.feature.rootwood.thicket;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
//crudely built off LakeFeature
public class MixedLakeFeature extends Feature<MixedLakeFeature.Configuration> {
    private static final BlockState AIR = Blocks.CAVE_AIR.defaultBlockState();

    public MixedLakeFeature(Codec<Configuration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<Configuration> ctx) {
        BlockPos blockpos = ctx.origin();
        WorldGenLevel worldgenlevel = ctx.level();
        RandomSource randomsource = ctx.random();
        Configuration configuration = ctx.config();
        if (blockpos.getY() <= worldgenlevel.getMinBuildHeight() + 4) {
            return false;
        } else {
            blockpos = blockpos.below(4);
            boolean[] aboolean = new boolean[2048];
            int i = randomsource.nextInt(4) + 4;

            for(int j = 0; j < i; ++j) {
                double d0 = randomsource.nextDouble() * 6.0D + 3.0D;
                double d1 = randomsource.nextDouble() * 4.0D + 2.0D;
                double d2 = randomsource.nextDouble() * 6.0D + 3.0D;
                double d3 = randomsource.nextDouble() * (16.0D - d0 - 2.0D) + 1.0D + d0 / 2.0D;
                double d4 = randomsource.nextDouble() * (8.0D - d1 - 4.0D) + 2.0D + d1 / 2.0D;
                double d5 = randomsource.nextDouble() * (16.0D - d2 - 2.0D) + 1.0D + d2 / 2.0D;

                for(int l = 1; l < 15; ++l) {
                    for(int i1 = 1; i1 < 15; ++i1) {
                        for(int j1 = 1; j1 < 7; ++j1) {
                            double d6 = ((double) l - d3) / (d0 / 2.0D);
                            double d7 = ((double) j1 - d4) / (d1 / 2.0D);
                            double d8 = ((double) i1 - d5) / (d2 / 2.0D);
                            double d9 = d6 * d6 + d7 * d7 + d8 * d8;
                            if (d9 < 1.0D) {
                                aboolean[(l * 16 + i1) * 8 + j1] = true;
                            }
                        }
                    }
                }
            }

            BlockState fluid = configuration.fluid().getState(randomsource, blockpos);

            for(int k1 = 0; k1 < 16; ++k1) {
                for(int k = 0; k < 16; ++k) {
                    for(int l2 = 0; l2 < 8; ++l2) {
                        boolean flag = !aboolean[(k1 * 16 + k) * 8 + l2] && (k1 < 15 && aboolean[((k1 + 1) * 16 + k) * 8 + l2] || k1 > 0 && aboolean[((k1 - 1) * 16 + k) * 8 + l2] || k < 15 && aboolean[(k1 * 16 + k + 1) * 8 + l2] || k > 0 && aboolean[(k1 * 16 + (k - 1)) * 8 + l2] || l2 < 7 && aboolean[(k1 * 16 + k) * 8 + l2 + 1] || l2 > 0 && aboolean[(k1 * 16 + k) * 8 + (l2 - 1)]);
                        if (flag) {
                            BlockState state = worldgenlevel.getBlockState(blockpos.offset(k1, l2, k));
                            if (l2 < 4) {
                                if (!state.isSolid() && state != fluid) {
                                    if ((k1 < 15 && aboolean[((k1 + 1) * 16 + k) * 8 + l2]) || (k1 > 0 && aboolean[((k1 - 1) * 16 + k) * 8 + l2]) || (k < 15 && aboolean[(k1 * 16 + k + 1) * 8 + l2]) || (k > 0 && aboolean[(k1 * 16 + (k - 1)) * 8 + l2]) || (l2 < 7 && aboolean[(k1 * 16 + k) * 8 + l2 + 1]) || (l2 > 0 && aboolean[(k1 * 16 + k) * 8 + l2 - 1])) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            for(int l1 = 0; l1 < 16; ++l1) {
                for(int i2 = 0; i2 < 16; ++i2) {
                    for(int i3 = 0; i3 < 8; ++i3) {
                        if (aboolean[(l1 * 16 + i2) * 8 + i3]) {
                            BlockPos blockpos1 = blockpos.offset(l1, i3, i2);
                            if (this.canReplaceBlock(worldgenlevel.getBlockState(blockpos1))) {
                                boolean flag1 = i3 >= 4;
                                if (flag1) {
                                    worldgenlevel.setBlock(blockpos1, AIR, 2);
                                    worldgenlevel.scheduleTick(blockpos1, AIR.getBlock(), 0);
                                    this.markAboveForPostProcessing(worldgenlevel, blockpos1);
                                } else {
                                    worldgenlevel.setBlock(blockpos1, fluid, 2);
                                }
                            }
                        }
                    }
                }
            }

            BlockState barrier = configuration.barrier().getState(randomsource, blockpos);
            BlockState edgeBarrier = configuration.edgeBarrier().getState(randomsource, blockpos);
            BlockState lowerBarrier = configuration.lowerBarrier().getState(randomsource, blockpos);

            if (!barrier.isAir() || !edgeBarrier.isAir() || !lowerBarrier.isAir()) {
                for (int x = 0; x < 16; ++x) {
                    for (int z = 0; z < 16; ++z) {
                        for (int y = 0; y < 8; ++y) {
                            boolean isOuter = !aboolean[(x * 16 + z) * 8 + y] && (
                                    (x < 15 && aboolean[((x + 1) * 16 + z) * 8 + y]) || (x > 0 && aboolean[((x - 1) * 16 + z) * 8 + y]) ||
                                            (z < 15 && aboolean[(x * 16 + (z + 1)) * 8 + y]) || (z > 0 && aboolean[(x * 16 + (z - 1)) * 8 + y]) ||
                                            (y < 7 && aboolean[(x * 16 + z) * 8 + (y + 1)]) || (y > 0 && aboolean[(x * 16 + z) * 8 + (y - 1)])
                            );

                            if (!isOuter) continue;
                            if (y >= 4 && randomsource.nextInt(2) == 0) continue;

                            BlockPos pos = blockpos.offset(x, y, z);
                            BlockState state = worldgenlevel.getBlockState(pos);

                            if (!state.isSolid() || !canReplaceBlock(state)) continue;
                            boolean touchingFluid = worldgenlevel.getBlockState(pos.east()) == fluid || worldgenlevel.getBlockState(pos.west()) == fluid || worldgenlevel.getBlockState(pos.north()) == fluid || worldgenlevel.getBlockState(pos.south()) == fluid || worldgenlevel.getBlockState(pos.above()) == fluid || worldgenlevel.getBlockState(pos.below()) == fluid;

                            if (touchingFluid && !lowerBarrier.isAir()) {
                                if (worldgenlevel.getBlockState(pos.above()) != fluid && !barrier.isAir()) {
                                    worldgenlevel.setBlock(pos, barrier, 2);
                                } else {
                                    worldgenlevel.setBlock(pos, lowerBarrier, 2);
                                }
                                this.markAboveForPostProcessing(worldgenlevel, pos);
                                continue;
                            }

                            if (!edgeBarrier.isAir() && !worldgenlevel.getBlockState(pos.below()).isAir()) {
                                worldgenlevel.setBlock(pos, edgeBarrier, 2);
                                this.markAboveForPostProcessing(worldgenlevel, pos);
                                continue;
                            }

                            if (!barrier.isAir()) {
                                worldgenlevel.setBlock(pos, barrier, 2);
                                this.markAboveForPostProcessing(worldgenlevel, pos);
                            }
                        }
                    }
                }
            }

//            if (fluid.getFluidState().is(FluidTags.WATER)) {
//                for(int k2 = 0; k2 < 16; ++k2) {
//                    for(int k3 = 0; k3 < 16; ++k3) {
//                        BlockPos blockpos2 = blockpos.offset(k2, 4, k3);
//                        if (worldgenlevel.getBiome(blockpos2).value().shouldFreeze(worldgenlevel, blockpos2, false) && this.canReplaceBlock(worldgenlevel.getBlockState(blockpos2))) {
//                            worldgenlevel.setBlock(blockpos2, Blocks.ICE.defaultBlockState(), 2);
//                        }
//                    }
//                }
//            }
            return true;
        }
    }

    private boolean canReplaceBlock(BlockState state) {
        return !state.is(BlockTags.FEATURES_CANNOT_REPLACE);
    }

    public record Configuration(BlockStateProvider fluid, BlockStateProvider barrier, BlockStateProvider edgeBarrier, BlockStateProvider lowerBarrier) implements FeatureConfiguration {
        public static final Codec<Configuration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockStateProvider.CODEC.fieldOf("fluid").forGetter(Configuration::fluid),
                BlockStateProvider.CODEC.fieldOf("barrier").forGetter(Configuration::barrier),
                BlockStateProvider.CODEC.fieldOf("edgeBarrier").forGetter(Configuration::edgeBarrier),
                BlockStateProvider.CODEC.fieldOf("lowerBarrier").forGetter(Configuration::lowerBarrier)
        ).apply(instance, Configuration::new));
    }
}