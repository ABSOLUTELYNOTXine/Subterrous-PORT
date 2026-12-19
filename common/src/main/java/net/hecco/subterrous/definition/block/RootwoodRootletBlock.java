package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class RootwoodRootletBlock extends BushBlock implements BonemealableBlock {

    public static final BooleanProperty CEILING = BooleanProperty.create("ceiling");
    private final TreeGrower generator;
    private final TreeGrower ceilingGenerator;
    public RootwoodRootletBlock(TreeGrower generator, TreeGrower ceilingGenerator, Properties settings) {
        super(settings);
        this.generator = generator;
        this.ceilingGenerator = ceilingGenerator;
        this.registerDefaultState(this.stateDefinition.any().setValue(CEILING, false));
    }

    public void generate(ServerLevel world, BlockPos pos, BlockState state, RandomSource random) {
        if (state.getValue(CEILING)) {
            if (this.ceilingGenerator.growTree(world, world.getChunkSource().getGenerator(), pos, state, random)) {
                world.setBlockAndUpdate(pos, STBlocks.ROOTWOOD.getBlock("rootwood_log").get().defaultBlockState());
            }
        } else {
            this.generator.growTree(world, world.getChunkSource().getGenerator(), pos, state, random);
        }

    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        if (state.getValue(CEILING)) {
            return Block.box(2.0, 4.0, 2.0, 14.0, 16.0, 14.0);
        } else {
            return Block.box(2.0, 0.0, 2.0, 14.0, 12.0, 14.0);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CEILING);
    }

    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
        if (!world.getBlockState(pos.below()).isFaceSturdy(world, pos, Direction.UP)) {
            world.setBlockAndUpdate(pos, state.setValue(CEILING, true));
        }
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction direction = ctx.getClickedFace();
        BlockPos blockPos = ctx.getClickedPos();
        return this.defaultBlockState().setValue(CEILING, direction == Direction.DOWN || (direction != Direction.UP && ctx.getClickLocation().y - (double) blockPos.getY() > 0.5));
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        BlockPos blockPos = pos.below();
        BlockPos blockPos2 = pos.above();
        if (state.getValue(CEILING)) {
            return this.mayPlaceOn(world.getBlockState(blockPos2), world, blockPos2);
        } else {
            return this.mayPlaceOn(world.getBlockState(blockPos), world, blockPos);
        }
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        return super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected MapCodec<? extends BushBlock> codec() {
        return null;
    }

    protected boolean mayPlaceOn(BlockState face, BlockGetter world, BlockPos pos) {
        return face.isFaceSturdy(world, pos, Direction.UP);
    }

    public boolean isValidBonemealTarget(LevelReader world, BlockPos pos, BlockState state) {
        return true;
    }

    public boolean isBonemealSuccess(Level world, RandomSource random, BlockPos pos, BlockState state) {
//        if (state.getValue(CEILING)) {
//            for (int i = 1; i < 8; i++) {
//                if (!RootwoodFeature.canDecorReplace(world, pos.below(i))) {
//                    return false;
//                }
//            }
//        } else {
//            for (int i = 1; i < 8; i++) {
//                if (!RootwoodFeature.canDecorReplace(world, pos.above(i))) {
//                    return false;
//                }
//            }
//        }
        return (double)world.random.nextFloat() < 0.2f;
    }

    public void performBonemeal(ServerLevel world, RandomSource random, BlockPos pos, BlockState state) {
        this.generate(world, pos, state, random);
    }
}
