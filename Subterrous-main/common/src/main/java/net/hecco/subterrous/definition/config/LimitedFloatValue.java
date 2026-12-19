package net.hecco.subterrous.definition.config;

public class LimitedFloatValue {
    private float value;
    public float defaultValue;
    public final float min;
    public final float max;
    public LimitedFloatValue(float value, float min, float max) {
        this.value = value;
        this.defaultValue = value;
        this.min = min;
        this.max = max;
    }
    public float value() {
        return this.value;
    }
    public void setValue(float i) {
        value = Math.clamp(i, min, max);
    }
}