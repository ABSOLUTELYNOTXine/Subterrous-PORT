package net.hecco.subterrous.mixin.transponder_compass;

import net.minecraft.client.model.OcelotModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(OcelotModel.class)
public interface OcelotModelAccessor {
    @Accessor("body")
    ModelPart subterrous$getBody();
}
