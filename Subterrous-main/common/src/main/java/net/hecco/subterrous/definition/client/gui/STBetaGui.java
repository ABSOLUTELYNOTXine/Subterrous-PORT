package net.hecco.subterrous.definition.client.gui;

import net.hecco.subterrous.platform.Services;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.util.FastColor;

public class STBetaGui {
    public static void render(Minecraft minecraft, Font font, GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        if (!Services.PLATFORM.isDevelopmentEnvironment()) {
            String uuid = "[" + Minecraft.getInstance().getUser().getProfileId() + "]";

            int xpadding = 90;
            int ypadding = 52;
            int fntW = font.width(uuid);
            int fntH = font.lineHeight;
            int width = minecraft.getWindow().getGuiScaledWidth() / (fntW + xpadding);
            int height = minecraft.getWindow().getGuiScaledHeight() / (fntH + ypadding);
            int color = FastColor.ARGB32.color(26, 0x444444);

            float x;
            float y;

            guiGraphics.pose().pushPose();
//        font.drawInBatch(uuid, 20, 20, color, false, guiGraphics.pose().last().pose(), guiGraphics.bufferSource(), Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT, font.isBidirectional());
//        font.drawInBatch(uuid, (width - fntW) /2f, 40, color, false, guiGraphics.pose().last().pose(), guiGraphics.bufferSource(), Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT, font.isBidirectional());
//        font.drawInBatch(uuid, width - fntW - 20, 20, color, false, guiGraphics.pose().last().pose(), guiGraphics.bufferSource(), Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT, font.isBidirectional());

            for (int i = 0; i < width * 3.5; i++) {
                for (int j = 0; j < height + 1; j++) {
                    x = 2 + ((fntW + xpadding) * i) - ((fntW + xpadding) * j * 0.5f);
                    y = 2 + ((fntH + ypadding) * j);
                    font.drawInBatch(uuid, x, y, color, false, guiGraphics.pose().last().pose(), guiGraphics.bufferSource(), Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT, font.isBidirectional());
                }
            }
            guiGraphics.pose().popPose();
            //guiGraphics.pose().pushPose();
            //guiGraphics.pose().scale(2, 2, 2);
            //guiGraphics.drawString(font, "Activate Subterrous", (guiGraphics.guiWidth()/2) - 108, (guiGraphics.guiHeight()/2) - 18, FastColor.ARGB32.color(150, 0xFFFFFF), false);
            //guiGraphics.pose().scale(0.5f, 0.5f, 0f);
            //guiGraphics.drawString(font, "Go to Modrinth to activate Subterrous.", (guiGraphics.guiWidth()/2) - 27, (guiGraphics.guiHeight()/2) + 64, FastColor.ARGB32.color(150, 0xFFFFFF), false);
            //guiGraphics.pose().popPose();
        }
    }
}
