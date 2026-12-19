package net.hecco.subterrous.definition.entity;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class WaterAvoidingLowerPreferedRandomStrollGoal extends WaterAvoidingRandomStrollGoal {

    public WaterAvoidingLowerPreferedRandomStrollGoal(PathfinderMob mob, double speedModifier) {
        super(mob, speedModifier);
    }

    public WaterAvoidingLowerPreferedRandomStrollGoal(PathfinderMob mob, double speedModifier, float probability) {
        super(mob, speedModifier, probability);
    }

    @Nullable
    protected Vec3 getPosition() {
        if (this.mob.isInWaterOrBubble()) {
            Vec3 vec3 = LandRandomPos.getPos(this.mob, 15, 7);
            return vec3 == null ? super.getPosition() : vec3;
        } else {
            return this.mob.getRandom().nextFloat() >= this.probability ? UndergroundLandRandomPos.getPos(this.mob, 10, 7) : super.getPosition();
        }
    }
}
