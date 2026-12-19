package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.definition.block.NoteChannelBaseBlock;
import net.hecco.subterrous.definition.block.NoteChannelBlock;
import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrument;
import net.hecco.subterrous.definition.client.sound.note_channel.NoteChannelEffect;
import net.hecco.subterrous.definition.client.sound.note_channel.NoteChannelSoundInstance;
import net.hecco.subterrous.platform.ClientServices;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static net.hecco.subterrous.definition.block.NoteChannelBlock.FACING;
import static net.hecco.subterrous.definition.block.NoteChannelBlock.getNextBlockPos;

public class NoteChannelBlockEntity extends BlockEntity {

    public static final Map<ResourceLocation, NoteChannelInstrument> INSTRUMENTS = new HashMap<>();
    public static final Map<ResourceLocation, NoteChannelInstrument> TAG_INSTRUMENTS = new HashMap<>();
    public static final Map<NoteBlockInstrument, NoteChannelInstrument> NOTE_BLOCK_TO_INSTRUMENT = new HashMap<>();
    public static final Map<TagKey<Block>, NoteChannelInstrument> BLOCK_TAG_TO_INSTRUMENT = new HashMap<>();

    public Object soundInstance;
    private int noteDuration = 0;
    private int noteTime = -1;

    private int note = 0;

    public NoteChannelBlockEntity(BlockPos pos, BlockState blockState) {
        super(STBlockEntities.NOTE_CHANNEL.get(), pos, blockState);
    }

    public void cycleNote() {
        note++;
        if (note > 24) {
            note = 0;
        }
        setChanged();
    }

    public int getNote() {
        return note;
    }

    public void startPlayingNote(int duration) {
        noteDuration = duration;
        noteTime = 0;
    }

    public void interruptNote() {
        if (soundInstance instanceof NoteChannelSoundInstance instance) instance.fadeOut();;
        soundInstance = null;
        noteTime = -1;
    }

    public void endNote() {
        noteTime = -1;
    }

    public boolean isNotePlaying() {
        return noteTime >= 0;
    }

    public float getNoteProgress() {
        return noteDuration <= 0 || noteTime < 0 ? 0f : Math.min(1f, noteTime / (float) noteDuration);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, NoteChannelBlockEntity entity) {
        if (entity.noteTime < 0) return;
        if (++entity.noteTime > entity.noteDuration) {
            entity.endNote();
            return;
        }
        if (!level.isClientSide() && entity.noteTime % 2 == 0) {
            for (Player player : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(8))) {
                STDataRegistries.CriteriaTriggers.PLAY_NOTE_CHANNEL.get().trigger((ServerPlayer) player, entity.noteTime);
            }
        }
    }

    public void createSoundInstance(Level level, BlockPos pos, NoteChannelInstrument instrument) {
        if (!level.isClientSide() || !shouldPlaySound(level, pos)) return;
        soundInstance = ClientServices.CLIENT.createNoteChannelSoundInstance(level, pos, getNotePitch(note), instrument);
        if (soundInstance != null) {
            level.playLocalSound(pos.getX() + 0.5f, pos.getY() + 0.5f, pos.getZ() + 0.5f, instrument.startSound().value(), SoundSource.RECORDS, 1.1f, getNotePitch(this.note), false);
        }
    }

    public static float getNotePitch(int note) {
        return (float)Math.pow(2.0, (double)(note - 12) / 12.0);
    }

    @Override
    public void setRemoved() {
        interruptNote();
        super.setRemoved();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("note", note);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = super.getUpdateTag(registries);
        tag.putInt("note", note);
        return tag;
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        note = tag.getInt("note");
    }

    public static int getChannelLength(Level level, BlockPos pos) {
        int length = 1;
        for (int i = 1; i < NoteChannelBlock.MAX_LENGTH; i++) {
            BlockState state = level.getBlockState(getNextBlockPos(pos, level.getBlockState(pos), i));
            if (state.is(STTags.BlockTags.NOTE_CHANNEL_CHANNEL_BLOCKS) && state.getValue(FACING) == level.getBlockState(pos).getValue(FACING)) {
                length++;
            } else {
                return length;
            }
        }
        return length;
    }

    public static void stopAllInChannel(Level level, BlockPos pos) {
        BoundingBox boundingBox = new BoundingBox(pos);
        if (level.getBlockState(pos).getBlock() instanceof NoteChannelBaseBlock) {
            level.setBlock(pos, level.getBlockState(pos).setValue(NoteChannelBaseBlock.FRAME, 0), 2);
        }
        for (int i = 1; i < NoteChannelBlock.MAX_LENGTH; i++) {
            BlockPos nextBlockPos = getNextBlockPos(pos, level.getBlockState(pos), i);
            BlockState state = level.getBlockState(nextBlockPos);
            if (state.is(STTags.BlockTags.NOTE_CHANNEL_CHANNEL_BLOCKS) && state.getValue(FACING) == level.getBlockState(pos).getValue(FACING)) {
                if (state.getBlock() instanceof NoteChannelBlock) {
                    level.setBlock(nextBlockPos, state.setValue(NoteChannelBlock.FRAME, 0), 2);
                }
                boundingBox.encapsulate(nextBlockPos);
            } else {
                break;
            }
        }
        if (level instanceof ServerLevel level1) {
            level1.getBlockTicks().clearArea(boundingBox);
        }
    }

    public static boolean shouldPlaySound(Level level, BlockPos pos) {
        int length = getChannelLength(level, pos) + 1;
        return level.getBlockState(pos.relative(level.getBlockState(pos).getValue(FACING), length)).isAir();
    }

    public static ArrayList<NoteChannelEffect> getEffectSequence(Level level, BlockPos pos) {
        int length = getChannelLength(level, pos);
        ArrayList<NoteChannelEffect> sequence = new ArrayList<>();
        for (int i = 1; i < length; i++) {
            BlockState state = level.getBlockState(getNextBlockPos(pos, level.getBlockState(pos), i));
            if (state.getBlock() instanceof NoteChannelBlock block && state.getValue(FACING) == level.getBlockState(pos).getValue(FACING)) {
                sequence.add(block.getNoteChannelEffect());
            }
        }
        return sequence;
    }
}
