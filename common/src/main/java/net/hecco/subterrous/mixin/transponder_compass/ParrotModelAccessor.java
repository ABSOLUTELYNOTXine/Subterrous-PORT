package net.hecco.subterrous.mixin.transponder_compass;

import net.minecraft.client.model.ParrotModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ParrotModel.class)
public interface ParrotModelAccessor {
    @Accessor("body")
    ModelPart subterrous$getBody();
}
