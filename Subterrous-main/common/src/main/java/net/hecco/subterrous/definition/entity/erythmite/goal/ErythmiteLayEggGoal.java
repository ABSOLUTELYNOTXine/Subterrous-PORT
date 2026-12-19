package net.hecco.subterrous.definition.entity.erythmite.goal;

import net.hecco.subterrous.definition.block.ErythmiteEggsBlock;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.ai.goal.MoveToBlockGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

public class ErythmiteLayEggGoal extends MoveToBlockGoal {
    private final Erythmite erythmite;
    private int layTick;

    public ErythmiteLayEggGoal(Erythmite erythmite, double speedModifier) {
        super(erythmite, speedModifier, 16, 6);
        this.erythmite = erythmite;
    }

    @Override
    public boolean canUse() {
        return super.canUse() && erythmite.hasEgg() && !this.erythmite.isInWater() && !erythmite.isBaby() && !erythmite.hasFriendName();
    }

    @Override
    public boolean canContinueToUse() {
        return super.canContinueToUse() && erythmite.hasEgg() && !erythmite.isInWater() && !erythmite.isBaby() && !erythmite.hasFriendName();
    }

    @Override
    public double acceptedDistance() {
        return 2f;
    }

    @Override
    public void tick() {
        super.tick();
        Level level = erythmite.level();
        BlockPos targetPos = blockPos.above();
        BlockState eggBlock = STBlocks.ERYTHMITE_EGGS.get().defaultBlockState().setValue(ErythmiteEggsBlock.FACING, Direction.UP);
        if (!erythmite.isInWater() && isReachedTarget()) {
            layTick++;
            if (layTick >= 20) {
                level.playSound(null, targetPos, STSounds.ERYTHMITE_LAY_EGGS.get(), SoundSource.BLOCKS, 0.3F, 0.9F + level.random.nextFloat() * 0.2F);
                level.setBlock(targetPos, eggBlock, 3);
                level.gameEvent(GameEvent.BLOCK_PLACE, targetPos, GameEvent.Context.of(erythmite, eggBlock));
                erythmite.setHasEgg(false);
                erythmite.setLayingEgg(false);
                erythmite.setInLoveTime(600);
            } else {
                erythmite.setLayingEgg(true);
            }
        }
    }

    @Override
    protected boolean isValidTarget(LevelReader level, BlockPos pos) {
        if (!level.isEmptyBlock(pos.above())) {
            return false;
        }
        return canLayEggOn(level, pos);
    }

    private boolean canLayEggOn(LevelReader level, BlockPos pos) {
        BlockState posState = level.getBlockState(pos);
        if (posState.is(STTags.BlockTags.REDSTONE_CRUST) || posState.is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())) {
            for (BlockPos checkPos : BlockPos.betweenClosed(pos.offset(-3, -3, -3), pos.offset(3, 3, 3))) {
                if (level.getBlockState(checkPos).is(STBlocks.REDSTONE_HEART.get())) {
                    return true;
                }
            }
        }
        return false;
    }
}
