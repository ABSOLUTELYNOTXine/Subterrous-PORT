package net.hecco.subterrous.mixin.wolfram;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.subterrous.registry.misc.STAttributes;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Shadow @Final private static AttributeModifier SPEED_MODIFIER_SPRINTING;

    @ModifyVariable(method = "hurt", at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private float subterrous$wolframNegateHealth(float amount, DamageSource source) {
        LivingEntity target = (LivingEntity) (Object) this;

        if (!(source.getEntity() instanceof LivingEntity attacker)) return amount;
        double healthNegation = attacker.getAttributeValue(STAttributes.GENERIC_HEALTH_NEGATION);
        double healthNegationCliff = 400.0D;
        double healthNegationScaling = Math.max(0.0D, (target.getMaxHealth() - 100.0D) / (healthNegationCliff - 100.0D));
        float healthNegationEffectiveness = (float) (target.getMaxHealth() > healthNegationCliff ? 0.005D : Math.max(0.01D, 1.0D - 0.99D * healthNegationScaling * healthNegationScaling));

        if (!target.getType().is(STTags.EntityTags.HEALTH_NEGATION_IMMUNE)) {
            if (healthNegation != 0.0D) {
                float healthNegationDamage = (float) (healthNegation * healthNegationEffectiveness);

                if (target.getType().is(STTags.EntityTags.PARTIALLY_REDUCED_HEALTH_NEGATION)) {
                    healthNegationDamage *= 0.75F;
                } else if (target.getType().is(STTags.EntityTags.REDUCED_HEALTH_NEGATION)) {
                    healthNegationDamage *= 0.5F;
                }
                return amount + target.getMaxHealth() * healthNegationDamage;
            }

            if (source.is(STTags.DamageTags.NEGATES_HEALTH)) {
                float healthNegationDamage = 0.4F * healthNegationEffectiveness;

                if (target.getType().is(STTags.EntityTags.PARTIALLY_REDUCED_HEALTH_NEGATION)) {
                    healthNegationDamage *= 0.75F;
                } else if (target.getType().is(STTags.EntityTags.REDUCED_HEALTH_NEGATION)) {
                    healthNegationDamage *= 0.5F;
                }
                return amount + target.getMaxHealth() * healthNegationDamage;
            }
        }
        return amount;
    }
    //consider config for the cliff hp (the point that should be 1%, default is 400 max hp)
    //consider config for % lost for both partial and reduced health negation entity type tags, default is 25% and 50% respectively

    @ModifyVariable(method = "getFluidFallingAdjustedMovement", at = @At("HEAD"), argsOnly = true)
    private double subterrous$modifyUnderwaterGravity(double gravity) {
        LivingEntity entity = (LivingEntity) (Object) this;
        double modifier;
        if (entity.getDeltaMovement().y > 0.0F) {
            modifier = entity.getAttributeValue(STAttributes.GENERIC_BUOYANCY) * -0.2f + 1;
        } else {
            modifier = entity.getAttributeValue(STAttributes.GENERIC_BUOYANCY) * -1.2f + 1;
        }
        return gravity * modifier;
    }

    @WrapOperation(method = "setSprinting", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/AttributeInstance;addTransientModifier(Lnet/minecraft/world/entity/ai/attributes/AttributeModifier;)V"))
    private void subterrous$applySprintSpeedAttribute(AttributeInstance instance, AttributeModifier modifier, Operation<Void> original) {
        var attribute = ((LivingEntity) (Object) this).getAttribute(STAttributes.GENERIC_SPRINT_SPEED);
        if (attribute == null) {
            original.call(instance, modifier);
        } else {
            original.call(instance, new AttributeModifier(SPEED_MODIFIER_SPRINTING.id(), SPEED_MODIFIER_SPRINTING.amount() * (1 + attribute.getValue()), SPEED_MODIFIER_SPRINTING.operation()));
        }
    }

    @WrapOperation(method = "jumpFromGround", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;addDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"))
    private void subterrous$applySprintSpeedAttributeJumping(LivingEntity instance, Vec3 vec3, Operation<Void> original) {
        var attribute = ((LivingEntity) (Object) this).getAttribute(STAttributes.GENERIC_SPRINT_SPEED);
        if (attribute == null) {
            original.call(instance, vec3);
        } else {
            original.call(instance, vec3.scale(Math.clamp(1 + attribute.getValue(), -0.5f, 5)));
        }
    }
}
