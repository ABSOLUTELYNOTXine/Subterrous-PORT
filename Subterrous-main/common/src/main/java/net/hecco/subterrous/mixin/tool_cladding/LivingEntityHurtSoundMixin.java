package net.hecco.subterrous.mixin.tool_cladding;

import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityHurtSoundMixin extends Entity {

    public LivingEntityHurtSoundMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Shadow public abstract void makeSound(@Nullable SoundEvent sound);

    @Inject(method = "playHurtSound", at = @At("HEAD"), cancellable = true)
    private void subterrous$claddingSoundEffects(DamageSource source, CallbackInfo ci) {
        if (source.getWeaponItem() != null && source.getWeaponItem().has(STComponents.TOOL_CLADDING.get())) {
            if (source.getWeaponItem().get(STComponents.TOOL_CLADDING.get()).material().effects().has(ToolCladdingEffectComponents.INTERACT_SOUND)) {
                makeSound(source.getWeaponItem().get(STComponents.TOOL_CLADDING.get()).material().effects().get(ToolCladdingEffectComponents.INTERACT_SOUND).value());
            }
            if (source.getWeaponItem().get(STComponents.TOOL_CLADDING.get()).material().effects().has(ToolCladdingEffectComponents.REMOVE_INTERACT_SOUND)) {
                ci.cancel();
            }
        }
    }

    @Inject(method = "hurt", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/WalkAnimationState;setSpeed(F)V", shift = At.Shift.AFTER))
    private void subterrous$claddingParticleEffects(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (source.getWeaponItem() != null && source.getWeaponItem().has(STComponents.TOOL_CLADDING.get())) {
            if (source.getWeaponItem().get(STComponents.TOOL_CLADDING.get()).material().effects().has(ToolCladdingEffectComponents.PARTICLE_EFFECT)) {
                for (int i = 0; i < this.level().random.nextIntBetweenInclusive(10, 15); i++) {
                    ((ServerLevel) this.level()).sendParticles(source.getWeaponItem().get(STComponents.TOOL_CLADDING.get()).material().effects().get(ToolCladdingEffectComponents.PARTICLE_EFFECT), getRandomX(1.0f), getRandomY(), getRandomZ(1.0f), 1, 0.0, 0.0, 0.0, 0.1);
                }
            }
        }
    }
}
