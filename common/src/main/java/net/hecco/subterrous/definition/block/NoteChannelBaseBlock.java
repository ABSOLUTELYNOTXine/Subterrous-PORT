package net.hecco.subterrous.definition.block;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.CalibratedDaylightDetectorBlockEntity;
import net.hecco.subterrous.definition.block.entity.NoteChannelBlockEntity;
import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrument;
import net.hecco.subterrous.definition.client.sound.note_channel.NoteChannelSoundInstance;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.*;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import static net.hecco.subterrous.definition.block.NoteChannelBlock.*;

public class NoteChannelBaseBlock extends Block implements EntityBlock {

    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;
    public static final IntegerProperty FRAME = IntegerProperty.create("frame", 0, 7);
    public static final DirectionProperty FACING = BlockStateProperties.FACING;


    public NoteChannelBaseBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(POWERED, false).setValue(FRAME, 0).setValue(FACING, Direction.UP));
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return STBlocks.NOTE_CHANNEL.get().asItem().getDefaultInstance();
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context) == null ? null : super.getStateForPlacement(context).setValue(FACING, context.getClickedFace());
    }

    public NoteChannelInstrument getInstrument(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(getPrevBlockPos(pos, level.getBlockState(pos)));
        for (TagKey<Block> tag : NoteChannelBlockEntity.BLOCK_TAG_TO_INSTRUMENT.keySet()) {
            if (state.is(tag)) {
                return NoteChannelBlockEntity.BLOCK_TAG_TO_INSTRUMENT.get(tag);
            }
        }
        if (NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.containsKey(state.instrument())) {
            return NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.get(state.instrument());
        }
        return NoteChannelBlockEntity.NOTE_BLOCK_TO_INSTRUMENT.get(NoteBlockInstrument.HARP);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        boolean powered = level.hasNeighborSignal(pos);
        if (powered != state.getValue(POWERED) && level instanceof ServerLevel level1 && level.getBlockEntity(pos) instanceof NoteChannelBlockEntity entity) {
            if (powered) {
                playNote(level1, pos, entity);
                level.setBlock(pos, state.setValue(POWERED, true), 3);
            } else if (state.getValue(FRAME) == 0) {
                level.setBlock(pos, state.setValue(POWERED, false), 3);
            }
        }
        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, movedByPiston);
    }


    @Override
    protected boolean triggerEvent(BlockState state, Level level, BlockPos pos, int id, int param) {
        if (level.getBlockEntity(pos) instanceof NoteChannelBlockEntity entity) {
            if (id == 1) {
                entity.interruptNote();
                NoteChannelBlockEntity.stopAllInChannel(level, pos);
                return true;
            }
            NoteChannelInstrument instrument = getInstrument(level, pos);
            if (instrument != null) {
                entity.startPlayingNote(param);
                if (level.isClientSide()) {
                    entity.createSoundInstance(level, pos, instrument);
                } else {
                    level.scheduleTick(pos, this, 2);
                }
                return true;
            }
        }
        return super.triggerEvent(state, level, pos, id, param);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean powered = level.hasNeighborSignal(pos);
        if (state.getValue(FRAME) < 7) {
            level.setBlock(pos, state.setValue(POWERED, true).cycle(FRAME), Block.UPDATE_ALL);
            level.scheduleTick(pos, this, 2);
            if (state.getValue(FRAME) == 3 && nextBlockIsPartOfChannel(level, pos)) {
                level.scheduleTick(getNextBlockPos(pos, state), level.getBlockState(getNextBlockPos(pos, state)).getBlock(), 2);
            }
        } else {
            level.setBlock(pos, state.setValue(FRAME, 0).setValue(POWERED, powered), Block.UPDATE_ALL);
        }
        super.tick(state, level, pos, random);
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction direction, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos neighborPos) {
        BlockState prevState = level.getBlockState(getPrevBlockPos(pos, state));
        int lengthBelow = getLengthBelow(level, pos);
        if ((lengthBelow <= 1 || lengthBelow > MAX_LENGTH) && !prevState.is(STBlocks.NOTE_CHANNEL_BASE.get())) {
            return state;
        }
        if (nextBlockIsPartOfChannel(level, pos) && lengthBelow < MAX_LENGTH) {
            return STBlocks.NOTE_CHANNEL.get().defaultBlockState().setValue(NoteChannelBlock.END, false).setValue(FACING, state.getValue(FACING));
        } else {
            return STBlocks.NOTE_CHANNEL.get().defaultBlockState().setValue(NoteChannelBlock.END, true).setValue(FACING, state.getValue(FACING));
        }
    }

    public static float getNotePitch(int note) {
        return (float)Math.pow(2.0, (double)(note - 12) / 12.0);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (level.getBlockEntity(pos) instanceof NoteChannelBlockEntity entity) {
            if (player.isCrouching()) {
                if (!level.isClientSide()) {
                    playNote((ServerLevel) level, pos, entity);
                }
                if (entity.soundInstance == null) {
                    spawnNoteParticle(level, pos, entity.getNote(), hitResult.getDirection());
                }
                return ItemInteractionResult.SUCCESS;
            }
            if (!player.getItemInHand(hand).is(STBlocks.NOTE_CHANNEL.get().asItem())) {
                entity.cycleNote();
                int i = entity.getNote();
                float f = getNotePitch(i);

                Holder<SoundEvent> ev = getInstrument(level, pos).getNoteBlockSound();

                level.playSeededSound(null, (double) pos.getX() + 0.5, (double) pos.getY() + 0.5, (double) pos.getZ() + 0.5, ev, SoundSource.RECORDS, 3.0f, f, 1);
                spawnNoteParticle(level, pos, entity.getNote(), hitResult.getDirection());
                level.gameEvent(player, GameEvent.NOTE_BLOCK_PLAY, pos);

                if (entity.soundInstance != null) {
                    ((NoteChannelSoundInstance) entity.soundInstance).fadeOut();
                }

                player.awardStat(Stats.TUNE_NOTEBLOCK);
                return ItemInteractionResult.SUCCESS;
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    public static void spawnNoteParticle(Level level, BlockPos pos, int note, Direction direction) {
        double posX = pos.getX();
        double posY = pos.getY() + 0.5;
        double posZ = pos.getZ();
        switch (direction) {
            case UP, DOWN -> {
                posX += 0.5;
                posZ += 0.5;
                posY += 0.7;
            }
            case NORTH -> {
                posX += 0.5;
                posZ -= 0.2;
            }
            case SOUTH -> {
                posX += 0.5;
                posZ += 1.2;
            }
            case EAST -> {
                posX += 1.2;
                posZ += 0.5;
            }
            case WEST -> {
                posX -= 0.2;
                posZ += 0.5;
            }
        }
        level.addParticle(ParticleTypes.NOTE, posX, posY, posZ, note / 24.0F, 0.0F, 0.0F);
    }

    @Override
    protected void attack(BlockState state, Level level, BlockPos pos, Player player) {
        if (level.getBlockEntity(pos) instanceof NoteChannelBlockEntity entity) {
            if (!level.isClientSide()) {
                playNote((ServerLevel) level, pos, entity);
            }
            if (entity.soundInstance != null) {
                spawnNoteParticle(level, pos, entity.getNote(), player.getDirection().getOpposite());
            }
        }
        super.attack(state, level, pos, player);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, POWERED, FRAME);
        super.createBlockStateDefinition(builder);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new NoteChannelBlockEntity(blockPos, blockState);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        return (level1, pos, state1, type1) -> NoteChannelBlockEntity.tick(level1, pos, state1, (NoteChannelBlockEntity) type1);
    }

    private void playNote(ServerLevel level, BlockPos pos, NoteChannelBlockEntity entity) {
        NoteChannelInstrument instrument = getInstrument(level, pos);
        if (instrument == null || !NoteChannelBlockEntity.shouldPlaySound(level, pos)) return;
        if (entity.isNotePlaying()) {
            level.blockEvent(pos, this, 1, 0);
            level.gameEvent(GameEvent.NOTE_BLOCK_PLAY, pos, GameEvent.Context.of(entity.getBlockState()));
        } else {
            int duration = getNoteDuration(NoteChannelBlockEntity.getEffectSequence(level, pos).size(), instrument.startFade(), instrument.sustainFade(), instrument.releaseFadeAmount());
            level.blockEvent(pos, this, 0, duration);
            level.gameEvent(GameEvent.NOTE_BLOCK_PLAY, pos, GameEvent.Context.of(entity.getBlockState()));
        }
    }

    public static final int LENGTH_PER_BLOCK = 12;
    public static final int MAX_TICKS = 20 * 60;

    public static int getNoteDuration(int effectCount, boolean startFade, boolean sustainFade, float releaseFade) {
        float volume = startFade ? 0.1f : 5f;
        boolean fading = false;
        for (int ticks = 1; ticks <= MAX_TICKS; ticks++) {
            if (startFade) {
                if (ticks == 2) volume = 3;
                else if (ticks == 3) volume = 5;
            }
            if (!fading) {
                if ((ticks + 8) / LENGTH_PER_BLOCK >= effectCount) fading = true;
                if (sustainFade) volume = Math.max(volume - 0.06f, 0);
            } else {
                volume = Math.max(volume - releaseFade * 3, 0);
            }
            if (volume <= 0 && ticks > LENGTH_PER_BLOCK / 2) return ticks;
        }
        return MAX_TICKS;
    }
}
