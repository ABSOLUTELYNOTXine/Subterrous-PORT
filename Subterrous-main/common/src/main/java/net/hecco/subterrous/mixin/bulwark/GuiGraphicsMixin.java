package net.hecco.subterrous.mixin.bulwark;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {
    @Shadow public abstract void fill(RenderType renderType, int minX, int minY, int maxX, int maxY, int color);

    @Shadow @Final private Minecraft minecraft;

    @WrapOperation(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemCooldowns;getCooldownPercent(Lnet/minecraft/world/item/Item;F)F"))
    private float subterrous$removeBulwarkDefaultCooldownGraphics(ItemCooldowns instance, Item f1, float v, Operation<Float> original) {
        if (f1 instanceof BulwarkItem) {
            return 0;
        }
        return original.call(instance, f1, v);
    }
    @Inject(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemCooldowns;getCooldownPercent(Lnet/minecraft/world/item/Item;F)F"))
    private void subterrous$CustomBulwarkCooldownGraphics(Font font, ItemStack stack, int x, int y, String text, CallbackInfo ci) {
        if (stack.getItem() instanceof BulwarkItem) {
            float cooldownPercent = 1-(this.minecraft.player == null ? 0.0F : this.minecraft.player.getCooldowns().getCooldownPercent(stack.getItem(), this.minecraft.getTimer().getGameTimeDeltaPartialTick(true)));
            if (cooldownPercent < 1) {
                int l = (int) Math.clamp(cooldownPercent * 13 + 1, 1, 13);
                int j = x + 2;
                int k = y + 13 - (stack.isBarVisible() ? 2 : 0);
                this.fill(RenderType.guiOverlay(), j, k, j + 13, k + 2, -16777216);
                this.fill(RenderType.guiOverlay(), j, k, j + l, k + 1, 0xAAAAAA | -16777216);
            }
        }
    }
}
