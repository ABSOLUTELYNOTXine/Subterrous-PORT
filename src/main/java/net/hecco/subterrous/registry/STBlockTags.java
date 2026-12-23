package net.hecco.subterrous.registry;

import net.hecco.subterrous.SubterrousForge;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class STBlockTags {
    public static final TagKey<Block> STONE_GROWTH_REPLACEABLE = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(SubterrousForge.MOD_ID, "stone_growth_replaceable")
    );
    public static final TagKey<Block> DEEPSLATE_GROWTH_REPLACEABLE = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(SubterrousForge.MOD_ID, "deepslate_growth_replaceable")
    );
    public static final TagKey<Block> REDSTONE_VEGETATION_PLACEABLE_ON = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(SubterrousForge.MOD_ID, "redstone_vegetation_placeable_on")
    );
    public static final TagKey<Block> REDSTONE_CRUST = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(SubterrousForge.MOD_ID, "redstone_crust")
    );

    public static final TagKey<Block> GLIMMERING_ROSEBUD_GROWS_ON = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(SubterrousForge.MOD_ID, "glimmering_bud_grows_on")
    );

    public static final TagKey<Block> MOSS_SETAE_PLANTABLE_ON = TagKey.create(
            Registries.BLOCK,
            new ResourceLocation(SubterrousForge.MOD_ID, "moss_setae_plantable_on")
    );

    private STBlockTags() {
    }
}
