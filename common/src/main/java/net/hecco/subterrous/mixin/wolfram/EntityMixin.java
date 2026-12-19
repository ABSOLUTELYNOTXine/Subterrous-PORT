package net.hecco.subterrous.mixin.wolfram;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Shadow public float fallDistance;

    @Shadow public abstract void setOnGround(boolean onGround);
    @Shadow public abstract boolean onGround();
    @Shadow public abstract Level level();
    @Shadow public abstract Vec3 position();
    @Shadow public abstract boolean isInLiquid();

    @Shadow public abstract void setDeltaMovement(double x, double y, double z);

    @Shadow public abstract Vec3 getDeltaMovement();

    @Inject(method = "checkFallDamage", at = @At("HEAD"))
    private void subterrous$fallDamageCustomINJ(double y, boolean onGround, BlockState state, BlockPos pos, CallbackInfo ci) {
        subterrous$checkFallDmgInj(y, onGround, state, pos, ci);
    }

    @Unique
    protected void subterrous$checkFallDmgInj(double y, boolean onGround, BlockState state, BlockPos pos, CallbackInfo ci) {
    }
}
