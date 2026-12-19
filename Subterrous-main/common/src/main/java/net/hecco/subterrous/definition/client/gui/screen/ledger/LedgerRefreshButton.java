package net.hecco.subterrous.definition.client.gui.screen.ledger;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class LedgerRefreshButton extends Button {
    private static final ResourceLocation PAGE_FORWARD_HIGHLIGHTED_SPRITE = Subterrous.id("ledger/refresh_highlighted");
    private static final ResourceLocation SPRITE = Subterrous.id("ledger/refresh");
    private final boolean playTurnSound;

    public LedgerRefreshButton(int x, int y, OnPress onPress, boolean playTurnSound) {
        super(x, y, 13, 8, CommonComponents.EMPTY, onPress, DEFAULT_NARRATION);
        this.playTurnSound = playTurnSound;
    }

    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        ResourceLocation resourceLocation;
        resourceLocation = this.isHoveredOrFocused() ? PAGE_FORWARD_HIGHLIGHTED_SPRITE : SPRITE;

        guiGraphics.blitSprite(resourceLocation, this.getX(), this.getY(), 10, 10);
    }

    public void playDownSound(SoundManager handler) {
        if (this.playTurnSound && Minecraft.getInstance().level != null) {
            handler.play(SimpleSoundInstance.forUI(STSounds.LEDGER_BUTTON.get(), Mth.lerp(Minecraft.getInstance().level.random.nextFloat(), 0.8f, 1.2f)));
        }

    }
}
