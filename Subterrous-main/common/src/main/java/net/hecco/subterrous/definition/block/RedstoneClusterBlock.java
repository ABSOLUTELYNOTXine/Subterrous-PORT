package net.hecco.subterrous.definition.block;

import com.mojang.serialization.MapCodec;
import net.hecco.subterrous.definition.effect.RedFeverEffect;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STEffects;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.ParticleUtils;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class RedstoneClusterBlock extends Block {
    public static final DirectionProperty FACE = STProperties.VERTICAL_FACE;
    public static final BooleanProperty PULSING = STProperties.PULSING;

    public RedstoneClusterBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACE, Direction.UP).setValue(PULSING, false));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return null;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACE, PULSING);
    }

    @Override
    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING)) {
            world.setBlockAndUpdate(pos, state.setValue(PULSING, false));
        } else {
            world.setBlockAndUpdate(pos, state.setValue(PULSING, true));
            world.scheduleTick(pos, this, world.random.nextIntBetweenInclusive(25, 35));
            List<Entity> entities = world.getEntities(null, new AABB(pos).inflate(4, 4, 4));
            for (Entity entity : entities) {
                if (entity instanceof LivingEntity living && living.hasEffect(STEffects.RED_FEVER)) {
                    living.hurt(new DamageSource(
                            living.level().registryAccess()
                                    .registryOrThrow(Registries.DAMAGE_TYPE)
                                    .getHolderOrThrow(STDataRegistries.DamageTypes.REDRIFT), living, living), 4.0F);
                    RedFeverEffect.sparkArc(world, living, pos);
                }
            }
        }
        super.tick(state, world, pos, random);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource random) {
        if (state.getValue(PULSING)) {
            ParticleUtils.spawnParticleInBlock(world, pos, random.nextIntBetweenInclusive(2, 8), STParticles.REDSTONE_GLEAM.get());
            if (Services.CONFIG.getBoolConfigValue("redstoneCrystalPulseParticles")) {
                List<BlockPos> positions = new ArrayList<>();
                int radius = 8;
                for (int i = -radius; i <= radius; i++) {
                    for (int j = -4; j <= 4; j++) {
                        for (int k = -radius; k <= radius; k++) {
                            BlockState block = world.getBlockState(pos.offset(i, j, k));
                            if (pos.offset(i, j, k) != pos && (block.getBlock() == this || block.getBlock() == STBlocks.REDSTONE_HEART.get())) {
                                positions.add(pos.offset(i, j, k));
                            }
                        }
                    }
                }
                if (!positions.isEmpty()) {
                    BlockPos newPos = positions.get(random.nextIntBetweenInclusive(0, positions.size() - 1));
                    if (isInDistance(pos, newPos, radius)) {
                        Vec3 startPos = pos.getCenter();
                        Vec3 endPos = newPos.getCenter();
                        double yOffset = state.getValue(FACE) == Direction.UP ? 0.4 : -0.4;
                        float arcSize = state.getValue(FACE) == Direction.UP ? 0.3f : -0.3f;

                        createRedstoneArc(world, startPos, endPos, yOffset, arcSize);
                    }
                }
            }
        }
        super.animateTick(state, world, pos, random);
    }

    public static void createRedstoneArc(Level world, Vec3 startPos, Vec3 endPos, double yOffset, float arcSize) {
        for (int i = 0; i < 20; i++) {
            float random1 = world.random.nextFloat();
            double posX = startPos.x + (random1 * (endPos.x - startPos.x));
            double posY = startPos.y + yOffset + random1 * (endPos.y - startPos.y) + arcSize * (4 * random1 * (1 - random1));
            double posZ = startPos.z + (random1 * (endPos.z - startPos.z));

            posX += Math.sin(random1 * Math.PI * 4) * 0.1;
            posY += Math.cos(random1 * Math.PI * 4) * 0.2;
            posZ += Math.sin(random1 * Math.PI * 4) * 0.1;
            world.addParticle(STParticles.REDSTONE_SPARK.get(), posX, posY, posZ, 0, 0, 0);
        }
        world.playLocalSound(startPos.x, startPos.y, startPos.z, STSounds.REDSTONE_ARC.get(), SoundSource.BLOCKS, 0.3f, Mth.lerp(world.random.nextFloat(), 0.95f, 1.0f), false);
    }

    public static boolean isInDistance(BlockPos a, BlockPos b, int max) {
        int dx = a.getX() - b.getX();
        int dy = a.getY() - b.getY();
        int dz = a.getZ() - b.getZ();
        return dx * dx + dy * dy + dz * dz <= max * max;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return state.getValue(FACE) == Direction.UP ? Block.box(2, 0, 2, 14, 14, 14) : Block.box(2, 2, 2, 14, 16, 14);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction dir = ctx.getClickedFace() == Direction.DOWN ? Direction.DOWN : Direction.UP;
        return this.defaultBlockState().setValue(FACE, dir);
    }

    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        return !state.canSurvive(world, pos) ? Blocks.AIR.defaultBlockState() : super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        BlockState supportBlock = world.getBlockState(pos.relative(state.getValue(FACE).getOpposite()));
        return supportBlock.isFaceSturdy(world, pos, state.getValue(FACE));
    }

}
