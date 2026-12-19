package net.hecco.subterrous.mixin.bulwark;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.List;

import static net.hecco.subterrous.definition.item.BulwarkItem.START_BLOCKING;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Shadow @Nullable protected abstract Player getCameraPlayer();

    @Inject(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;guiWidth()I", ordinal = 2, shift = At.Shift.AFTER), locals = LocalCapture.CAPTURE_FAILHARD)
    private void subterrous$shieldBashIndicator(GuiGraphics guiGraphics, DeltaTracker deltaTracker, CallbackInfo ci, Options options, int i, float f, boolean flag, int j) {
        if (!flag && f >= 1.0F) {
            Player player = getCameraPlayer();
            if (player != null && player.isUsingItem()) {
                ItemStack stack = player.getUseItem();
                if (!stack.isEmpty() && stack.getItem() instanceof BulwarkItem) {

                    List<LivingEntity> targets = BulwarkItem.getBashTargets(player.level(), player, player.position());
                    if (!targets.isEmpty()) {
                        int k = guiGraphics.guiWidth() / 2 - 8;
                        int charged = stack.getUseDuration(player) - player.getUseItemRemainingTicks();
                        if (!player.getCooldowns().isOnCooldown(stack.getItem()) && charged > START_BLOCKING.getAsInt() - 4) {
                            guiGraphics.blitSprite(Subterrous.id("hud/crosshair_shield_bash_indicator"), k, j, 16, 16);
                        }
                    }
                }
            }
        }
    }
}
