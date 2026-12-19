package net.hecco.subterrous.definition.entity.erythmite.goal;

import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.LevelReader;

public class ErythmiteMoveToRedstoneGoal extends MoveToBlockGoal {
    private final Erythmite erythmite;

    public ErythmiteMoveToRedstoneGoal(Erythmite erythmite, double speedModifier) {
        super(erythmite, speedModifier, 32, 16);
        this.erythmite = erythmite;
    }

    @Override
    public boolean canContinueToUse() {
        return erythmite.getPower() < erythmite.getMaxPower() * 0.75 && this.isValidTarget(this.erythmite.level(), this.blockPos);
    }

    @Override
    public boolean canUse() {
        return !erythmite.hasEgg() && erythmite.getPower() < erythmite.getMaxPower() * 0.75 && super.canUse();
    }

    @Override
    public boolean shouldRecalculatePath() {
        return this.tryTicks % 20 == 0;
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        if (!level.isEmptyBlock(pos.above())) {
            return false;
        } else {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                if (!level.getBlockState(pos.relative(direction)).is(STTags.BlockTags.ERYTHMITES_BASK_ON)) {
                    return false;
                }
            }
            return level.getBlockState(pos).is(STTags.BlockTags.ERYTHMITES_BASK_ON);
        }
    }
}