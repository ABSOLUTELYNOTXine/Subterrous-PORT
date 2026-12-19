package net.hecco.subterrous.mixin.ledger;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.client.gui.screen.ledger.PlayerLedgerSlotHightlightAccessor;
import net.hecco.subterrous.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin <T extends AbstractContainerMenu> extends Screen implements MenuAccess<T> {
    @Shadow @Final protected T menu;

    protected AbstractContainerScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "renderSlot", at = @At("HEAD"))
    private void subterrous$renderLedgerContainerSlotHighlight(GuiGraphics guiGraphics, Slot slot, CallbackInfo ci) {
        if (Minecraft.getInstance().player != null && Minecraft.getInstance().player instanceof PlayerLedgerSlotHightlightAccessor data) {
            List<ItemStack> itemStacks = data.subterrous$getHighlightedStacks();
            if (itemStacks != null && !slot.isFake() && slot.hasItem() && slot.mayPickup(Minecraft.getInstance().player) && itemStacks.stream().anyMatch(stack -> ItemStack.isSameItemSameComponents(slot.getItem(), stack)) && !(slot.container instanceof Inventory)) {
                guiGraphics.pose().pushPose();
                RenderSystem.enableBlend();
                RenderSystem.blendFunc(GlStateManager.SourceFactor.DST_COLOR, GlStateManager.DestFactor.ZERO);

                float r;
                float g;
                float b;

                DyeColor color = Services.CONFIG.getEnumConfigValue("ledgerHighlightColor");
                if (color != null) {
                    int tint = color.getTextColor();
                    r = ((tint >> 16) & 0xFF) / 255f;
                    g = ((tint >> 8) & 0xFF) / 255f;
                    b = (tint & 0xFF) / 255f;
                } else {
                    r = 1;
                    g = 0;
                    b = 0;
                }

                float alpha = (Services.CONFIG.getIntConfigValue("ledgerHighlightColorOpacity"))/100f;
                double rate = 0;
                if (Services.CONFIG.getIntConfigValue("ledgerHighlightColorFlashRate") != 0) {
                    int i = Math.max((10-Services.CONFIG.getIntConfigValue("ledgerHighlightColorFlashRate")) * 200, 200);
                    rate = -Math.cos(Math.PI * 2 * ((double) (System.currentTimeMillis() % i) / i));
//                    alpha = (float) ((rate-1)*(Services.CONFIG.getIntConfigValue("ledgerHighlightColorOpacity")/200f))+1;

                    //\frac{\left(-\cos\left(x\right)-1\right)\left(\left(1-a\right)\cdot b\right)}{2}+1
                }

                r = (float) ((((rate-1) * (1-r) * alpha) * 0.5f) + 1);
                g = (float) ((((rate-1) * (1-g) * alpha) * 0.5f) + 1);
                b = (float) ((((rate-1) * (1-b) * alpha) * 0.5f) + 1);

                guiGraphics.setColor(r, g, b, 1.0f);

                guiGraphics.blitSprite(Subterrous.id("ledger/container_slot_highlight_generic"), slot.x - 1, slot.y - 1, 18, 18);
                RenderSystem.disableBlend();
                RenderSystem.defaultBlendFunc();
                guiGraphics.pose().popPose();
                guiGraphics.setColor(1, 1, 1, 1);
            }
        }
    }

    @Inject(method = "renderSlot", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(FFF)V", shift = At.Shift.AFTER))
    private void subterrous$renderLedgerContainerSlotBounce(GuiGraphics guiGraphics, Slot slot, CallbackInfo ci) {
        if (Services.CONFIG.getIntConfigValue("ledgerHighlightBounceRate") != 0 && Minecraft.getInstance().player != null && Minecraft.getInstance().player instanceof PlayerLedgerSlotHightlightAccessor data) {
            List<ItemStack> itemStacks = data.subterrous$getHighlightedStacks();
            if (itemStacks != null && !slot.isFake() && slot.hasItem() && slot.mayPickup(Minecraft.getInstance().player) && itemStacks.stream().anyMatch(stack -> ItemStack.isSameItemSameComponents(slot.getItem(), stack)) && !(slot.container instanceof Inventory)) {
                int rate = Math.max((10-Services.CONFIG.getIntConfigValue("ledgerHighlightBounceRate")) * 200, 200);
                float time = (float) ((System.currentTimeMillis() - slot.x - slot.x - slot.x - slot.x - slot.y - slot.y - slot.y - slot.y) % rate) / rate;
                guiGraphics.pose().translate(0, time * (time - 1) * 5, 0);
            }
        }
    }
}
