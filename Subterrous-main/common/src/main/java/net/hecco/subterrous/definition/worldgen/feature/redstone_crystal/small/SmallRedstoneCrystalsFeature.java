package net.hecco.subterrous.definition.worldgen.feature.redstone_crystal.small;

import com.mojang.serialization.Codec;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STProperties;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.placement.CaveSurface;

import java.util.ArrayList;
import java.util.List;

public class SmallRedstoneCrystalsFeature extends Feature<SmallRedstoneCrystalsFeatureConfig> {
    public SmallRedstoneCrystalsFeature(Codec<SmallRedstoneCrystalsFeatureConfig> codec) {
        super(codec);
    }

    protected boolean getAndSetState(FeaturePlaceContext<SmallRedstoneCrystalsFeatureConfig> context, WorldGenLevel world, BlockPos pos, boolean shouldTryClusters, BlockState state) {
        Direction generationDirection = context.config().surface == CaveSurface.FLOOR ? Direction.UP : Direction.DOWN;
        if (canReplace(world, pos)) {
            if (world.isStateAtPosition(pos, (blockState) -> !blockState.is(STBlocks.REDSTONE_HEART.get()))) {
                world.setBlock(pos, state, 2);
                if (shouldTryClusters && world.getRandom().nextBoolean() && canReplace(world, pos.relative(generationDirection))) {
                    world.setBlock(pos.relative(generationDirection), STBlocks.REDSTONE_CLUSTER.get().defaultBlockState().setValue(STProperties.VERTICAL_FACE, generationDirection), 2);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean canReplace(LevelSimulatedReader world, BlockPos pos) {
        return world.isStateAtPosition(pos, (state) -> state.isAir() || state.is(STTags.BlockTags.REDSTONE_CRYSTALS_REPLACEABLE));
    }
    @Override
    public boolean place(FeaturePlaceContext<SmallRedstoneCrystalsFeatureConfig> context) {
        WorldGenLevel structureWorldAccess = context.level();
        SmallRedstoneCrystalsFeatureConfig config = context.config();
        RandomSource random = context.random();
        BlockPos blockPos = context.origin();
        Direction generationDirection = context.config().surface == CaveSurface.FLOOR ? Direction.UP : Direction.DOWN;

        int i = config.placement_radius.sample(random) + 1;
        int j = config.placement_radius.sample(random) + 1;

        for (int w = 0; w < config.amount; w++) {
            BlockPos.MutableBlockPos pos = context.origin().mutable().move(random.nextIntBetweenInclusive(-i, j), 0, random.nextIntBetweenInclusive(-i, j));
            int k;
            for(k = 0; (structureWorldAccess.isStateAtPosition(pos, BlockBehaviour.BlockStateBase::isAir)) && k < 5; ++k) {
                pos.move(config.surface.getDirection());
            }

            for(k = 0; structureWorldAccess.isStateAtPosition(pos, (state) -> !state.isAir()) && k < 5; ++k) {
                pos.move(config.surface.getDirection().getOpposite());
            }
            placeCrystal(structureWorldAccess, pos, generationDirection, random, context);
        }

        return true;
    }

    private void placeCrystal(WorldGenLevel level, BlockPos.MutableBlockPos pos, Direction generationDirection, RandomSource random, FeaturePlaceContext<SmallRedstoneCrystalsFeatureConfig> context) {
        if (level.isEmptyBlock(pos) && level.getBlockState(pos.relative(generationDirection.getOpposite())).isFaceSturdy(level, pos.relative(generationDirection.getOpposite()), generationDirection.getOpposite())) {
            int m = Math.abs(context.config().height - random.nextIntBetweenInclusive(0, 2));
            for (int l = 0; l <= m; l++) {
                getAndSetState(context, level, pos.relative(generationDirection, l), l == m, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().defaultBlockState().setValue(BlockStateProperties.FACING, generationDirection));
            }
            if (random.nextFloat() < 0.5f && Direction.Plane.HORIZONTAL.stream().allMatch((dir) -> level.isStateAtPosition(pos.relative(generationDirection.getOpposite()).relative(dir), (state) -> state.isSolid())) && level.isStateAtPosition(pos.relative(generationDirection.getOpposite(), 2), (state) -> state.isSolid())) {
                level.setBlock(pos.relative(generationDirection.getOpposite()), STBlocks.REDSTONE_HEART.get().defaultBlockState(), 2);
                level.scheduleTick(pos.relative(generationDirection.getOpposite()), STBlocks.REDSTONE_HEART.get(), 2);
            }
        }
    }


    protected List<BlockPos> getPositions(WorldGenLevel world, SmallRedstoneCrystalsFeatureConfig config, RandomSource random, BlockPos pos, int radiusX, int radiusZ) {
        BlockPos.MutableBlockPos mutable = pos.mutable();
        BlockPos.MutableBlockPos mutable2 = mutable.mutable();
        Direction direction = config.surface.getDirection();
        Direction direction2 = direction.getOpposite();
        List<BlockPos> set = new ArrayList<>();

        for(int i = -radiusX; i <= radiusX; ++i) {
            boolean bl = i == -radiusX || i == radiusX;

            for(int j = -radiusZ; j <= radiusZ; ++j) {

                boolean bl2 = j == -radiusZ || j == radiusZ;
                boolean bl3 = bl || bl2;
                boolean bl4 = bl && bl2;
                boolean bl5 = bl3 && !bl4;
                if (!bl4 && (!bl5)) {
                    mutable.setWithOffset(pos, i, 0, j);

                    int k;
                    for(k = 0; (world.isStateAtPosition(mutable, BlockBehaviour.BlockStateBase::isAir)) && k < 5; ++k) {
                        mutable.move(direction);
                    }

                    for(k = 0; world.isStateAtPosition(mutable, (state) -> !state.isAir()) && k < 5; ++k) {
                        mutable.move(direction2);
                    }

                    mutable2.setWithOffset(mutable, config.surface.getDirection());
                    BlockState blockState = world.getBlockState(mutable2);
                    if (world.isEmptyBlock(mutable) && blockState.isFaceSturdy(world, mutable2, config.surface.getDirection().getOpposite())) {
                        BlockPos blockPos = mutable2.immutable();
                        set.add(blockPos);
                    }
                }
            }
        }

        return set;
    }
}