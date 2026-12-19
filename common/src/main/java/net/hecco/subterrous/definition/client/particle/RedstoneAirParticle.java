package net.hecco.subterrous.definition.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RedstoneAirParticle extends TextureSheetParticle {
    private final float rotationMultiplier;
    private final float scaleFactor;
    private static Vec3 getColor(double power) {
        float f = (float) (power / 15.0F);
        float g = f * 0.6F + (f > 0.0F ? 0.4F : 0.3F);
        float h = Mth.clamp(f * f * 0.7F - 0.5F, 0.0F, 1.0F);
        float j = Mth.clamp(f * f * 0.6F - 0.7F, 0.0F, 1.0F);
        return new Vec3(g, h, j);
    }
    public RedstoneAirParticle(ClientLevel clientWorld, double x, double y, double z, double power, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z);
        this.lifetime = 80 + clientWorld.random.nextIntBetweenInclusive(0, 80);
        this.xd = 0;
        this.yd = 0.04f *(power >= 0 ? 1 : clientWorld.random.nextBoolean() ? 1 : -1);
        this.zd = 0;
        this.setSize(0.2F, 0.2F);
        this.quadSize = 0f;
        this.alpha = 0.5f;
        this.hasPhysics = false;
        this.rotationMultiplier = (this.random.nextFloat()/8) - 0.0625f;
        this.setSprite(spriteProvider.get(level.random));
        this.rCol = (float) getColor(Math.abs(power)).x;
        this.gCol = 0;
        this.bCol = 0;
        this.scaleFactor = 192 + random.nextIntBetweenInclusive(0, 128);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.oRoll = this.roll;
        if (this.age++ >= this.lifetime) {
            this.remove();
        }
        this.rCol = Math.clamp(rCol * 1.002f, 0, 1);
        this.setPos(this.x + (0.04 * this.age / this.lifetime) * Math.cos((double) this.age / this.lifetime * Math.PI * 8), this.y, this.z + (0.04 * this.age / this.lifetime) * Math.sin((double) this.age / this.lifetime * Math.PI * 8));
        this.roll += this.rotationMultiplier;
        this.quadSize = Math.max((float) -((this.age * this.age) - this.lifetime * this.age) / (this.lifetime * scaleFactor), 0);
        this.move(this.xd, this.yd, this.zd);
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    public int getLightColor(float tint) {
        return 15728880;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet SPRITES;
        public Factory(SpriteSet spriteProvider) {
            this.SPRITES = spriteProvider;
        }
        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double power, double i, double j) {
            return new RedstoneAirParticle(world, x, y, z, (power-0.001f) * 15, this.SPRITES);
        }
    }
}
