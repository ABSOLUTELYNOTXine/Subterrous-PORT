package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.RedstoneHeartBlockEntity;
import net.hecco.subterrous.definition.effect.RedFeverEffect;
import net.hecco.subterrous.definition.entity.RedstoneHeartConductive;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.*;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STProperties;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RedStoneOreBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class RedstoneHeartBlock extends Block implements EntityBlock {
    public static final BooleanProperty PULSING = STProperties.PULSING;
    public static final BooleanProperty STABLE = BooleanProperty.create("stable");
    public static final int RADIUS = 4;
    public RedstoneHeartBlock(Properties settings) {
        super(settings);
        this.registerDefaultState(this.getStateDefinition().any().setValue(PULSING, false).setValue(STABLE, true));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PULSING, STABLE);
        super.createBlockStateDefinition(builder);
    }

    @Override
    protected void onPlace(BlockState state, Level world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onPlace(state, world, pos, oldState, notify);
        if (oldState.getBlock() != state.getBlock() && world.getBlockEntity(pos) instanceof RedstoneHeartBlockEntity entity) {
            entity.nextPulseGameTime = world.getGameTime() + world.random.nextIntBetweenInclusive(10, 60);
        }
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(STABLE, !canPulse(context.getLevel(), context.getClickedPos()));
    }

    @Override
    protected void onRemove(BlockState state, Level world, BlockPos pos, BlockState newState, boolean moved) {
        if (newState.is(this) && newState.getValue(PULSING)) {
            world.addAlwaysVisibleParticle(STParticles.REDSTONE_PULSE.get(), pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f, 0.2f, 0, 0);
        }
        super.onRemove(state, world, pos, newState, moved);
    }

    @Override
    protected void attack(BlockState state, Level world, BlockPos pos, Player player) {
        for (int i = 0; i < 4; i++) {
            spawnGleamParticles(world, pos);
        }
        super.attack(state, world, pos, player);
    }

    public static boolean canPulse(Level world, BlockPos pos) {
        return world.getBestNeighborSignal(pos) > 0 || world.getDirectSignalTo(pos) > 0;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor world, BlockPos pos, BlockPos neighborPos) {
        if (world.getBestNeighborSignal(pos) > 0 || world.getDirectSignalTo(pos) > 0) {
            BlockEntity entity = world.getBlockEntity(pos);
            if (entity instanceof RedstoneHeartBlockEntity entity1 && state.getValue(STABLE)) {
                entity1.nextPulseGameTime = world.getLevelData().getGameTime() + 15;
            }
            world.setBlock(pos, state.setValue(STABLE, false), Block.UPDATE_ALL);
        } else {
            world.setBlock(pos, state.setValue(STABLE, !state.getValue(PULSING)), Block.UPDATE_ALL);
        }
        return super.updateShape(state, direction, neighborState, world, pos, neighborPos);
    }

//    @Override
//    protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
//        if (canPulse(world, pos)) {
//            if (state.getValue(PULSING)) {
//                world.setBlockAndUpdate(pos, state.setValue(PULSING, false));
//                world.scheduleTick(pos, this, world.random.nextIntBetweenInclusive(200, 700));
//            } else {
//                world.setBlockAndUpdate(pos, state.setValue(PULSING, true));
//                if (!isFullyCovered(world, pos)) {
//                    world.sendParticles(STParticles.REDSTONE_PULSE.get(), pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f, 1, 0, 0, 0, 0);
//                }
//                world.scheduleTick(pos, this, 15);
//                if (Services.CONFIG.getBoolConfigValue("redstoneHeartPulses")) {
//                    for (int dx = -RADIUS; dx <= RADIUS; dx++) {
//                        for (int dy = -RADIUS; dy <= RADIUS; dy++) {
//                            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
//                                if (pos.offset(dx, dy, dz) != pos) {
//                                    BlockPos radiusPos = pos.offset(dx, dy, dz);
//                                    BlockState conductedBlock = world.getBlockState(radiusPos);
//
//                                    if (isInDistance(pos, radiusPos, RADIUS)) {
//                                        if (conductedBlock.is(STTags.BlockTags.REDSTONE_HEART_PULSE_CONDUCTIVE)) {
//                                            world.scheduleTick(radiusPos, world.getBlockState(radiusPos).getBlock(), getDistance(pos, radiusPos));
//                                        } else if (conductedBlock.getBlock() instanceof RedStoneOreBlock) {
//                                            world.setBlock(radiusPos, world.getBlockState(radiusPos).setValue(RedStoneOreBlock.LIT, true), 2);
//                                        }
//                                    }
//                                }
//                            }
//                        }
//                    }
//                }
//                List<Entity> entities = world.getEntities(null, new AABB(pos).inflate(6, 6, 6));
//                for (Entity entity : entities) {
//                    if (entity instanceof RedstoneHeartConductive redstoneEntity) {
//                        redstoneEntity.onHeartPulse();
//                    }
//                    if (entity instanceof LivingEntity living && living.hasEffect(STEffects.RED_FEVER)) {
//                        living.hurt(new DamageSource(
//                                living.level().registryAccess()
//                                        .registryOrThrow(Registries.DAMAGE_TYPE)
//                                        .getHolderOrThrow(STRegistries.DamageTypes.REDRIFT), living, living), 4.0F);
//                        RedFeverEffect.sparkArc(world, living, pos);
//                    }
//                }
//            }
//        }
//        super.tick(state, world, pos, random);
//    }

    private boolean isFullyCovered(ServerLevel level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (!level.getBlockState(pos.relative(direction)).isCollisionShapeFullBlock(level, pos.relative(direction))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
//        if (Services.CONFIG.getBoolConfigValue("redstoneHeartAmbience") && level.getBestNeighborSignal(pos) != 0 && random.nextFloat() < 0.1f) {
//            level.playLocalSound(pos.getX() + 0.5d, pos.getY() + 0.5d, pos.getZ() + 0.5d, STSounds.REDSTONE_HEART_AMBIENT.get(), SoundSource.AMBIENT, 2.0f, 1.0f, false);
//        }
        if (state.getValue(PULSING)) {
            for (int i = 0; i < random.nextIntBetweenInclusive(6, 8); i++) {
                spawnSparkParticles(level, pos);
            }
        }
        if (!state.getValue(STABLE) && Services.CONFIG.getBoolConfigValue("redstoneHeartAmbientParticles")) {
            for (int i = 0; i < random.nextIntBetweenInclusive(2, 5); i++) {
                double posX = (pos.getX() + 0.5) + ((random.nextFloat() * 10) - 5);
                double posY = (pos.getY() + 0.5) + ((random.nextFloat() * 10) - 5);
                double posZ = (pos.getZ() + 0.5) + ((random.nextFloat() * 10) - 5);
                if (!level.getBlockState(new BlockPos((int) posX, (int) posY, (int) posZ)).isCollisionShapeFullBlock(level, new BlockPos((int) posX, (int) posY, (int) posZ))) {
                    level.addParticle(STParticles.REDSTONE_AIR.get(), posX, posY, posZ, (double) random.nextIntBetweenInclusive(6, 12) /15, 0 ,0);
                }
            }
        }

        super.animateTick(state, level, pos, random);
    }

    public void destroy(LevelAccessor world, BlockPos pos, BlockState state) {
        for (int i = 0; i < 20; i++) {
            spawnGleamParticles((Level) world, pos);
            double posX = (double) pos.getX() + world.getRandom().nextFloat();
            double posY = (double) pos.getY() + world.getRandom().nextFloat();
            double posZ = (double) pos.getZ() + world.getRandom().nextFloat();
            world.addParticle(STParticles.REDSTONE_SPARK.get(), posX, posY, posZ, 0.0, 0.0, 0.0);
        }
    }

    public static void spawnGleamParticles(Level world, BlockPos pos) {
        RandomSource random = world.random;
        Direction[] var5 = Direction.values();
        for (Direction direction : var5) {
            if (world.random.nextBoolean()) {
                BlockPos blockPos = pos.relative(direction);
                if (!world.getBlockState(blockPos).isSolidRender(world, blockPos)) {
                    Direction.Axis axis = direction.getAxis();
                    double e = axis == Direction.Axis.X ? 0.5 + 0.5625 * (double) direction.getStepX() : (double) random.nextFloat();
                    double f = axis == Direction.Axis.Y ? 0.5 + 0.5625 * (double) direction.getStepY() : (double) random.nextFloat();
                    double g = axis == Direction.Axis.Z ? 0.5 + 0.5625 * (double) direction.getStepZ() : (double) random.nextFloat();
                    world.addParticle(STParticles.REDSTONE_GLEAM.get(), (double) pos.getX() + e, (double) pos.getY() + f, (double) pos.getZ() + g, world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1), 0.05f * world.random.nextFloat(), world.random.nextFloat() / 10 * (world.random.nextBoolean() ? 1 : -1));
                }
            }
        }
    }
    public static void spawnSparkParticles(Level world, BlockPos pos) {
        RandomSource random = world.random;
        Direction[] var5 = Direction.values();
        for (Direction direction : var5) {
            if (world.random.nextBoolean()) {
                BlockPos blockPos = pos.relative(direction);
                if (!world.getBlockState(blockPos).isSolidRender(world, blockPos)) {
                    Direction.Axis axis = direction.getAxis();
                    double e = axis == Direction.Axis.X ? 0.5 + 0.5625 * (double) direction.getStepX() : (double) random.nextFloat();
                    double f = axis == Direction.Axis.Y ? 0.5 + 0.5625 * (double) direction.getStepY() : (double) random.nextFloat();
                    double g = axis == Direction.Axis.Z ? 0.5 + 0.5625 * (double) direction.getStepZ() : (double) random.nextFloat();
                    world.addParticle(STParticles.REDSTONE_SPARK.get(), (double) pos.getX() + e, (double) pos.getY() + f, (double) pos.getZ() + g, 0, 0, 0);
                }
            }
        }
    }

    public static boolean isInDistance(BlockPos thisPos, BlockPos otherPos, float distance) {
        int xDistance = Math.abs(otherPos.getX() - thisPos.getX());
        int yDistance = Math.abs(otherPos.getY() - thisPos.getY());
        int zDistance = Math.abs(otherPos.getZ() - thisPos.getZ());
        float xzDistance = (float) Math.sqrt((xDistance*xDistance) + (zDistance*zDistance));
        float xyzDistance = (float) Math.sqrt((xzDistance*xzDistance) + (yDistance*yDistance));
        return xyzDistance - distance < 0;
    }

    public static int getDistance(BlockPos thisPos, BlockPos otherPos) {
        int xDistance = Math.abs(otherPos.getX() - thisPos.getX());
        int yDistance = Math.abs(otherPos.getY() - thisPos.getY());
        int zDistance = Math.abs(otherPos.getZ() - thisPos.getZ());
        float xzDistance = (float) Math.sqrt((xDistance*xDistance) + (zDistance*zDistance));
        float xyzDistance = (float) Math.sqrt((xzDistance*xzDistance) + (yDistance*yDistance));
        return (int) xyzDistance;
    }


    @Override
    protected boolean isSignalSource(BlockState state) {
        return true;
    }

    @Override
    protected int getDirectSignal(BlockState state, BlockGetter world, BlockPos pos, Direction direction) {
        return state.getValue(PULSING) ? 15 : 0;
    }

    @Override
    protected int getSignal(BlockState state, BlockGetter world, BlockPos pos, Direction direction) {
        return state.getValue(PULSING) ? 15 : 0;
    }

    protected boolean propagatesSkylightDown(BlockState state, BlockGetter world, BlockPos pos) {
        return true;
    }

    public void tick(Level level, BlockPos pos, BlockState state, RedstoneHeartBlockEntity entity) {
        if (!state.is(this)) return;
        if (!level.isClientSide() && entity.nextPulseGameTime == 0 && entity.nextResetGameTime == 0) {
            entity.nextPulseGameTime = level.getGameTime() + level.random.nextIntBetweenInclusive(20, 600);
            entity.setChanged();
        }

//        Subterrous.LOGGER.info("heart pulse time: " + entity.nextPulseGameTime + " game time: " + level.getGameTime() + " next reset time: " + entity.nextResetGameTime);
        if ((entity.nextPulseGameTime - 900 > level.getGameTime()) && entity.nextResetGameTime == 0) {
            entity.nextPulseGameTime = level.getGameTime() + 1;
            entity.setChanged();
        }
        if (canPulse(level, pos) && level.getGameTime() >= entity.nextPulseGameTime && entity.nextResetGameTime == 0) {
            level.setBlockAndUpdate(pos, state.setValue(PULSING, true));
            if (!level.isClientSide()) {
                if (!isFullyCovered((ServerLevel) level, pos)) {
                    ((ServerLevel) level).sendParticles(STParticles.REDSTONE_PULSE.get(), pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f, 1, 0, 0, 0, 0);
                }
                entity.nextResetGameTime = level.getGameTime() + 15;
                entity.nextPulseGameTime = 0;
                entity.setChanged();
                int i = 0;
                for (Direction dir : Direction.values()) {
                    if (level.getBlockState(pos.relative(dir)).is(STBlocks.REDSTONE_CRYSTAL_BLOCK.get())) i++;
                }
                if (i > 0) {
                    level.playSound(null, pos, STSounds.REDSTONE_HEART_PULSE.get(), SoundSource.BLOCKS, Mth.lerp(level.random.nextFloat(), 1.75f, 2.5f), Mth.lerp(level.random.nextFloat(), 0.8f, 1.2f));
                } else {
                    level.playSound(null, pos, STSounds.REDSTONE_HEART_PULSE_SMALL.get(), SoundSource.BLOCKS, Mth.lerp(level.random.nextFloat(), 1.0f, 1.5f), Mth.lerp(level.random.nextFloat(), 0.8f, 1.2f));
                }
                level.gameEvent(null, GameEvent.BLOCK_ACTIVATE, pos);
                if (Services.CONFIG.getBoolConfigValue("redstoneHeartPulses")) {
                    for (int dx = -RADIUS; dx <= RADIUS; dx++) {
                        for (int dy = -RADIUS; dy <= RADIUS; dy++) {
                            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                                if (pos.offset(dx, dy, dz) != pos) {
                                    BlockPos radiusPos = pos.offset(dx, dy, dz);
                                    BlockState conductedBlock = level.getBlockState(radiusPos);

                                    if (isInDistance(pos, radiusPos, RADIUS)) {
                                        if (conductedBlock.is(STTags.BlockTags.REDSTONE_HEART_PULSE_CONDUCTIVE)) {
                                            level.scheduleTick(radiusPos, level.getBlockState(radiusPos).getBlock(), getDistance(pos, radiusPos));
                                        } else if (conductedBlock.getBlock() instanceof RedStoneOreBlock) {
                                            level.setBlock(radiusPos, level.getBlockState(radiusPos).setValue(RedStoneOreBlock.LIT, true), 2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                List<Entity> entities = level.getEntities(null, new AABB(pos).inflate(6, 6, 6));
                for (Entity targetEntity : entities) {
                    if (targetEntity instanceof RedstoneHeartConductive redstoneEntity) {
                        redstoneEntity.onHeartPulse();
                    }
                    if (targetEntity instanceof LivingEntity living && living.hasEffect(STEffects.RED_FEVER)) {
                        living.hurt(new DamageSource(
                                living.level().registryAccess()
                                        .registryOrThrow(Registries.DAMAGE_TYPE)
                                        .getHolderOrThrow(STDataRegistries.DamageTypes.REDRIFT), living, living), 4.0F);
                        RedFeverEffect.sparkArc((ServerLevel) level, living, pos);
                    }
                }
            }
        } else if (state.getValue(PULSING) && level.getGameTime() >= entity.nextResetGameTime) {
            level.setBlockAndUpdate(pos, state.setValue(PULSING, false));
            entity.nextPulseGameTime = level.getGameTime() + level.random.nextIntBetweenInclusive(200, 700);
            entity.nextResetGameTime = 0;
            entity.setChanged();
        }
    }

    public void clientTick(Level level, BlockPos pos, BlockState state, RedstoneHeartBlockEntity entity) {
        if (entity.nextAmbientSound == 0) {
            if (Minecraft.getInstance().player != null && Minecraft.getInstance().player.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) < 14) {
                level.playLocalSound(pos.getX(), pos.getY(), pos.getZ(), STSounds.REDSTONE_HEART_AMBIENT.get(), SoundSource.AMBIENT, 0.6f, 1.0f, false);
                entity.nextAmbientSound = level.random.nextIntBetweenInclusive(100, 150);
            }
        } else {
            entity.nextAmbientSound--;
        }
        tick(level, pos, state, entity);
    }

        @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new RedstoneHeartBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        return type == STBlockEntities.REDSTONE_HEART.get() ? (lvl, pos, blockState, blockEntity) -> {
            if (lvl.isClientSide()) {
                clientTick(lvl, pos, blockState, ((RedstoneHeartBlockEntity)blockEntity));
            } else {
                tick(lvl, pos, blockState, ((RedstoneHeartBlockEntity)blockEntity));
            }
        } : null;
    }
}
