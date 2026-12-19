package net.hecco.subterrous.definition.client.particle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.nexuslib.lib.util.NLMath;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

public class CitrineGlowParticle extends TextureSheetParticle {
    protected final SpriteSet sprites;

    public float oQuadSize;

    protected CitrineGlowParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites) {
        super(level, x, y, z);
        this.xd = 0;
        this.yd = 0;
        this.zd = 0;
        this.quadSize = 0;
        this.oQuadSize = this.quadSize;
        this.lifetime = 20 + this.random.nextInt(12);
        this.gravity = 0;
        this.sprites = sprites;
        this.setSpriteFromAge(sprites);
    }

    public void move(double x, double y, double z) {
        this.setBoundingBox(this.getBoundingBox().move(x, y, z));
        this.setLocationFromBoundingbox();
    }

    @Override
    public void render(VertexConsumer buffer, Camera renderInfo, float partialTicks) {
        super.render(buffer, renderInfo, partialTicks);
    }

    @Override
    public float getQuadSize(float scaleFactor) {
        return Mth.lerp(scaleFactor, this.oQuadSize, this.quadSize);
    }

    public void tick() {
        this.oRoll = roll;
        this.oQuadSize = quadSize;
        super.tick();
        this.roll += 0.1f;
        this.quadSize = (float) NLMath.berp((float) this.age /this.lifetime, 0, 0.1f, 5);
        this.alpha = (float) NLMath.berp((float) this.age /this.lifetime, 0, 0.8f, 20);
        this.setSpriteFromAge(this.sprites);
    }

    @Override
    protected int getLightColor(float partialTick) {
        return LightTexture.FULL_BRIGHT;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return STParticleRenderTypes.PARTICLE_SHEET_ADDITIVE;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new CitrineGlowParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.sprites);
        }
    }
}
