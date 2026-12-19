package net.hecco.subterrous.definition.client.gui.screen.advancements;

import com.mojang.blaze3d.systems.RenderSystem;
import net.hecco.subterrous.Subterrous;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;

public class SubterrousAdvancementsBackground {

    public static ResourceLocation[][] TILES;

    private static final ResourceLocation STONE = ResourceLocation.withDefaultNamespace("textures/block/stone.png");
    private static final ResourceLocation DIAMOND = ResourceLocation.withDefaultNamespace("textures/block/diamond_ore.png");
    private static final ResourceLocation WOLFRAM = Subterrous.id("textures/block/wolfram_ore.png");
    private static final ResourceLocation IRON = ResourceLocation.withDefaultNamespace("textures/block/iron_ore.png");
    private static final ResourceLocation GOLD = ResourceLocation.withDefaultNamespace("textures/block/gold_ore.png");
    private static final ResourceLocation REDSTONE = ResourceLocation.withDefaultNamespace("textures/block/redstone_ore.png");
    private static final ResourceLocation LAPIS = ResourceLocation.withDefaultNamespace("textures/block/lapis_ore.png");

    private static final ResourceLocation DEEPSLATE = ResourceLocation.withDefaultNamespace("textures/block/deepslate.png");
    private static final ResourceLocation DEEPSLATE_DIAMOND = ResourceLocation.withDefaultNamespace("textures/block/deepslate_diamond_ore.png");
    private static final ResourceLocation DEEPSLATE_WOLFRAM = Subterrous.id("textures/block/deepslate_wolfram_ore.png");
    private static final ResourceLocation DEEPSLATE_IRON = ResourceLocation.withDefaultNamespace("textures/block/deepslate_iron_ore.png");
    private static final ResourceLocation DEEPSLATE_GOLD = ResourceLocation.withDefaultNamespace("textures/block/deepslate_gold_ore.png");
    private static final ResourceLocation DEEPSLATE_REDSTONE = ResourceLocation.withDefaultNamespace("textures/block/deepslate_redstone_ore.png");
    private static final ResourceLocation DEEPSLATE_LAPIS = ResourceLocation.withDefaultNamespace("textures/block/deepslate_lapis_ore.png");

    private static final ResourceLocation BEDROCK = ResourceLocation.withDefaultNamespace("textures/block/bedrock.png");

    public static void buildTileTable(int minX, int maxX, int minY, int maxY) {
        int width  = maxX - minX;
        int height = maxY - minY;

        RandomSource random = RandomSource.create(244684);

        int tilesX = Math.max(16, Math.ceilDiv(width, 16)) + 2;
        int tilesY = Math.ceilDiv(height, 16) + 2;
        ResourceLocation[][] tiles = new ResourceLocation[tilesX][tilesY];
        for (int x = 0; x < tiles.length; x++) {
            for (int y = 0; y < tiles[x].length; y++) {
                tiles[x][y] = pickMaterial(y, tilesY, random);
            }
        }
        int diamondMinDepth = (int) (tilesY/1.5f);
        int diamondMaxDepth = tilesY-1;
        for (int i = 0; i < 4; i++) {
            int randy = random.nextIntBetweenInclusive(diamondMinDepth, diamondMaxDepth);
            int randx = random.nextInt(0, tiles.length);
            if (tiles[randx][randy] == STONE) {
                tiles[randx][randy] = DIAMOND;
            } else if (tiles[randx][randy] == DEEPSLATE) {
                tiles[randx][randy] = DEEPSLATE_DIAMOND;
            }
        }
        int wolframMinDepth = (int) (tilesY/1.5f);
        int wolframMaxDepth = tilesY-1;
        for (int i = 0; i < 4; i++) {
            int randy = random.nextIntBetweenInclusive(wolframMinDepth, wolframMaxDepth);
            int randx = random.nextInt(0, tiles.length);
            if (tiles[randx][randy] == STONE) {
                tiles[randx][randy] = WOLFRAM;
            } else if (tiles[randx][randy] == DEEPSLATE) {
                tiles[randx][randy] = DEEPSLATE_WOLFRAM;
            }
        }
        int ironMinDepth = 1;
        int ironMaxDepth = (int) (tilesY/2f);
        for (int i = 0; i < 6; i++) {
            int randy = random.nextIntBetweenInclusive(ironMinDepth, ironMaxDepth);
            int randx = random.nextInt(0, tiles.length);
            if (tiles[randx][randy] == STONE) {
                tiles[randx][randy] = IRON;
            } else if (tiles[randx][randy] == DEEPSLATE) {
                tiles[randx][randy] = DEEPSLATE_IRON;
            }
        }
        int goldMinDepth = (int) (tilesY/7f);
        int goldMaxDepth = (int) (tilesY/2f);
        for (int i = 0; i < 6; i++) {
            int randy = random.nextIntBetweenInclusive(goldMinDepth, goldMaxDepth);
            int randx = random.nextInt(0, tiles.length);
            if (tiles[randx][randy] == STONE) {
                tiles[randx][randy] = GOLD;
            } else if (tiles[randx][randy] == DEEPSLATE) {
                tiles[randx][randy] = DEEPSLATE_GOLD;
            }
        }
        int redstoneMinDepth = (int) (tilesY/2f);
        int redstoneMaxDepth = (int) (tilesY/1.5f);
        for (int i = 0; i < 4; i++) {
            int randy = random.nextIntBetweenInclusive(redstoneMinDepth, redstoneMaxDepth);
            int randx = random.nextInt(0, tiles.length);
            if (tiles[randx][randy] == STONE) {
                tiles[randx][randy] = REDSTONE;
            } else if (tiles[randx][randy] == DEEPSLATE) {
                tiles[randx][randy] = DEEPSLATE_REDSTONE;
            }
        }
        int lapisMinDepth = (int) (tilesY/4f);
        int lapisMaxDepth = (int) (tilesY/2f);
        for (int i = 0; i < 1; i++) {
            int randy = random.nextIntBetweenInclusive(lapisMinDepth, lapisMaxDepth);
            int randx = random.nextInt(0, tiles.length);
            if (tiles[randx][randy] == STONE) {
                tiles[randx][randy] = LAPIS;
            } else if (tiles[randx][randy] == DEEPSLATE) {
                tiles[randx][randy] = DEEPSLATE_LAPIS;
            }
        }

        TILES = tiles;

    }

    private static ResourceLocation pickMaterial(int y, int tilesY, RandomSource random) {
        ResourceLocation tex = STONE;
        if (y == Math.round(tilesY /2.5f)-2 && random.nextFloat() < 0.25f) {
            tex = DEEPSLATE;
        }
        if (y == Math.round(tilesY /2.5f)-1 && random.nextFloat() < 0.5f) {
            tex = DEEPSLATE;
        }
        if (y == Math.round(tilesY /2.5f) && random.nextFloat() < 0.75f) {
            tex = DEEPSLATE;
        }
        if (y > Math.round(tilesY /2.5f)) {
            tex = DEEPSLATE;
        }

        if (y == tilesY -3 && random.nextFloat() < 0.5f) {
            tex = BEDROCK;
        }
        if (y == tilesY -2 && random.nextFloat() < 0.75f) {
            tex = BEDROCK;
        }
        if (y == tilesY -1) {
            tex = BEDROCK;
        }
        return tex;
    }

    public static void render(GuiGraphics guiGraphics, int scrollX, int scrollY, int minX, int maxX, int minY, int maxY) {
        int width  = maxX - minX;
        int height = maxY - minY;

//        RenderSystem.disableScissor();

        int tilesX = Math.max(16, Math.ceilDiv(width, 16)) + 2;
        int tilesY = Math.ceilDiv(height, 16) + 2;

        if (TILES == null || TILES.length != tilesX || TILES[0].length != tilesY) buildTileTable(minX, maxX, minY, maxY);

        int k = scrollX % 16;
        int l = scrollY % 16;

        for(int i1 = -1; i1 <= 14; ++i1) {
            for(int j1 = -1; j1 <= 7; ++j1) {
                guiGraphics.blit(STONE, k + 16 * i1, 12 + l + 16 * j1, 0.0F, 0.0F, 16, 16, 16, 16);
            }
        }

        for (int x = 0; x < TILES.length; x++) {
            for (int y = 0; y < TILES[x].length; y++) {
                float lerp = Mth.lerp(Math.clamp((y-5f) / TILES[x].length, 0, 1), 1, 0.2f);
                guiGraphics.setColor(lerp, lerp, lerp, 1f);
                int posY = minY + scrollY + (16 * (y-1));
                if (posY > height) continue;
                guiGraphics.blit(TILES[x][y], minX + (scrollX % 16) + (16 * (x-2)), posY, 0, 0, 16, 16, 16, 16);
            }
        }

        guiGraphics.setColor(1f, 1f, 1f, 1f);
    }
}
