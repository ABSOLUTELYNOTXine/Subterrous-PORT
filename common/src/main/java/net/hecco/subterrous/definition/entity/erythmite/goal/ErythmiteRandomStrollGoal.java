package net.hecco.subterrous.definition.entity.erythmite.goal;

import net.hecco.subterrous.definition.entity.WaterAvoidingLowerPreferedRandomStrollGoal;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;

public class ErythmiteRandomStrollGoal extends WaterAvoidingLowerPreferedRandomStrollGoal {
    private final Erythmite erythmite;

    public ErythmiteRandomStrollGoal(Erythmite erythmite, double speedModifier) {
        super(erythmite, speedModifier);
        this.erythmite = erythmite;
    }

    public ErythmiteRandomStrollGoal(Erythmite erythmite, double speedModifier, float probability) {
        super(erythmite, speedModifier, probability);
        this.erythmite = erythmite;
    }

    @Override
    public boolean canUse() {
        return !erythmite.hasEgg() && super.canUse();
    }
}
