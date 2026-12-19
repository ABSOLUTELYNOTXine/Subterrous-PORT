package net.hecco.subterrous.mixin.redrift;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STEffects;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Shadow protected abstract void renderTextureOverlay(GuiGraphics guiGraphics, ResourceLocation shaderLocation, float alpha);
    @Shadow @Final private Minecraft minecraft;

    @Inject(method = "renderCameraOverlays", at = @At("HEAD"))
    private void subterrous$addVignettes(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (Minecraft.getInstance().cameraEntity instanceof LivingEntity entity) {
            if (entity.hasEffect(STEffects.RED_FEVER)) {
                long ticks = (int)(((Minecraft.getInstance().level.getGameTime() * 0.75) % 32) + 1);
                float eased = entity.getEffect(STEffects.RED_FEVER).getBlendFactor(entity, deltaTracker.getGameTimeDeltaTicks());
                this.renderTextureOverlay(guiGraphics, Subterrous.id("textures/misc/redrift_overlay/redrift_overlay" + String.format("%03d", ticks) + ".png"), 1.0F - (1.0F - eased) * (1.0F - eased) * 0.8f);
            }
        }
    }

    @Inject(method = "renderCameraOverlays", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getInventory()Lnet/minecraft/world/entity/player/Inventory;", shift = At.Shift.AFTER))
    private void subterrous$addCameraOverlays(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        ItemStack itemstack = Minecraft.getInstance().player.getInventory().getArmor(3);
        if (itemstack.is(STBlocks.MIASMER_HEAD.get().asItem())) {
            renderTextureOverlay(guiGraphics, ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/misc/miasmer_head_blur.png"), 1.0F);
        }
    }

    @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
    private void subterrous$removePortalOverlay(GuiGraphics guiGraphics, float alpha, CallbackInfo ci) {
        if (this.minecraft.player.hasEffect(STEffects.RED_FEVER)) ci.cancel();
    }

    @Inject(method = "renderHeart", at = @At("TAIL"))
    private void subterrous$redFeverHeartOverlay(GuiGraphics guiGraphics, Gui.HeartType heartType, int x, int y, boolean hardcore, boolean halfHeart, boolean blinking, CallbackInfo ci) {
        if (Minecraft.getInstance().player.hasEffect(STEffects.RED_FEVER)) {
            RenderSystem.enableBlend();
            ResourceLocation sprite;
            if (heartType == Gui.HeartType.CONTAINER) {
                if (halfHeart) {
                    sprite = Subterrous.id("hud/heart/red_fever_blinking");
                } else {
                    sprite = Subterrous.id("hud/heart/red_fever_container");
                }
            } else {
                sprite = Subterrous.id("hud/heart/red_fever");
            }
            guiGraphics.blitSprite(sprite, x, y, 9, 9);
            RenderSystem.disableBlend();
        }
    }
}