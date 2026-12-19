package net.hecco.subterrous.definition.item;

import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class CladdingOverlayModel implements BakedModel {

    private final BakedModel original;
    private final TextureAtlasSprite sprite;

    public CladdingOverlayModel(BakedModel original, TextureAtlasSprite sprite) {
        this.original = original;
        this.sprite = sprite;
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand) {
        List<BakedQuad> quads = original.getQuads(state, side, rand);
        if (quads.isEmpty()) return quads;

        List<BakedQuad> newQuads = new ArrayList<>(quads.size());
        for (BakedQuad quad : quads) {
            int[] vertices = quad.getVertices().clone();
            for (int i = 0; i < 4; i++) {
                int j = i * 8 + 4;
                float u = Float.intBitsToFloat(vertices[j]);
                float v = Float.intBitsToFloat(vertices[j + 1]);
                float newU = u - (quad.getSprite().getU1() - quad.getSprite().getU0()) * ((float) quad.getSprite().getX() /16 - (float) sprite.getX() /16);
                float newV = v - (quad.getSprite().getV1() - quad.getSprite().getV0()) * ((float) quad.getSprite().getY() /16 - (float) sprite.getY() /16);
                vertices[j] = Float.floatToRawIntBits(newU);
                vertices[j + 1] = Float.floatToRawIntBits(newV);
            }
            newQuads.add(new BakedQuad(vertices, quad.getTintIndex(), quad.getDirection(), sprite, quad.isShade()));
        }
        return newQuads;
    }

    @Override
    public boolean useAmbientOcclusion() {
        return original.useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return original.isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return original.usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return original.isCustomRenderer();
    }

    @Override
    public TextureAtlasSprite getParticleIcon() {
        return sprite;
    }

    @Override
    public ItemOverrides getOverrides() {
        return original.getOverrides();
    }

    @Override
    public ItemTransforms getTransforms() {
        return original.getTransforms();
    }

}