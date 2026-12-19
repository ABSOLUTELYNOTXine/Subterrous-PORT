package net.hecco.subterrous.definition.worldgen.structure.dwelling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class CaveDwellingStructure extends Structure {
    public static final MapCodec<CaveDwellingStructure> CODEC = RecordCodecBuilder.mapCodec(
            (instance) -> instance.group(
                    settingsCodec(instance),
                    Codec.STRING
                            .fieldOf("dwelling_type")
                            .forGetter((structure) -> structure.type),
                    ExtraCodecs.POSITIVE_INT
                            .fieldOf("variants")
                            .forGetter((structure) -> structure.variants)
            ).apply(instance, CaveDwellingStructure::new));

    private final String type;
    private final int variants;

    protected CaveDwellingStructure(StructureSettings settings, String type, int variants) {
        super(settings);
        this.type = type;
        this.variants = variants;
    }

    public @NotNull Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        Rotation rotation = Rotation.getRandom(context.random());
        BlockPos blockpos = new BlockPos(context.chunkPos().getBlockX(context.random().nextIntBetweenInclusive(4, 10)), context.random().nextIntBetweenInclusive(-40, 30), context.chunkPos().getBlockZ(context.random().nextIntBetweenInclusive(4, 10)));

        if (context.chunkGenerator().getBiomeSource().getNoiseBiome(blockpos.getX(), blockpos.getY(), blockpos.getZ(),
                context.randomState().sampler()).is(STTags.BiomeTags.CAVE_DWELLING_BLOCKING)) {
            return Optional.empty();
        }

        int yScaled = blockpos.getY();

        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                int xScaled = blockpos.getX() + x * 4;
                int zScaled = blockpos.getZ() + z * 4;

                NoiseColumn baseColumn = context.chunkGenerator().getBaseColumn(xScaled, zScaled, context.heightAccessor(), context.randomState());
                BlockState groundState = baseColumn.getBlock(yScaled - 2);
                BlockState airState = baseColumn.getBlock(yScaled);
                if (groundState.is(BlockTags.BASE_STONE_OVERWORLD) && airState.isAir()) {
                    int finalX = x * 4;
                    int finalZ = z * 4;
                    return Optional.of(new GenerationStub(blockpos, (p_230240_) -> this.generatePieces(p_230240_, context, blockpos.offset(finalX, -2, finalZ), rotation)));
                }
            }
        }

        return Optional.empty();
    }

    private void generatePieces(StructurePiecesBuilder builder, GenerationContext context, BlockPos pos, Rotation rotation) {
        int piece = context.random().nextIntBetweenInclusive(1, variants);
        builder.addPiece(new CaveDwellingPiece(context.structureTemplateManager(), type + "/" + piece, pos, rotation, Mirror.NONE));
    }

    @Override
    public StructureType<?> type() {
        return STGenerationRegistries.StructureTypes.CAVE_DWELLING.get();
    }
}
