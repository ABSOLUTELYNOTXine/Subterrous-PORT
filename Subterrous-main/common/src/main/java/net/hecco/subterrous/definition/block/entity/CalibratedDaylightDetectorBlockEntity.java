package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import static net.hecco.subterrous.definition.block.CalibratedDaylightDetectorBlock.updateSignalStrength;

public class CalibratedDaylightDetectorBlockEntity extends BlockEntity {
    public CalibratedDaylightDetectorBlockEntity(BlockPos pos, BlockState blockState) {
        super(STBlockEntities.CALIBRATED_DAYLIGHT_DETECTOR.get(), pos, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, CalibratedDaylightDetectorBlockEntity type1) {
        if (level.getGameTime() % 200 == 0) {
            updateSignalStrength(state, level, pos);
        }
    }
}
