package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.definition.entity.MineableEntity;
import net.hecco.subterrous.definition.entity.player.EntityMiningClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;


@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Shadow @Nullable
    public LocalPlayer player;


    @Shadow @Nullable public ClientLevel level;

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
    private void subterrous$mineableEntityStart(CallbackInfoReturnable<Boolean> cir) {
        Minecraft minecraft = (Minecraft) (Object) this;
        if (minecraft.hitResult instanceof EntityHitResult hitResult && hitResult.getEntity() != null && hitResult.getEntity() instanceof MineableEntity mineableEntity && mineableEntity.canBeMined(player, player.getMainHandItem())) {
            EntityMiningClient.progressDestroy(minecraft);
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
    private void subterrous$mineableEntityContinue(boolean leftClick, CallbackInfo ci) {
        if (EntityMiningClient.progressDestroy((Minecraft) (Object) this)) {
            ci.cancel();
        }
    }

    @Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;tick()V"))
    private void subterrous$mineableEntityTick(CallbackInfo ci) {
        if (level == null) {
            EntityMiningClient.otherPlayerDestroyStates.clear();
        } else {
            long tick = level.getGameTime();
            EntityMiningClient.otherPlayerDestroyStates.entrySet().removeIf(entry -> tick - entry.getValue().lastUpdated() > 80);
            EntityMiningClient.otherPlayerDestroyStates.entrySet().removeIf(entry -> level.getEntity(entry.getKey()) == null);
        }
    }

//    @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
//    private void subterrous$transponderCompassGlow(Entity entity, CallbackInfoReturnable<Boolean> cir) {
//        if (Services.CONFIG.getBoolConfigValue("transponderCompassEntityOutline")) {
//            if (entity.getType().is(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS) && player != null) {
//                ItemStack mainStack = player.getMainHandItem();
//                if (mainStack.is(STItems.TRANSPONDER_COMPASS.get())) {
//                    String linkedUUID = mainStack.get(STComponents.LINKED_ENTITY.get());
//                    if (entity.getStringUUID().equals(linkedUUID)) {
//                        cir.setReturnValue(true);
//                        cir.cancel();
//                    }
//                }
//                ItemStack offStack = player.getItemBySlot(EquipmentSlot.OFFHAND);
//                if (offStack.is(STItems.TRANSPONDER_COMPASS.get())) {
//                    String linkedUUID = offStack.get(STComponents.LINKED_ENTITY.get());
//                    if (entity.getStringUUID().equals(linkedUUID)) {
//                        cir.setReturnValue(true);
//                        cir.cancel();
//                    }
//                }
//            }
//        }
//    }
}
