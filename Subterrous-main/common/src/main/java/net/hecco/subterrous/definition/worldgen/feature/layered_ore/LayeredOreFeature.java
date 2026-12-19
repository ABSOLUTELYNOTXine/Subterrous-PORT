package net.hecco.subterrous.definition.worldgen.feature.layered_ore;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.BulkSectionAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

import java.util.BitSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class LayeredOreFeature extends Feature<LayeredOreConfiguration> {
    public LayeredOreFeature(Codec<LayeredOreConfiguration> codec) {
        super(codec);
    }

    public boolean place(FeaturePlaceContext<LayeredOreConfiguration> context) {
        int random = context.random().nextInt();

        RandomSource randomsource = RandomSource.create(random);

        BlockPos blockpos = context.origin();
        WorldGenLevel worldgenlevel = context.level();
        LayeredOreConfiguration oreconfiguration = context.config();

        double f = randomsource.nextFloat() * (float) Math.PI;

        if (placeOuter(oreconfiguration, blockpos, f, random, worldgenlevel)) {
            if (placeMiddle(oreconfiguration, blockpos, f, random, worldgenlevel)) {
                return placeInner(oreconfiguration, blockpos, f, random, worldgenlevel);
            }
        }
        return false;
    }

    private boolean placeOuter(LayeredOreConfiguration oreconfiguration, BlockPos blockpos, double f, int random, WorldGenLevel worldgenlevel) {
        RandomSource randomsource = RandomSource.create(random);
        float f1 = (float) oreconfiguration.outerSize / 8.0F;
        int i = Mth.ceil(((float) oreconfiguration.outerSize / 16.0F * 2.0F + 1.0F) / 2.0F);
        double minX = blockpos.getX() + Math.sin(f) * f1;
        double maxX = blockpos.getX() - Math.sin(f) * f1;
        double minZ = blockpos.getZ() + Math.cos(f) * f1;
        double maxZ = blockpos.getZ() - Math.cos(f) * f1;
        double minY = blockpos.getY() + randomsource.nextInt(3) - 2;
        double maxY = blockpos.getY() + randomsource.nextInt(3) - 2;
        int x = blockpos.getX() - Mth.ceil(f1) - i;
        int y = blockpos.getY() - 2 - i;
        int z = blockpos.getZ() - Mth.ceil(f1) - i;
        int width = 2 * (Mth.ceil(f1) + i);
        int height = 2 * (2 + i);

        for (int l1 = x; l1 <= x + width; ++l1) {
            for (int i2 = z; i2 <= z + width; ++i2) {
                if (y <= worldgenlevel.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, l1, i2)) {
                    return this.doPlace(worldgenlevel, randomsource, oreconfiguration, minX, maxX, minZ, maxZ, minY, maxY, x, y, z, width, height, oreconfiguration.outerSize, oreconfiguration.outerTargetStates);
                }
            }
        }

        return false;
    }

    private boolean placeMiddle(LayeredOreConfiguration oreconfiguration, BlockPos blockpos, double f, int random, WorldGenLevel worldgenlevel) {
        RandomSource randomsource = RandomSource.create(random);
        float f1 = (float) oreconfiguration.middleSize / 8.0F;
        int i = Mth.ceil(((float) oreconfiguration.middleSize / 16.0F * 2.0F + 1.0F) / 2.0F);
        double minX = blockpos.getX() + Math.sin(f) * f1;
        double maxX = blockpos.getX() - Math.sin(f) * f1;
        double minZ = blockpos.getZ() + Math.cos(f) * f1;
        double maxZ = blockpos.getZ() - Math.cos(f) * f1;
        double minY = blockpos.getY() + randomsource.nextInt(3) - 2;
        double maxY = blockpos.getY() + randomsource.nextInt(3) - 2;
        int x = blockpos.getX() - Mth.ceil(f1) - i;
        int y = blockpos.getY() - 2 - i;
        int z = blockpos.getZ() - Mth.ceil(f1) - i;
        int width = 2 * (Mth.ceil(f1) + i);
        int height = 2 * (2 + i);

        for (int l1 = x; l1 <= x + width; ++l1) {
            for (int i2 = z; i2 <= z + width; ++i2) {
                if (y <= worldgenlevel.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, l1, i2)) {
                    return this.doPlace(worldgenlevel, randomsource, oreconfiguration, minX, maxX, minZ, maxZ, minY, maxY, x, y, z, width, height, oreconfiguration.middleSize + RandomSource.create().nextIntBetweenInclusive(-2, 0), oreconfiguration.middleTargetStates);
                }
            }
        }

        return false;
    }

    private boolean placeInner(LayeredOreConfiguration oreconfiguration, BlockPos blockpos, double f, int random, WorldGenLevel worldgenlevel) {
        RandomSource randomsource = RandomSource.create(random);
        float f1 = (float) oreconfiguration.innerSize / 8.0F;
        int i = Mth.ceil(((float) oreconfiguration.innerSize / 16.0F * 2.0F + 1.0F) / 2.0F);
        double minX = blockpos.getX() + Math.sin(f) * f1;
        double maxX = blockpos.getX() - Math.sin(f) * f1;
        double minZ = blockpos.getZ() + Math.cos(f) * f1;
        double maxZ = blockpos.getZ() - Math.cos(f) * f1;
        double minY = blockpos.getY() + randomsource.nextInt(3) - 2;
        double maxY = blockpos.getY() + randomsource.nextInt(3) - 2;
        int x = blockpos.getX() - Mth.ceil(f1) - i;
        int y = blockpos.getY() - 2 - i;
        int z = blockpos.getZ() - Mth.ceil(f1) - i;
        int width = 2 * (Mth.ceil(f1) + i);
        int height = 2 * (2 + i);

        for (int l1 = x; l1 <= x + width; ++l1) {
            for (int i2 = z; i2 <= z + width; ++i2) {
                if (y <= worldgenlevel.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, l1, i2)) {
                    return this.doPlace(worldgenlevel, randomsource, oreconfiguration, minX, maxX, minZ, maxZ, minY, maxY, x, y, z, width, height, oreconfiguration.innerSize + RandomSource.create().nextIntBetweenInclusive(-2, 1), oreconfiguration.innerTargetStates);
                }
            }
        }

        return false;
    }

    protected boolean doPlace(WorldGenLevel level, RandomSource random, LayeredOreConfiguration config, double minX, double maxX, double minZ, double maxZ, double minY, double maxY, int x, int y, int z, int width, int height, int size, List<LayeredOreConfiguration.TargetBlockState> targetStates) {
        int i = 0;
        BitSet bitset = new BitSet(width * height * width);
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
        double[] adouble = new double[size * 4];

        for (int k = 0; k < size; ++k) {
            float f = (float) k / (float) size;
            double d0 = Mth.lerp(f, minX, maxX);
            double d1 = Mth.lerp(f, minY, maxY);
            double d2 = Mth.lerp(f, minZ, maxZ);
            double d3 = random.nextDouble() * size / 16.0F;
            double d4 = ((Mth.sin((float) Math.PI * f) + 1.0F) * d3 + 1.0F) / 2.0F;
            adouble[k * 4] = d0;
            adouble[k * 4 + 1] = d1;
            adouble[k * 4 + 2] = d2;
            adouble[k * 4 + 3] = d4;
        }

        for (int l3 = 0; l3 < size - 1; ++l3) {
            if (!(adouble[l3 * 4 + 3] <= 0.0F)) {
                for (int i4 = l3 + 1; i4 < size; ++i4) {
                    if (!(adouble[i4 * 4 + 3] <= 0.0F)) {
                        double d8 = adouble[l3 * 4] - adouble[i4 * 4];
                        double d10 = adouble[l3 * 4 + 1] - adouble[i4 * 4 + 1];
                        double d12 = adouble[l3 * 4 + 2] - adouble[i4 * 4 + 2];
                        double d14 = adouble[l3 * 4 + 3] - adouble[i4 * 4 + 3];
                        if (d14 * d14 > d8 * d8 + d10 * d10 + d12 * d12) {
                            if (d14 > 0.0F) {
                                adouble[i4 * 4 + 3] = -1.0F;
                            } else {
                                adouble[l3 * 4 + 3] = -1.0F;
                            }
                        }
                    }
                }
            }
        }

        try (BulkSectionAccess bulksectionaccess = new BulkSectionAccess(level)) {
            for (int j4 = 0; j4 < size; ++j4) {
                double d9 = adouble[j4 * 4 + 3];
                if (!(d9 < 0.0F)) {
                    double d11 = adouble[j4 * 4];
                    double d13 = adouble[j4 * 4 + 1];
                    double d15 = adouble[j4 * 4 + 2];
                    int k4 = Math.max(Mth.floor(d11 - d9), x);
                    int l = Math.max(Mth.floor(d13 - d9), y);
                    int i1 = Math.max(Mth.floor(d15 - d9), z);
                    int j1 = Math.max(Mth.floor(d11 + d9), k4);
                    int k1 = Math.max(Mth.floor(d13 + d9), l);
                    int l1 = Math.max(Mth.floor(d15 + d9), i1);

                    for (int relX = k4; relX <= j1; ++relX) {
                        double d5 = (relX + 0.5F - d11) / d9;
                        if (d5 * d5 < 1.0F) {
                            for (int relY = l; relY <= k1; ++relY) {
                                double d6 = (relY + 0.5F - d13) / d9;
                                if (d5 * d5 + d6 * d6 < 1.0F) {
                                    for (int relZ = i1; relZ <= l1; ++relZ) {
                                        double d7 = (relZ + 0.5F - d15) / d9;
                                        if (d5 * d5 + d6 * d6 + d7 * d7 < 1.0F && !level.isOutsideBuildHeight(relY)) {
                                            int l2 = relX - x + (relY - y) * width + (relZ - z) * width * height;
                                            if (!bitset.get(l2)) {
                                                bitset.set(l2);
                                                blockpos$mutableblockpos.set(relX, relY, relZ);
                                                if (level.ensureCanWrite(blockpos$mutableblockpos)) {
                                                    LevelChunkSection levelchunksection = bulksectionaccess.getSection(blockpos$mutableblockpos);
                                                    if (levelchunksection != null) {
                                                        int posX = SectionPos.sectionRelative(relX);
                                                        int posY = SectionPos.sectionRelative(relY);
                                                        int posZ = SectionPos.sectionRelative(relZ);
                                                        BlockState blockstate = levelchunksection.getBlockState(posX, posY, posZ);

                                                        for (LayeredOreConfiguration.TargetBlockState oreconfiguration$targetblockstate : targetStates) {
                                                            Objects.requireNonNull(bulksectionaccess);
                                                            if (canPlaceOre(blockstate, bulksectionaccess::getBlockState, random, config, oreconfiguration$targetblockstate, blockpos$mutableblockpos)) {
                                                                BlockState state = oreconfiguration$targetblockstate.state;
                                                                if (isTop(bulksectionaccess::getBlockState, blockpos$mutableblockpos, BlockBehaviour.BlockStateBase::isAir)) {
                                                                    state = oreconfiguration$targetblockstate.airAboveState;
                                                                }
                                                                if (!state.isAir() && random.nextFloat() > oreconfiguration$targetblockstate.failChance) {
                                                                    levelchunksection.setBlockState(posX, posY, posZ, state, false);
                                                                }
                                                                ++i;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return i > 0;
    }

    public static boolean isTop(Function<BlockPos, BlockState> adjacentStateAccessor, BlockPos pos, Predicate<BlockState> filter) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        blockpos$mutableblockpos.setWithOffset(pos, Direction.UP);
        return filter.test(adjacentStateAccessor.apply(blockpos$mutableblockpos));
    }

    public static boolean isAir(Function<BlockPos, BlockState> adjacentStateAccessor, BlockPos pos, Predicate<BlockState> filter) {
        BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

        blockpos$mutableblockpos.setWithOffset(pos, Direction.UP);
        return filter.test(adjacentStateAccessor.apply(blockpos$mutableblockpos));
    }

    public static boolean canPlaceOre(BlockState state, Function<BlockPos, BlockState> adjacentStateAccessor, RandomSource random, LayeredOreConfiguration config, LayeredOreConfiguration.TargetBlockState targetState, BlockPos.MutableBlockPos mutablePos) {
        if (!targetState.target.test(state, random)) {
            return false;
        }
        int thickness = config.surfaceOuterLayerThickness;
        if (thickness == 0) return true;
        for (int x = -thickness; x < thickness; x++) {
            for (int y = -thickness; y < thickness; y++) {
                for (int z = -thickness; z < thickness; z++) {
                    if (Mth.sqrt(x + y + z) < thickness && isAir(adjacentStateAccessor, mutablePos.offset(x, y, z), BlockBehaviour.BlockStateBase::isAir)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
