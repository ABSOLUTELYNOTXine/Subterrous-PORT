package net.hecco.subterrous.platform.services;

import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrument;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public interface ClientHelper {
    Object createNoteChannelSoundInstance(Level level, BlockPos pos, float pitch, NoteChannelInstrument instrument);
}
