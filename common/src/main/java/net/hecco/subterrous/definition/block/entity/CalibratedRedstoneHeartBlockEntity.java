package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.definition.block.CalibratedRedstoneHeartBlock;
import net.hecco.subterrous.definition.entity.RedstoneHeartConductive;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

import java.util.List;

public class CalibratedRedstoneHeartBlockEntity extends BlockEntity {
    public CalibratedRedstoneHeartBlockEntity(BlockPos pos, BlockState blockState) {
        super(STBlockEntities.CALIBRATED_REDSTONE_HEART.get(), pos, blockState);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, CalibratedRedstoneHeartBlockEntity entity) {
        if (!state.getValue(CalibratedRedstoneHeartBlock.PULSING)) {
            int power = state.getValue(CalibratedRedstoneHeartBlock.POWER);
            if (power > 0) {
                int i = (16 - power) * 4;
                if (level.getGameTime() % i == 0) {
                    level.setBlock(pos, state.setValue(CalibratedRedstoneHeartBlock.PULSING, true), 3);

                    BlockPos frontPos = pos.relative(state.getValue(CalibratedRedstoneHeartBlock.FACING));
                    BlockState frontState = level.getBlockState(pos.relative(state.getValue(CalibratedRedstoneHeartBlock.FACING)));
                    if (frontState.is(STTags.BlockTags.REDSTONE_HEART_PULSE_CONDUCTIVE)) {
                        level.scheduleTick(frontPos, level.getBlockState(frontPos).getBlock(), 2);
                    } else if (frontState.getBlock() instanceof RedStoneOreBlock) {
                        level.setBlock(frontPos, level.getBlockState(frontPos).setValue(RedStoneOreBlock.LIT, true), 2);
                    }
                    List<Entity> entities = level.getEntities(null, new AABB(pos).inflate(2, 2, 2));
                    for (Entity targetEntity : entities) {
                        if (targetEntity instanceof RedstoneHeartConductive redstoneEntity) {
                            redstoneEntity.onHeartPulse();
                        }
                    }

                    level.scheduleTick(pos, STBlocks.CALIBRATED_REDSTONE_HEART.get(), i/2);
                }
            }
        }
    }
}
