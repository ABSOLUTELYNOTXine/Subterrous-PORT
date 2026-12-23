package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.definition.block.entity.LucentGlassBlockEntity;
import net.hecco.subterrous.definition.block.entity.CalibratedDaylightDetectorBlockEntity;
import net.hecco.subterrous.registry.STRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.RegistryObject;

public final class STBlockEntities {
    public static final RegistryObject<BlockEntityType<LucentGlassBlockEntity>> LUCENT_GLASS =
            STRegistries.registerBlockEntityType(
                    "lucent_glass",
                    LucentGlassBlockEntity::new,
                    STBlocks.LUCENT_GLASS,
                    STBlocks.LUCENT_GLASS_PANE
            );

    public static final RegistryObject<BlockEntityType<CalibratedDaylightDetectorBlockEntity>> CALIBRATED_DAYLIGHT_DETECTOR =
            STRegistries.registerBlockEntityType(
                    "calibrated_daylight_detector",
                    CalibratedDaylightDetectorBlockEntity::new,
                    STBlocks.CALIBRATED_DAYLIGHT_DETECTOR
            );

    private STBlockEntities() {
    }

    public static void register() {
        // Loading this class registers its DeferredRegister entry before the mod bus is attached.
    }
}
