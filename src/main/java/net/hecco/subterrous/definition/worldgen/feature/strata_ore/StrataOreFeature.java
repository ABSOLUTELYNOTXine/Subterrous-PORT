package net.hecco.subterrous.definition.worldgen.feature.strata_ore;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

import java.util.BitSet;

public final class StrataOreFeature extends Feature<StrataOreConfiguration> {
    public StrataOreFeature(Codec<StrataOreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<StrataOreConfiguration> context) {
        StrataOreConfiguration config = context.config();
        if (config.size <= 0 || config.targetStates.isEmpty()) {
            return false;
        }

        RandomSource random = context.random();
        BlockPos source = context.origin();
        int alignedY = Math.round(source.getY() / 8.0F) * 8;
        int originY = alignedY + RandomSource.create(alignedY).nextIntBetweenInclusive(-6, 6);
        BlockPos origin = new BlockPos(source.getX(), originY, source.getZ());

        float angle = random.nextFloat() * (float) Math.PI;
        float horizontalRadius = (float) config.size / 8.0F;
        int margin = Mth.ceil(((float) config.size / 16.0F * 2.0F + 1.0F) / 2.0F);

        double startX = origin.getX() + Math.sin(angle) * horizontalRadius;
        double endX = origin.getX() - Math.sin(angle) * horizontalRadius;
        double startZ = origin.getZ() + Math.cos(angle) * horizontalRadius;
        double endZ = origin.getZ() - Math.cos(angle) * horizontalRadius;
        double startY = origin.getY();
        double endY = origin.getY();

        int verticalRadius = random.nextFloat() < 0.2F ? 2 : 1;
        int minX = origin.getX() - Mth.ceil(horizontalRadius) - margin;
        int minY = origin.getY() - verticalRadius;
        int minZ = origin.getZ() - Mth.ceil(horizontalRadius) - margin;
        int width = 2 * (Mth.ceil(horizontalRadius) + margin);
        int height = 2 * verticalRadius + 1;

        WorldGenLevel level = context.level();
        for (int x = minX; x <= minX + width; x++) {
            for (int z = minZ; z <= minZ + width; z++) {
                if (minY <= level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z)) {
                    return placeVein(
                            level,
                            random,
                            config,
                            startX,
                            endX,
                            startZ,
                            endZ,
                            startY,
                            endY,
                            minX,
                            minY,
                            minZ,
                            width,
                            height,
                            verticalRadius
                    );
                }
            }
        }

        return false;
    }

    private boolean placeVein(
            WorldGenLevel level,
            RandomSource random,
            StrataOreConfiguration config,
            double startX,
            double endX,
            double startZ,
            double endZ,
            double startY,
            double endY,
            int minX,
            int minY,
            int minZ,
            int width,
            int height,
            int verticalRadius
    ) {
        int size = config.size;
        double[] ellipsoids = new double[size * 4];

        for (int index = 0; index < size; index++) {
            float progress = (float) index / (float) size;
            double centerX = Mth.lerp(progress, startX, endX);
            double centerY = Mth.lerp(progress, startY, endY);
            double centerZ = Mth.lerp(progress, startZ, endZ);
            double randomRadius = random.nextDouble() * size / 16.0F;
            double radius = ((Mth.sin((float) Math.PI * progress) + 1.0F) * randomRadius + 1.0F) / 2.0F;

            ellipsoids[index * 4] = centerX;
            ellipsoids[index * 4 + 1] = centerY;
            ellipsoids[index * 4 + 2] = centerZ;
            ellipsoids[index * 4 + 3] = radius;
        }

        for (int first = 0; first < size - 1; first++) {
            double firstRadius = ellipsoids[first * 4 + 3];
            if (firstRadius <= 0.0D) {
                continue;
            }

            for (int second = first + 1; second < size; second++) {
                double secondRadius = ellipsoids[second * 4 + 3];
                if (secondRadius <= 0.0D) {
                    continue;
                }

                double dx = ellipsoids[first * 4] - ellipsoids[second * 4];
                double dy = ellipsoids[first * 4 + 1] - ellipsoids[second * 4 + 1];
                double dz = ellipsoids[first * 4 + 2] - ellipsoids[second * 4 + 2];
                double radiusDifference = firstRadius - secondRadius;

                if (radiusDifference * radiusDifference > dx * dx + dy * dy + dz * dz) {
                    if (radiusDifference > 0.0D) {
                        ellipsoids[second * 4 + 3] = -1.0D;
                    } else {
                        ellipsoids[first * 4 + 3] = -1.0D;
                    }
                }
            }
        }

        BitSet visited = new BitSet(width * height * width);
        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
        int placed = 0;

        for (int index = 0; index < size; index++) {
            double radius = ellipsoids[index * 4 + 3];
            if (radius < 0.0D) {
                continue;
            }

            double centerX = ellipsoids[index * 4];
            double centerY = ellipsoids[index * 4 + 1];
            double centerZ = ellipsoids[index * 4 + 2];

            int x0 = Math.max(Mth.floor(centerX - radius), minX);
            int y0 = Math.max(Mth.floor(centerY - verticalRadius), minY);
            int z0 = Math.max(Mth.floor(centerZ - radius), minZ);
            int x1 = Math.max(Mth.floor(centerX + radius), x0);
            int y1 = Math.max(Mth.floor(centerY + verticalRadius), y0);
            int z1 = Math.max(Mth.floor(centerZ + radius), z0);

            for (int x = x0; x <= x1; x++) {
                double normalizedX = (x + 0.5D - centerX) / radius;
                if (normalizedX * normalizedX >= 1.0D) {
                    continue;
                }

                for (int y = y0; y <= y1; y++) {
                    double normalizedY = (y + 0.5D - centerY) / verticalRadius;
                    if (normalizedX * normalizedX + normalizedY * normalizedY >= 1.0D
                            || level.isOutsideBuildHeight(y)) {
                        continue;
                    }

                    for (int z = z0; z <= z1; z++) {
                        double normalizedZ = (z + 0.5D - centerZ) / radius;
                        if (normalizedX * normalizedX + normalizedY * normalizedY
                                + normalizedZ * normalizedZ >= 1.0D) {
                            continue;
                        }

                        int bitIndex = x - minX + (y - minY) * width + (z - minZ) * width * height;
                        if (visited.get(bitIndex)) {
                            continue;
                        }
                        visited.set(bitIndex);

                        mutablePos.set(x, y, z);
                        if (!level.ensureCanWrite(mutablePos)) {
                            continue;
                        }

                        BlockState current = level.getBlockState(mutablePos);
                        for (StrataOreConfiguration.TargetBlockState target : config.targetStates) {
                            if (target.target.test(current, random)) {
                                if (level.setBlock(mutablePos, target.state, 2)) {
                                    placed++;
                                }
                                break;
                            }
                        }
                    }
                }
            }
        }

        return placed > 0;
    }
}
