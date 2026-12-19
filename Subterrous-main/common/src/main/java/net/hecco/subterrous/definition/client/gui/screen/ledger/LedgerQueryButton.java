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

public class LedgerQueryButton extends Button {
    private static final ResourceLocation HIGH = Subterrous.id("ledger/query_highlighted");
    private static final ResourceLocation SPRITE = Subterrous.id("ledger/query");
    private static final ResourceLocation CANCEL_HIGH = Subterrous.id("ledger/cancel_highlighted");
    private static final ResourceLocation CANCEL = Subterrous.id("ledger/cancel");
    private final boolean playTurnSound;

    public LedgerQueryButton(int x, int y, OnPress onPress, boolean playTurnSound) {
        super(x, y, 14, 14, CommonComponents.EMPTY, onPress, DEFAULT_NARRATION);
        this.playTurnSound = playTurnSound;
    }

    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        ResourceLocation resourceLocation;
        if (LedgerScreen.hasShiftDown()) {
            resourceLocation = this.isHoveredOrFocused() ? CANCEL_HIGH : CANCEL;
        } else {
            resourceLocation = this.isHoveredOrFocused() ? HIGH : SPRITE;
        }

        guiGraphics.blitSprite(resourceLocation, this.getX(), this.getY(), 14, 14);
    }

    public void playDownSound(SoundManager handler) {
        if (this.playTurnSound && Minecraft.getInstance().level != null) {
            handler.play(SimpleSoundInstance.forUI(STSounds.LEDGER_BUTTON.get(), Mth.lerp(Minecraft.getInstance().level.random.nextFloat(), 0.8f, 1.2f)));
        }

    }
}
