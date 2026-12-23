package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.STBlockTags;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class CitrineRoseCropBlock extends CropBlock {
    public CitrineRoseCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.isFaceSturdy(level, pos, net.minecraft.core.Direction.UP);
    }

    @Override
    public void onPlace(
            BlockState state,
            Level level,
            BlockPos pos,
            BlockState oldState,
            boolean movedByPiston
    ) {
        if (!level.isClientSide
                && level.getBlockState(pos.below()).is(STBlockTags.GLIMMERING_ROSEBUD_GROWS_ON)
                && level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    ParticleTypes.HAPPY_VILLAGER,
                    pos.getX() + 0.5D,
                    pos.getY() + 0.4D,
                    pos.getZ() + 0.5D,
                    5,
                    0.2D, 0.2D, 0.2D,
                    0.0D
            );
        }
        super.onPlace(state, level, pos, oldState, movedByPiston);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        int age = state.getValue(getAgeProperty());
        int height;
        int radius;
        if (age > 4) {
            height = 12;
            radius = 2;
        } else if (age > 1) {
            height = 8;
            radius = 3;
        } else {
            height = 4;
            radius = 4;
        }
        return Block.box(8 - radius, 0, 8 - radius, 8 + radius, height, 8 + radius);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!level.getBlockState(pos.below()).is(STBlockTags.GLIMMERING_ROSEBUD_GROWS_ON)
                || random.nextInt(10) != 0) {
            return;
        }

        int age = getAge(state);
        if (age < getMaxAge()) {
            level.setBlock(pos, getStateForAge(age + 1), Block.UPDATE_CLIENTS);
        } else {
            level.setBlock(
                    pos,
                    STBlocks.CITRINE_ROSE.get().defaultBlockState()
                            .setValue(CitrineRoseBlock.CHARGES, CitrineRoseBlock.MAX_CHARGES),
                    Block.UPDATE_CLIENTS
            );
        }
    }

    @Override
    protected net.minecraft.world.level.ItemLike getBaseSeedId() {
        return STBlocks.GLIMMERING_ROSEBUD.get();
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, boolean isClient) {
        return false;
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return false;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
    }
}
