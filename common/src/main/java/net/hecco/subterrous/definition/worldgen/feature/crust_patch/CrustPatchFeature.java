package net.hecco.subterrous.definition.worldgen.feature.crust_patch;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.definition.block.RedstoneCrystallitesBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

import java.util.HashSet;
import java.util.Set;

public class CrustPatchFeature extends Feature<CrustPatchFeatureConfig> {
    public CrustPatchFeature(Codec<CrustPatchFeatureConfig> codec) {
        super(codec);
    }

    public boolean place(FeaturePlaceContext<CrustPatchFeatureConfig> context) {
        WorldGenLevel structureWorldAccess = context.level();
        CrustPatchFeatureConfig CrustPatchFeatureConfig = context.config();
        RandomSource random = context.random();
        BlockPos blockPos = context.origin();
        int i = CrustPatchFeatureConfig.horizontalRadius.sample(random) + 1;
        int j = CrustPatchFeatureConfig.horizontalRadius.sample(random) + 1;
        Set<BlockPos> set = this.placeGroundAndGetPositions(structureWorldAccess, CrustPatchFeatureConfig, random, blockPos, i, j, true);
        Set<BlockPos> set2 = this.placeGroundAndGetPositions(structureWorldAccess, CrustPatchFeatureConfig, random, blockPos, i + 4, j + 4, false);
        this.generateVegetation(context, structureWorldAccess, CrustPatchFeatureConfig, random, set2, i, j);
//        for (BlockPos pos : set) {
//            placeCrystallitesAround(structureWorldAccess, CrustPatchFeatureConfig, random, pos.mutable());
//        }
        return !set.isEmpty();
    }

    protected Set<BlockPos> placeGroundAndGetPositions(WorldGenLevel world, CrustPatchFeatureConfig config, RandomSource random, BlockPos pos, int radiusX, int radiusZ, boolean placeCrust) {
        BlockPos.MutableBlockPos mutable = pos.mutable();
        BlockPos.MutableBlockPos mutable2 = mutable.mutable();
        Direction direction = config.surface.getDirection();
        Direction direction2 = direction.getOpposite();
        Set<BlockPos> set = new HashSet<>();

        for(int i = -radiusX; i <= radiusX; ++i) {
            boolean bl = i == -radiusX || i == radiusX;

            for(int j = -radiusZ; j <= radiusZ; ++j) {

                boolean bl2 = j == -radiusZ || j == radiusZ;
                boolean bl3 = bl || bl2;
                boolean bl4 = bl && bl2;
                boolean bl5 = bl3 && !bl4;
                if (!bl4 && (!bl5 || config.extraEdgeColumnChance != 0.0F && !(random.nextFloat() > config.extraEdgeColumnChance))) {
                    mutable.setWithOffset(pos, i, 0, j);

                    int k;
                    for(k = 0; (world.isStateAtPosition(mutable, BlockBehaviour.BlockStateBase::isAir)) && k < config.verticalRange; ++k) {
                        mutable.move(direction);
                    }

                    for(k = 0; world.isStateAtPosition(mutable, (state) -> !state.isAir()) && k < config.verticalRange; ++k) {
                        mutable.move(direction2);
                    }

                    mutable2.setWithOffset(mutable, config.surface.getDirection());
                    BlockState blockState = world.getBlockState(mutable2);
                    if (world.isEmptyBlock(mutable) && blockState.isFaceSturdy(world, mutable2, config.surface.getDirection().getOpposite())) {
                        int l = config.depth.sample(random);
                        BlockPos blockPos = mutable2.immutable();
                        if (placeCrust) {
                            this.placeGround(world, config, random, mutable2, l);
                        }
                        set.add(blockPos);
                    }
                }
            }
        }

        return set;
    }

    protected void generateVegetation(FeaturePlaceContext<CrustPatchFeatureConfig> context, WorldGenLevel world, CrustPatchFeatureConfig config, RandomSource random, Set<BlockPos> positions, int radiusX, int radiusZ) {

        for (BlockPos blockPos : positions) {
            if (config.vegetationChance > 0.0F && random.nextFloat() < config.vegetationChance && world.isStateAtPosition(blockPos.relative(config.surface == CaveSurface.FLOOR ? Direction.DOWN : Direction.UP), (state) -> state.is(STTags.BlockTags.REDSTONE_VEGETATION_PLACEABLE_ON))) {
                this.generateVegetationFeature(world, config, context.chunkGenerator(), random, blockPos);
            }
        }

    }

    protected void generateVegetationFeature(WorldGenLevel world, CrustPatchFeatureConfig config, ChunkGenerator generator, RandomSource random, BlockPos pos) {
        config.vegetationFeature.value().place(world, generator, random, pos.relative(config.surface.getDirection().getOpposite()));
    }


    protected boolean placeGround(WorldGenLevel world, CrustPatchFeatureConfig config, RandomSource random, BlockPos.MutableBlockPos pos, int depth) {
        for(int i = 0; i < depth; ++i) {
            BlockState blockState = null;
            BlockState blockState2 = world.getBlockState(pos);
            if (random.nextFloat() < 0.2f && (blockState2.is(STTags.BlockTags.DEEPSLATE_GROWTH_REPLACEABLE) || blockState2.is(STTags.BlockTags.STONE_GROWTH_REPLACEABLE))) {
                blockState = STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState();
            }
            if (blockState2.is(STTags.BlockTags.DEEPSLATE_GROWTH_REPLACEABLE)) {
                blockState = config.deepslateGroundState.getState(random, pos);
            } else if (blockState2.is(STTags.BlockTags.STONE_GROWTH_REPLACEABLE)) {
                blockState = config.stoneGroundState.getState(random, pos);
            }
            if (blockState != null && !blockState.is(blockState2.getBlock())) {
                world.setBlock(pos, blockState, 2);
//                placeCrystallitesAround(world, config, random, pos);
                pos.move(config.surface.getDirection());
            }
        }

        return true;
    }

    private void placeCrystallitesAround(WorldGenLevel level, CrustPatchFeatureConfig config, RandomSource random, BlockPos.MutableBlockPos pos) {
        Direction surface = config.surface.getDirection(); // floor is down, ceiling is up
        for (Direction direction : Direction.Plane.HORIZONTAL) {
            if (!level.getBlockState(pos.relative(direction)).is(config.deepslateGroundState.getState(random, pos).getBlock()) && !level.getBlockState(pos.relative(direction)).is(config.stoneGroundState.getState(random, pos).getBlock())) {
                BlockPos crystallitesPos = pos.relative(direction).relative(surface.getOpposite());
                if (RedstoneCrystallitesBlock.canGrowOn(level, crystallitesPos, surface)) {
//                    BlockState state = ((RedstoneCrystallitesBlock)STBlocks.REDSTONE_CRYSTALLITES.get()).getStateForPlacement(level.getBlockState(pos.relative(direction)), level, pos, surface);
//                    if (state != null) {
//                        level.setBlock(crystallitesPos, state, 2);
//                    }
                }
            }
        }
    }
}