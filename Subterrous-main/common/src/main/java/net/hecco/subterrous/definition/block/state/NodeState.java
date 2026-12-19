package net.hecco.subterrous.definition.block.state;

import net.minecraft.util.StringRepresentable;

public enum NodeState implements StringRepresentable {
    SENDING,
    RECEIVING,
    LOCKED;

    public String toString() {
        return this.getSerializedName();
    }

    @Override
    public String getSerializedName() {
        switch (this) {
            case RECEIVING -> {
                return "receiving";
            }
            case LOCKED -> {
                return "locked";
            }
            default -> {
                return "sending";
            }
        }
    }
}
