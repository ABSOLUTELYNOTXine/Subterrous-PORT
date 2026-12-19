package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class LucentGlassBlockEntity extends BlockEntity {
    public final ResourceLocation texture_name;
    protected LucentGlassBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState blockState) {
        super(type, pos, blockState);
        this.texture_name = BuiltInRegistries.BLOCK.getKey(blockState.getBlock());
    }

    public LucentGlassBlockEntity(BlockPos pos, BlockState blockState) {
        this(STBlockEntities.LUCENT_GLASS.get(), pos, blockState);
    }
}
