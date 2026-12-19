package net.hecco.subterrous.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.hecco.subterrous.registry.misc.STAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @ModifyReturnValue(at = @At("RETURN"), method = "createLivingAttributes")
    private static AttributeSupplier.Builder subterrous$createLivingAttributes(AttributeSupplier.Builder original) {
        return original
                .add(STAttributes.GENERIC_BUOYANCY)
                .add(STAttributes.GENERIC_SPRINT_SPEED)
                .add(STAttributes.GENERIC_HARDNESS_NEGATION)
                .add(STAttributes.GENERIC_HEALTH_NEGATION)
                ;
    }
}
