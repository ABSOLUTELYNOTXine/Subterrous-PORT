package net.hecco.subterrous.mixin.bulwark;

import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {
    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "disableShield", at = @At("HEAD"), cancellable = true)
    private void subterrous$bulwarksAreBetterLetsGo(CallbackInfo ci) {
        if (this.isUsingItem() && this.getUseItem().getItem() instanceof BulwarkItem) {
            ci.cancel();
        }
    }
}
