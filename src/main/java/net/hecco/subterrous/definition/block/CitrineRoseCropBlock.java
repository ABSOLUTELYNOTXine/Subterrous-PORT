package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CitrineRoseCropBlock extends CropBlock {
    public CitrineRoseCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP);
    }

    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos blockPos = pos.below();
        return level.getBlockState(blockPos).isFaceSturdy(level, blockPos, Direction.UP);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        if (!level.isClientSide() && level.getBlockState(pos.below()).is(STTags.BlockTags.GLIMMERING_ROSEBUD_GROWS_ON)) {
            ((ServerLevel)level).sendParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5f, pos.getY() + 0.4f, pos.getZ() + 0.5f, 5, 0.2, 0.2, 0.2, 0);
        }
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int x;
        int y;
        if (state.getValue(AGE) > 4) {
            y = 12;
            x = 2;
        } else if (state.getValue(AGE) > 1) {
            y = 8;
            x = 3;
        } else {
            y = 4;
            x = 4;
        }
        return Block.box(8-x, 0, 8-x, 8+x, y, 8+x);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getBlockState(pos.below()).is(STTags.BlockTags.GLIMMERING_ROSEBUD_GROWS_ON)) {
            int i = this.getAge(state);
            if (random.nextInt(10) == 0) {
                if (i < this.getMaxAge()) {
                    level.setBlock(pos, this.getStateForAge(i + 1), 2);
                } else {
                    level.setBlock(pos, STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CitrineRoseBlock.CHARGES, CitrineRoseBlock.MAX_CHARGES), 2);
                }
            }
        }
    }

    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return STBlocks.GLIMMERING_ROSEBUD.get();
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return false;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {

    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return false;
    }
}
