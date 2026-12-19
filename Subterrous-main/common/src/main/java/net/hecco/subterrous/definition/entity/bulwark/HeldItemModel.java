package net.hecco.subterrous.definition.entity.bulwark;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.HumanoidArm;

public interface HeldItemModel {
    ModelPart subterrous$getHeldItemModelPart(HumanoidArm arm);
}
