package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.definition.block.entity.CitrineRoseBlockEntity;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import static net.hecco.subterrous.definition.block.CitrineRoseBlock.MAX_CHARGES;

public class PottedCitrineRoseBlock extends FlowerPotBlock implements EntityBlock {
    public static final IntegerProperty CHARGES = CitrineRoseBlock.CHARGES;

    public PottedCitrineRoseBlock(Block potted, Properties properties) {
        super(potted, properties);
        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(CHARGES, 0)
        );
    }
    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return state.getValue(CHARGES) != MAX_CHARGES;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (random.nextIntBetweenInclusive(0, 6) < state.getValue(CHARGES)+1) {
            for (int i = 0; i < random.nextIntBetweenInclusive(1, 2); i++) {
                level.addParticle(STParticles.CITRINE_GLIMMER.get(), pos.getX() + 0.25 + random.nextFloat() / 2, pos.getY() + 0.4 + random.nextFloat() / 2, pos.getZ() + 0.25 + random.nextFloat() / 2, 0, 0, 0);
            }
        }
        super.animateTick(state, level, pos, random);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(5) == 0 && state.getValue(CHARGES) != MAX_CHARGES && level.getBrightness(LightLayer.SKY, pos) > 10 && level.isDay() && level.dimensionType().hasSkyLight()) {
            level.setBlock(pos, state.setValue(CHARGES, state.getValue(CHARGES) + 1), 3);
            level.sendParticles(STParticles.CITRINE_ROSE_BLOOM.get(), pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 1, 0, 0, 0, 0);
        }
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return level.isClientSide ? null : (level1, pos, state1, type1)
                -> CitrineRoseBlockEntity.tick(level1, pos, state1, (CitrineRoseBlockEntity) type1);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CHARGES);
        super.createBlockStateDefinition(builder);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return super.getShape(state, level, pos, context);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new CitrineRoseBlockEntity(blockPos, blockState);
    }
}
