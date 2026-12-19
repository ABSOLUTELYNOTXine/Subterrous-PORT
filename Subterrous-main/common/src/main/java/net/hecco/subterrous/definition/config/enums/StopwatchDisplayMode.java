package net.hecco.subterrous.definition.config.enums;

public enum StopwatchDisplayMode {
    TICKS,
    SECONDS;

    @Override
    public String toString() {
        return switch (this) {
            case SECONDS -> "Seconds";
            default -> "Ticks";
        };
    }
}
