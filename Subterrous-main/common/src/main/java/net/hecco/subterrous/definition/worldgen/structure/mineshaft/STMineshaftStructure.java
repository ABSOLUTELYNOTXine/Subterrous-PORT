package net.hecco.subterrous.definition.worldgen.structure.mineshaft;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePiecesBuilder;

import java.util.Optional;
import java.util.function.IntFunction;
import java.util.function.Supplier;

public class STMineshaftStructure extends Structure {
    public static final MapCodec<STMineshaftStructure> CODEC = RecordCodecBuilder.mapCodec((instance) -> instance.group(settingsCodec(instance), STMineshaftStructure.Type.CODEC.fieldOf("mineshaft_type").forGetter((structure) -> structure.type)).apply(instance, STMineshaftStructure::new));
    private final STMineshaftStructure.Type type;

    public STMineshaftStructure(Structure.StructureSettings settings, STMineshaftStructure.Type type) {
        super(settings);
        this.type = type;
    }

    public Optional<GenerationStub> findGenerationPoint(Structure.GenerationContext context) {
        context.random().nextDouble();
        ChunkPos chunkpos = context.chunkPos();
        BlockPos blockpos = new BlockPos(chunkpos.getMiddleBlockX(), 50, chunkpos.getMinBlockZ());
        StructurePiecesBuilder structurepiecesbuilder = new StructurePiecesBuilder();
        int i = this.generatePiecesAndAdjust(structurepiecesbuilder, context);
        return Optional.of(new Structure.GenerationStub(blockpos.offset(0, i, 0), Either.right(structurepiecesbuilder)));
    }

    private int generatePiecesAndAdjust(StructurePiecesBuilder builder, Structure.GenerationContext context) {
        ChunkPos chunkpos = context.chunkPos();
        WorldgenRandom worldgenrandom = context.random();
        ChunkGenerator chunkgenerator = context.chunkGenerator();
        STMineshaftPieces.MineShaftRoom mineshaftpieces$mineshaftroom = new STMineshaftPieces.MineShaftRoom(0, worldgenrandom, chunkpos.getBlockX(2), chunkpos.getBlockZ(2), this.type);
        builder.addPiece(mineshaftpieces$mineshaftroom);
        mineshaftpieces$mineshaftroom.addChildren(mineshaftpieces$mineshaftroom, builder, worldgenrandom);
        int i = chunkgenerator.getSeaLevel();

            return builder.moveBelowSeaLevel(i, chunkgenerator.getMinY(), worldgenrandom, 10);

    }

    @Override
    public StructureType<?> type() {
        return STGenerationRegistries.StructureTypes.ST_MINESHAFT.get();
    }

    public enum Type implements StringRepresentable {
        ROOTWOOD("rootwood",
                STBlocks.ROOTWOOD.getBlock("rootwood_log"),
                STBlocks.ROOTWOOD.getBlock("rootwood_planks"),
                STBlocks.ROOTWOOD.getBlock("rootwood_fence")
        );

        public static final Codec<STMineshaftStructure.Type> CODEC = StringRepresentable.fromEnum(STMineshaftStructure.Type::values);
        private static final IntFunction<STMineshaftStructure.Type> BY_ID = ByIdMap.continuous(Enum::ordinal, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        private final String name;
        private final Supplier<Block> woodState;
        private final Supplier<Block> planksState;
        private final Supplier<Block> fenceState;

        Type(String name, Supplier<Block> woodBlock, Supplier<Block> planksBlock, Supplier<Block> fenceBlock) {
            this.name = name;
            this.woodState = woodBlock;
            this.planksState = planksBlock;
            this.fenceState = fenceBlock;
        }

        public String getName() {
            return this.name;
        }

        public static STMineshaftStructure.Type byId(int id) {
            return BY_ID.apply(id);
        }

        public BlockState getWoodState() {
            return this.woodState.get().defaultBlockState();
        }

        public BlockState getPlanksState() {
            return this.planksState.get().defaultBlockState();
        }

        public BlockState getFenceState() {
            return this.fenceState.get().defaultBlockState();
        }

        public String getSerializedName() {
            return this.name;
        }
    }
}

