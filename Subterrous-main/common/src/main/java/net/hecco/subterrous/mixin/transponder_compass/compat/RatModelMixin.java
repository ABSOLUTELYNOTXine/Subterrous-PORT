package net.hecco.subterrous.mixin.transponder_compass.compat;

import net.hecco.subterrous.definition.entity.transponder_compass.compat.RatModelAccessor;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

@Pseudo
@Mixin(targets = "com.teamabnormals.caverns_and_chasms.client.model.RatModel", remap = false)
public interface RatModelMixin extends RatModelAccessor {
    @Accessor("body")
    ModelPart subterrous$getBody();
}
