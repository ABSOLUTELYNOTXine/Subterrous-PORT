package net.hecco.subterrous.mixin.misc;

import net.minecraft.world.entity.monster.Slime;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Slime.class)
public abstract class SlimeMixin {
    @Unique
    private float subterrous$squishyStore;

    @Shadow public float squish;
    @Shadow public float oSquish;

    @Inject(method = "tick", at = @At("HEAD"))
    private void subterrous$mojangWillYouLikeEverFixThisLol(CallbackInfo ci) {
        this.subterrous$squishyStore = this.squish;
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Mob;tick()V", shift = At.Shift.AFTER))
    private void subterrous$itsBeenHereSinceLike2011SoIdk(CallbackInfo ci) {
        this.oSquish = this.subterrous$squishyStore;
    }
}
