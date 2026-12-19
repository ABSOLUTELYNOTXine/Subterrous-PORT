package net.hecco.subterrous.mixin.misc;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.client.gui.screen.advancements.SubterrousAdvancementsBackground;
import net.minecraft.advancements.AdvancementNode;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.advancements.AdvancementTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AdvancementTab.class)
public abstract class AdvancementTabMixin {

    @Shadow private double scrollX;

    @Shadow private double scrollY;

    @Shadow private int minX;

    @Shadow private int maxX;

    @Shadow private int minY;

    @Shadow private int maxY;

    @Shadow @Final private AdvancementNode rootNode;

    @WrapOperation(method = "drawContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;blit(Lnet/minecraft/resources/ResourceLocation;IIFFIIII)V"))
    private void subterrous$overrideAdvancementsBackground(GuiGraphics instance, ResourceLocation atlasLocation, int x, int y, float uOffset, float vOffset, int width, int height, int textureWidth, int textureHeight, Operation<Void> original) {
        if (!this.rootNode.holder().id().equals(Subterrous.id("root"))) {
            original.call(instance, atlasLocation, x, y, uOffset, vOffset, width, height, textureWidth, textureHeight);
        }
    }

    @Inject(method = "drawContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/advancements/DisplayInfo;getBackground()Ljava/util/Optional;"))
    private void subterrous$renderCustomAdvancementsBackground(GuiGraphics guiGraphics, int x, int y, CallbackInfo ci) {
        if (this.rootNode.holder().id().equals(Subterrous.id("root"))) {
            int i = Mth.floor(this.scrollX);
            int j = Mth.floor(this.scrollY);
            SubterrousAdvancementsBackground.render(guiGraphics, i, j, minX, maxX, minY, maxY);
        }
    }
}