package net.hecco.subterrous.definition.client.sound.note_channel;

import net.minecraft.util.StringRepresentable;

public enum NoteChannelEffect implements StringRepresentable {
    NONE,
    VIBRATO,
    PITCH_SHIFT_UP,
    PITCH_SHIFT_DOWN;

    @Override
    public String getSerializedName() {
        return switch (this) {
            case VIBRATO -> "vibrato";
            case PITCH_SHIFT_UP -> "pitch_shift_up";
            case PITCH_SHIFT_DOWN -> "pitch_shift_down";
            default -> "none";
        };
    }
}
