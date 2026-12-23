package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class LucentGlassBlockEntity extends BlockEntity {
    public final ResourceLocation textureName;

    public LucentGlassBlockEntity(BlockPos pos, BlockState state) {
        super(STBlockEntities.LUCENT_GLASS.get(), pos, state);
        this.textureName = BuiltInRegistries.BLOCK.getKey(state.getBlock());
    }
}
