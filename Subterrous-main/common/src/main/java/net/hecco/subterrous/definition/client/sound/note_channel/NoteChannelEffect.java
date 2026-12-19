package net.hecco.subterrous.definition.client.sound.note_channel;

import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum NoteChannelEffect implements StringRepresentable {
    NONE,
    VIBRATO,
    PITCH_SHIFT_UP,
    PITCH_SHIFT_DOWN;

    public String toString() {
        return this.getSerializedName();
    }

    @Override
    public @NotNull String getSerializedName() {
        switch (this) {
            case VIBRATO -> {
                return "vibrato";
            }
            case PITCH_SHIFT_UP -> {
                return "pitch_shift_up";
            }
            case PITCH_SHIFT_DOWN -> {
                return "pitch_shift_down";
            }
            default -> {
                return "none";
            }
        }
    }
}
