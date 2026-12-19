package net.hecco.subterrous.definition.worldgen.structure.dwelling;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import org.jetbrains.annotations.NotNull;

public class CaveDwellingPiece extends TemplateStructurePiece {

    public CaveDwellingPiece(StructureTemplateManager manager, String type, BlockPos pos, Rotation rotation, Mirror mirror) {
        super(STGenerationRegistries.StructurePieceTypes.CAVE_DWELLING.get(), 0, manager, Subterrous.id(type).withPrefix("cave_dwelling/"), type, createPlacementData(mirror, rotation), pos);
    }

    public CaveDwellingPiece(StructureTemplateManager manager, CompoundTag nbt) {
        super(STGenerationRegistries.StructurePieceTypes.CAVE_DWELLING.get(), nbt, manager, id -> createPlacementData(Mirror.valueOf(nbt.getString("Mi")), Rotation.valueOf(nbt.getString("Rot"))));
    }

    private static StructurePlaceSettings createPlacementData(Mirror mirror, Rotation rotation) {
        return new StructurePlaceSettings()
                .setIgnoreEntities(true)
                .setRotation(rotation)
                .setMirror(mirror)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
                ;
    }

    @Override
    protected @NotNull ResourceLocation makeTemplateLocation() {
        return Subterrous.id(this.templateName).withPrefix("cave_dwelling/");
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag nbt) {
        super.addAdditionalSaveData(context, nbt);
        nbt.putString("Rot", this.placeSettings.getRotation().name());
        nbt.putString("Mi", this.placeSettings.getMirror().name());
    }


    @Override
    protected void handleDataMarker(String s, BlockPos blockPos, ServerLevelAccessor serverLevelAccessor, RandomSource randomSource, BoundingBox boundingBox) {

    }
}
