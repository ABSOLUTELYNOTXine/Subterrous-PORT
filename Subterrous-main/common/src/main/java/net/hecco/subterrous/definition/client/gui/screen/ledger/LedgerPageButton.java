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

public class LedgerPageButton extends Button {
    private static final ResourceLocation PAGE_FORWARD_HIGHLIGHTED_SPRITE = Subterrous.id("ledger/page_forward_highlighted");
    private static final ResourceLocation PAGE_FORWARD_SPRITE = Subterrous.id("ledger/page_forward");
    private static final ResourceLocation PAGE_BACKWARD_HIGHLIGHTED_SPRITE = Subterrous.id("ledger/page_backward_highlighted");
    private static final ResourceLocation PAGE_BACKWARD_SPRITE = Subterrous.id("ledger/page_backward");
    private final boolean isForward;
    private final boolean playTurnSound;

    public LedgerPageButton(int x, int y, boolean isForward, Button.OnPress onPress, boolean playTurnSound) {
        super(x, y, 13, 8, CommonComponents.EMPTY, onPress, DEFAULT_NARRATION);
        this.isForward = isForward;
        this.playTurnSound = playTurnSound;
    }

    public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        ResourceLocation resourceLocation;
        if (this.isForward) {
            resourceLocation = this.isHoveredOrFocused() ? PAGE_FORWARD_HIGHLIGHTED_SPRITE : PAGE_FORWARD_SPRITE;
        } else {
            resourceLocation = this.isHoveredOrFocused() ? PAGE_BACKWARD_HIGHLIGHTED_SPRITE : PAGE_BACKWARD_SPRITE;
        }

        guiGraphics.blitSprite(resourceLocation, this.getX(), this.getY(), 13, 8);
    }

    public void playDownSound(SoundManager handler) {
        if (this.playTurnSound && Minecraft.getInstance().level != null) {
            handler.play(SimpleSoundInstance.forUI(STSounds.LEDGER_PAGE_TURN.get(), Mth.lerp(Minecraft.getInstance().level.random.nextFloat(), 0.95f, 1.2f)));
        }

    }
}
