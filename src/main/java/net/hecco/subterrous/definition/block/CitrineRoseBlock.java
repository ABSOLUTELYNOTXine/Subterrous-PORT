package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class CitrineRoseBlock extends BushBlock {
    public static final int MAX_CHARGES = 8;
    public static final IntegerProperty CHARGES = IntegerProperty.create("charges", 0, MAX_CHARGES);
    private static final VoxelShape SHAPE = Block.box(4, 0, 4, 12, 13, 12);

    public CitrineRoseBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(CHARGES, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CHARGES);
        super.createBlockStateDefinition(builder);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return state.getValue(CHARGES) < MAX_CHARGES;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (state.getValue(CHARGES) >= MAX_CHARGES
                || random.nextInt(5) != 0
                || level.getBrightness(LightLayer.SKY, pos) <= 10
                || !level.isDay()
                || !level.dimensionType().hasSkyLight()) {
            return;
        }

        level.setBlock(pos, state.setValue(CHARGES, state.getValue(CHARGES) + 1), Block.UPDATE_ALL);
        level.sendParticles(
                STParticles.CITRINE_ROSE_BLOOM.get(),
                pos.getX() + 0.5D,
                pos.getY() + 1.0D,
                pos.getZ() + 0.5D,
                1,
                0.0D, 0.0D, 0.0D,
                0.0D
        );
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        int charges = state.getValue(CHARGES);
        if (random.nextInt(7) < charges + 1) {
            int particles = random.nextInt(2) + 1;
            for (int i = 0; i < particles; i++) {
                level.addParticle(
                        STParticles.CITRINE_GLIMMER.get(),
                        pos.getX() + 0.25D + random.nextFloat() / 2.0D,
                        pos.getY() + 0.4D + random.nextFloat() / 2.0D,
                        pos.getZ() + 0.25D + random.nextFloat() / 2.0D,
                        0.0D, 0.0D, 0.0D
                );
            }
        }
        super.animateTick(state, level, pos, random);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        return state.isFaceSturdy(level, pos, Direction.UP);
    }
}
