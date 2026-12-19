package net.hecco.subterrous.mixin.misc;

import com.mojang.serialization.DataResult;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.throwing_pick.ThrowingPickValuesAccessor;
import net.minecraft.core.GlobalPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(Player.class)
public abstract class PlayerMixin implements ThrowingPickValuesAccessor {

    @Unique
    public Optional<GlobalPos> subterrous$throwingPickDestroyPos = Optional.empty();
    @Unique
    public float subterrous$throwingPickDestroyProgress = 0;

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$readAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        if (compound.contains("ThrowingPickBreakPos", 10)) {
            DataResult<GlobalPos> var10001 = GlobalPos.CODEC.parse(NbtOps.INSTANCE, compound.get("ThrowingPickBreakPos"));
            this.subterrous$throwingPickDestroyPos = var10001.resultOrPartial((i) -> Subterrous.LOGGER.error(""));
        }
        this.subterrous$throwingPickDestroyProgress = compound.getFloat("ThrowingPickBreakProgress");
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$addAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        if (subterrous$throwingPickDestroyPos.isPresent() && GlobalPos.CODEC.encodeStart(NbtOps.INSTANCE, subterrous$throwingPickDestroyPos.get()).resultOrPartial((i) -> Subterrous.LOGGER.error("")).isPresent()) {
            compound.put("ThrowingPickBreakPos", GlobalPos.CODEC.encodeStart(NbtOps.INSTANCE, subterrous$throwingPickDestroyPos.get()).resultOrPartial((i) -> Subterrous.LOGGER.error("")).get());
        }
        compound.putFloat("ThrowingPickBreakProgress", this.subterrous$throwingPickDestroyProgress);
    }

    @Override
    public Optional<GlobalPos> getThrowingPickPos() {
        return this.subterrous$throwingPickDestroyPos;
    }

    @Override
    public void setThrowingPickPos(Optional<GlobalPos> globalPos) {
        this.subterrous$throwingPickDestroyPos = globalPos;
    }

    @Override
    public float getThrowingPickProgress() {
        return this.subterrous$throwingPickDestroyProgress;
    }

    @Override
    public void setThrowingPickProgress(float progress) {
        this.subterrous$throwingPickDestroyProgress = progress;
        this.subterrous$shouldLerp = true;
    }

    @Unique
    private float subterrous$lerpedProgress = 0;
    @Unique
    private boolean subterrous$shouldLerp = true;
    @Unique
    private GlobalPos subterrous$lastBlockPos = null;

    @Inject(method = "tick", at = @At("TAIL"))
    private void subterrous$throwingPickTick(CallbackInfo ci) {
        if (getThrowingPickPos().isPresent() && subterrous$lastBlockPos != null && !getThrowingPickPos().get().equals(subterrous$lastBlockPos)) {
            subterrous$lerpedProgress = 0;
        }
        if (getThrowingPickPos().isPresent() && getThrowingPickProgress() > 0) {
            if (Math.round(subterrous$lerpedProgress) != Math.round(getThrowingPickProgress()) && subterrous$shouldLerp) {
                float lerped = Mth.lerp(0.5f, subterrous$lerpedProgress, getThrowingPickProgress());
                ((Player) (Object) this).level().destroyBlockProgress(((Player) (Object) this).getId(), getThrowingPickPos().get().pos(), (int) Math.ceil(lerped));
                this.subterrous$lerpedProgress = lerped;
                subterrous$lastBlockPos = getThrowingPickPos().get();
            } else {
                subterrous$lerpedProgress = getThrowingPickProgress();
                subterrous$shouldLerp = false;
            }
        } else if (subterrous$lerpedProgress > 0) {
            subterrous$lerpedProgress = 0;
        }
    }
}
