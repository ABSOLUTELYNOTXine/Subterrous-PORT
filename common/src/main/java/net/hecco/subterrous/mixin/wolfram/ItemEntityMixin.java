package net.hecco.subterrous.mixin.wolfram;

import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin extends EntityMixin {
    @Shadow public abstract ItemStack getItem();
    @Shadow public abstract void setItem(ItemStack stack);

    @Inject(method = "hurt", at = @At("HEAD"), cancellable = true)
    private void subterrous$addWolframInvulnerability(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (this.getItem().is(STTags.ItemTags.WOLFRAM_ITEMS) && source.is(DamageTypeTags.IS_EXPLOSION)) {
            cir.setReturnValue(false);
            cir.cancel();
        }
    }

    @Inject(method = "setUnderwaterMovement", at = @At("HEAD"), cancellable = true)
    private void subterrous$removeBuoyancy(CallbackInfo ci) {
        if (this.getItem().is(STTags.ItemTags.WOLFRAM_ITEMS)) {
            Vec3 vec3d = ((ItemEntity) (Object) this).getDeltaMovement();
            ((ItemEntity) (Object) this).setDeltaMovement(vec3d.x * (double)0.99F, vec3d.y -((ItemEntity) (Object) this).getGravity() * 0.75f, vec3d.z * (double)0.99F);
            ci.cancel();
        }
    }

    @Override
    protected void subterrous$checkFallDmgInj(double y, boolean onGround, BlockState state, BlockPos pos, CallbackInfo ci) {
        if (this.getItem().is(STItems.WOLFRAM_ROD.get()) && onGround && this.fallDistance > 2.9F && !this.isInLiquid()) {
            if (this.level() instanceof ServerLevel serverLevel) {
                serverLevel.playSound(
                        null,
                        this.position().x,
                        this.position().y,
                        this.position().z,
                        STSounds.WOLFRAM_PIPE_FALL.get(),
                        SoundSource.HOSTILE,
                        0.25F + Math.clamp(this.fallDistance/4, 0, 10),
                        (1.0F + (0.3F * (0.5F + this.level().random.nextFloat())) - Math.clamp(this.fallDistance/20, 0f, 0.8f))
                );

                for (int i = 0; i < Math.clamp(this.fallDistance/4, 0, 30); i++) {
                    serverLevel.sendParticles(
                            ParticleTypes.POOF,
                            this.position().x,
                            this.position().y,
                            this.position().z,
                            2,
                            0.0,
                            0.0,
                            0.0,
                            0.0
                    );
                }
            }
        }
    }
}
