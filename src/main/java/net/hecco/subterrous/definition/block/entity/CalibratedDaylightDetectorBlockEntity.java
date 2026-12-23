package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.definition.block.CalibratedDaylightDetectorBlock;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class CalibratedDaylightDetectorBlockEntity extends BlockEntity {
    public CalibratedDaylightDetectorBlockEntity(BlockPos pos, BlockState state) {
        super(STBlockEntities.CALIBRATED_DAYLIGHT_DETECTOR.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state,
                            CalibratedDaylightDetectorBlockEntity blockEntity) {
        if (level.getGameTime() % 200L == 0L) {
            CalibratedDaylightDetectorBlock.updateSignalStrength(state, level, pos);
        }
    }
}
