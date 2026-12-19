package net.hecco.subterrous.definition.client.particle;

import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.level.LightLayer;

public class GlimmerParticle extends TextureSheetParticle {
    protected final SpriteSet sprites;
    private int startDelay;
    protected GlimmerParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites) {
        super(level, x, y, z);
        this.xd = xSpeed;
        this.yd = ySpeed;
        this.zd = zSpeed;
        this.quadSize *= 0.6F;
        this.lifetime = 16 + this.random.nextInt(10);
        this.sprites = sprites;
        this.startDelay = this.random.nextInt(1, 8);
        this.setSpriteFromAge(sprites);
        if (!level.getBlockState(BlockPos.containing(x, y, z)).is(STBlocks.CITRINE_ROSE.get()) && level.getBrightness(LightLayer.BLOCK, BlockPos.containing(x, y, z)) < 5) {
            this.lifetime = 0;
        }
    }

    public void move(double x, double y, double z) {
        this.setBoundingBox(this.getBoundingBox().move(x, y, z));
        this.setLocationFromBoundingbox();
    }

    public void tick() {
        if (this.startDelay > 0) {
            this.startDelay--;
        } else {
            super.tick();
            this.setSpriteFromAge(this.sprites);
        }
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    protected int getLightColor(float partialTick) {
        return 15728880;
    }

    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new GlimmerParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.sprites);
        }
    }
}
