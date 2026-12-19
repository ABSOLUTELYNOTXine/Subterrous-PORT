package net.hecco.subterrous.definition.worldgen.feature.lichen_growth;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.hecco.subterrous.definition.block.IsidiaBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.Util;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.MultifaceBlock;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import java.util.List;
import java.util.Objects;

public class LichenGrowthFeatureConfig implements FeatureConfiguration {
    public static final Codec<LichenGrowthFeatureConfig> CODEC = RecordCodecBuilder.create(
            (p_225407_) ->
                    p_225407_.group(
                            BuiltInRegistries.BLOCK.byNameCodec()
                                    .fieldOf("lichen")
                                    .flatXmap(LichenGrowthFeatureConfig::applyLichen, DataResult::success)
                                    .orElse((MultifaceBlock) Blocks.GLOW_LICHEN)
                                    .forGetter((p_225424_) -> p_225424_.lichen),
                            BuiltInRegistries.BLOCK.byNameCodec()
                                    .fieldOf("isidia")
                                    .flatXmap(LichenGrowthFeatureConfig::applyIsidia, DataResult::success)
                                    .orElse((IsidiaBlock) STBlocks.GLOW_ISIDIA.get())
                                    .forGetter((p_225424_) -> p_225424_.isidia),
                            Codec.intRange(1, 64)
                                    .fieldOf("search_range")
                                    .orElse(10).forGetter((p_225422_) -> p_225422_.searchRange),
                            Codec.BOOL
                                    .fieldOf("can_place_on_floor")
                                    .orElse(true)
                                    .forGetter((p_225420_) -> p_225420_.canPlaceOnFloor),
                            Codec.BOOL
                                    .fieldOf("can_place_on_ceiling")
                                    .orElse(true)
                                    .forGetter((p_225418_) -> p_225418_.canPlaceOnCeiling),
                            Codec.BOOL
                                    .fieldOf("can_place_on_wall")
                                    .orElse(true)
                                    .forGetter((p_225416_) -> p_225416_.canPlaceOnWall),
                            Codec.floatRange(0.0F, 1.0F)
                                    .fieldOf("chance_of_spreading")
                                    .orElse(0.9F)
                                    .forGetter((p_225414_) -> p_225414_.chanceOfSpreading),
                            RegistryCodecs.homogeneousList(Registries.BLOCK)
                                    .fieldOf("can_be_placed_on")
                                    .forGetter((p_225409_) -> p_225409_.canBePlacedOn)
                            ).apply(p_225407_, LichenGrowthFeatureConfig::new));
    public final MultifaceBlock lichen;
    public final IsidiaBlock isidia;
    public final int searchRange;
    public final boolean canPlaceOnFloor;
    public final boolean canPlaceOnCeiling;
    public final boolean canPlaceOnWall;
    public final float chanceOfSpreading;
    public final HolderSet<Block> canBePlacedOn;
    private final ObjectArrayList<Direction> validDirections;

    private static DataResult<MultifaceBlock> applyLichen(Block block) {
        DataResult var10000;
        if (block instanceof MultifaceBlock multifaceblock) {
            var10000 = DataResult.success(multifaceblock);
        } else {
            var10000 = DataResult.error(() -> "Growth block should be a multiface block");
        }

        return var10000;
    }

    private static DataResult<IsidiaBlock> applyIsidia(Block block) {
        DataResult var10000;
        if (block instanceof IsidiaBlock block2) {
            var10000 = DataResult.success(block2);
        } else {
            var10000 = DataResult.error(() -> "Growth block should be an isidia block");
        }

        return var10000;
    }

    public LichenGrowthFeatureConfig(MultifaceBlock lichen, IsidiaBlock isidia, int searchRange, boolean canPlaceOnFloor, boolean canPlaceOnCeiling, boolean canPlaceOnWall, float chanceOfSpreading, HolderSet<Block> canBePlacedOn) {
        this.lichen = lichen;
        this.isidia = isidia;
        this.searchRange = searchRange;
        this.canPlaceOnFloor = canPlaceOnFloor;
        this.canPlaceOnCeiling = canPlaceOnCeiling;
        this.canPlaceOnWall = canPlaceOnWall;
        this.chanceOfSpreading = chanceOfSpreading;
        this.canBePlacedOn = canBePlacedOn;
        this.validDirections = new ObjectArrayList(6);
        if (canPlaceOnCeiling) {
            this.validDirections.add(Direction.UP);
        }

        if (canPlaceOnFloor) {
            this.validDirections.add(Direction.DOWN);
        }

        if (canPlaceOnWall) {
            Direction.Plane var10000 = Direction.Plane.HORIZONTAL;
            ObjectArrayList var10001 = this.validDirections;
            Objects.requireNonNull(var10001);
            var10000.forEach(var10001::add);
        }

    }

    public List<Direction> getShuffledDirectionsExcept(RandomSource random, Direction direction) {
        return Util.toShuffledList(this.validDirections.stream().filter((p_225412_) -> p_225412_ != direction), random);
    }

    public List<Direction> getShuffledDirections(RandomSource random) {
        return Util.shuffledCopy(this.validDirections, random);
    }
}
