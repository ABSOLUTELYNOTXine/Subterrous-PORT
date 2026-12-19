package net.hecco.subterrous.mixin.redrift;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.large_area_effect.RedriftCloud;
import net.hecco.subterrous.registry.content.STEffects;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STParticles;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThrownPotion.class)
public abstract class ThrownPotionMixin {
    @ModifyExpressionValue(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/alchemy/PotionContents;hasEffects()Z"))
    private boolean subterrous$catchForAggregate(boolean original, @Local(ordinal = 0) PotionContents potionContents) {
        ThrownPotion self = (ThrownPotion)(Object)this;
        if (original && self.getItem().is(STItems.BILLOWING_POTION.get())) {
            LargeAreaEffectCloud cloud = LargeAreaEffectCloud.createAtPos(self.level(), self.getX(), self.getY(), self.getZ());

            cloud.setRadius(1F);
            cloud.setPresetVeloc(new Vec3(0.0, 0.0, 0.0));
            cloud.setWaitTime(4);
            cloud.setRadiusPerTick(cloud.getRadius() * 5 / (float)cloud.getDuration());
            cloud.setDuration(350);
            cloud.setPotionContents(potionContents);
            if (self.getOwner() instanceof LivingEntity livingentity) {
                cloud.setOwner(livingentity);
            }

            self.level().addFreshEntity(cloud);
            return false;
        }
        return original;
    }

    @Inject(method = "onHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;getOrDefault(Lnet/minecraft/core/component/DataComponentType;Ljava/lang/Object;)Ljava/lang/Object;"), cancellable = true)
    private void subterrous$thrownRedrift(HitResult result, CallbackInfo ci) {
        ThrownPotion self = ((ThrownPotion)(Object)this);
        if (self.getItem().is(STItems.REDRIFT_BOTTLE.get())) {
            RedriftCloud cloud = RedriftCloud.createAtPos(self.level(), self.getX(), self.getY(), self.getZ());

            cloud.setRadius(0.5F);
            cloud.setPresetVeloc(new Vec3(0.0, 0.0, 0.0));
            cloud.setWaitTime(0);
            cloud.setRadiusPerTick(cloud.getRadius() * 5 / (float)cloud.getDuration());
            cloud.setDuration(250);
            cloud.setParticleEndOffset(450);
            cloud.addEffect(new MobEffectInstance(STEffects.RED_FEVER, 800));
            cloud.setParticle(STParticles.REDRIFT_CLOUD.get());
            cloud.setSecondaryParticle(STParticles.REDRIFT_FLECKS.get());
            if (self.getOwner() instanceof LivingEntity livingentity) {
                cloud.setOwner(livingentity);
            }

            self.level().addFreshEntity(cloud);
            self.level().levelEvent(2002, self.blockPosition(), 0xce2e11);
            self.discard();
            ci.cancel();
        }
    }
}
