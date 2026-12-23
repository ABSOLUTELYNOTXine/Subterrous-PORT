package net.hecco.subterrous.definition.worldgen.feature.crust_patch;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.registry.STBlockTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

import java.util.HashSet;
import java.util.Set;

public final class CrustPatchFeature extends Feature<CrustPatchFeatureConfig> {
    public CrustPatchFeature(Codec<CrustPatchFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CrustPatchFeatureConfig> context) {
        CrustPatchFeatureConfig config = context.config();
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        int radiusX = config.horizontalRadius.sample(random) + 1;
        int radiusZ = config.horizontalRadius.sample(random) + 1;

        Set<BlockPos> surfacePositions = placeGroundAndGetPositions(
                level, config, random, origin, radiusX, radiusZ, true
        );
        Set<BlockPos> vegetationPositions = placeGroundAndGetPositions(
                level, config, random, origin, radiusX + 4, radiusZ + 4, false
        );
        generateVegetation(context, level, config, random, vegetationPositions);
        return !surfacePositions.isEmpty();
    }

    private static Set<BlockPos> placeGroundAndGetPositions(
            WorldGenLevel world,
            CrustPatchFeatureConfig config,
            RandomSource random,
            BlockPos origin,
            int radiusX,
            int radiusZ,
            boolean placeCrust
    ) {
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        BlockPos.MutableBlockPos surfacePos = new BlockPos.MutableBlockPos();
        Direction searchDirection = config.surface.getDirection();
        Direction opposite = searchDirection.getOpposite();
        Set<BlockPos> positions = new HashSet<>();

        for (int x = -radiusX; x <= radiusX; x++) {
            boolean edgeX = x == -radiusX || x == radiusX;
            for (int z = -radiusZ; z <= radiusZ; z++) {
                boolean edgeZ = z == -radiusZ || z == radiusZ;
                boolean edge = edgeX || edgeZ;
                boolean corner = edgeX && edgeZ;
                boolean side = edge && !corner;

                if (corner || side && (config.extraEdgeColumnChance == 0.0F
                        || random.nextFloat() > config.extraEdgeColumnChance)) {
                    continue;
                }

                cursor.setWithOffset(origin, x, 0, z);
                int steps = 0;
                while (world.getBlockState(cursor).isAir() && steps < config.verticalRange) {
                    cursor.move(searchDirection);
                    steps++;
                }

                steps = 0;
                while (!world.getBlockState(cursor).isAir() && steps < config.verticalRange) {
                    cursor.move(opposite);
                    steps++;
                }

                surfacePos.setWithOffset(cursor, searchDirection);
                BlockState support = world.getBlockState(surfacePos);
                if (!world.isEmptyBlock(cursor)
                        || !support.isFaceSturdy(world, surfacePos, opposite)) {
                    continue;
                }

                BlockPos supportPos = surfacePos.immutable();
                if (placeCrust) {
                    placeGround(world, config, random, surfacePos, config.depth.sample(random));
                }
                positions.add(supportPos);
            }
        }
        return positions;
    }

    private static void generateVegetation(
            FeaturePlaceContext<CrustPatchFeatureConfig> context,
            WorldGenLevel world,
            CrustPatchFeatureConfig config,
            RandomSource random,
            Set<BlockPos> positions
    ) {
        for (BlockPos supportPos : positions) {
            if (config.vegetationChance <= 0.0F || random.nextFloat() >= config.vegetationChance) {
                continue;
            }
            BlockPos plantPos = supportPos.relative(config.surface.getDirection().getOpposite());
            if (!world.getBlockState(supportPos).is(STBlockTags.REDSTONE_VEGETATION_PLACEABLE_ON)) {
                continue;
            }
            placeVegetation(world, context.chunkGenerator(), config, random, plantPos);
        }
    }

    private static void placeVegetation(
            WorldGenLevel world,
            ChunkGenerator generator,
            CrustPatchFeatureConfig config,
            RandomSource random,
            BlockPos pos
    ) {
        config.vegetationFeature.value().place(world, generator, random, pos);
    }

    private static void placeGround(
            WorldGenLevel world,
            CrustPatchFeatureConfig config,
            RandomSource random,
            BlockPos.MutableBlockPos pos,
            int depth
    ) {
        Direction moveDirection = config.surface.getDirection();
        for (int i = 0; i < depth; i++) {
            BlockState existing = world.getBlockState(pos);
            BlockState replacement = null;
            if (existing.is(STBlockTags.DEEPSLATE_GROWTH_REPLACEABLE)) {
                replacement = config.deepslateGroundState.getState(random, pos);
            } else if (existing.is(STBlockTags.STONE_GROWTH_REPLACEABLE)) {
                replacement = config.stoneGroundState.getState(random, pos);
            }

            if (replacement != null && !replacement.is(existing.getBlock())) {
                world.setBlock(pos, replacement, 2);
                pos.move(moveDirection);
            }
        }
    }
}
