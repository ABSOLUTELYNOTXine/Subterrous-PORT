package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.definition.block.MiasmerHeadBlock;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class MiasmerHeadBlockEntity extends BlockEntity {
    private int signalStrength = 0;

    public float brightness = 0;

    public MiasmerHeadBlockEntity(BlockPos pos, BlockState state) {
        super(STBlockEntities.MIASMER_HEAD.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, MiasmerHeadBlockEntity blockEntity) {
//        if (!level.isClientSide) {
            int newSignalStrength = 0;

            for (int i = 1; i <= 3; i++) {
                BlockPos relativePos = pos.relative(state.getValue(MiasmerHeadBlock.FACING), i);

                if (level.getBlockState(relativePos).isSolidRender(level, relativePos)) {
                    break;
                }

                AABB aabb = AABB.unitCubeFromLowerCorner(Vec3.atLowerCornerOf(relativePos));
                List<LivingEntity> livingEntities = level.getEntitiesOfClass(LivingEntity.class, aabb, mob -> true);
                livingEntities = livingEntities.stream().filter((entity) -> !entity.isInvisible()).toList();
                if (!livingEntities.isEmpty()) {
                    newSignalStrength = switch (i) {
                        case 1 -> 15;
                        case 2 -> 10;
                        case 3 -> 5;
                        default -> 0;
                    };
                    break;
                }
            }

            if (newSignalStrength != blockEntity.signalStrength) {
                blockEntity.signalStrength = newSignalStrength;
                blockEntity.setChanged();
                level.updateNeighborsAt(pos, state.getBlock());
            }
//        }
    }

    public int getSignalStrength() {
        return signalStrength;
    }
}
