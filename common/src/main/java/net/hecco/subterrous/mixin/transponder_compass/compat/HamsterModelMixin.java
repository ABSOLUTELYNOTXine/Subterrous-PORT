package net.hecco.subterrous.mixin.transponder_compass.compat;

import net.hecco.subterrous.definition.entity.transponder_compass.compat.HamsterModelAccessor;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.gen.Accessor;

@Pseudo
@Mixin(targets = "com.ninni.spawn.client.model.entity.mammal.HamsterModel", remap = false)
public interface HamsterModelMixin extends HamsterModelAccessor {
    @Accessor("body")
    ModelPart subterrous$getBody();

    @Accessor("root")
    ModelPart subterrous$getRoot();

    @Accessor("all")
    ModelPart subterrous$getAll();
}
