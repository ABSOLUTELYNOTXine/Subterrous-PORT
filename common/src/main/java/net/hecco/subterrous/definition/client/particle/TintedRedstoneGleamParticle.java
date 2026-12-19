package net.hecco.subterrous.definition.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class TintedRedstoneGleamParticle extends TextureSheetParticle {
    private final float rotationMultiplier;

    private static Vec3 getColor(double power) {
        float f = (float) (power / 15.0F);
        float g = f * 0.6F + (f > 0.0F ? 0.4F : 0.3F);
        float h = Mth.clamp(f * f * 0.7F - 0.5F, 0.0F, 1.0F);
        float j = Mth.clamp(f * f * 0.6F - 0.7F, 0.0F, 1.0F);
        return new Vec3(g, h, j);
    }
    public TintedRedstoneGleamParticle(ClientLevel clientWorld, double x, double y, double z, double power, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z);
        this.lifetime = 60 + clientWorld.random.nextIntBetweenInclusive(0, 20);
        this.xd = level.random.nextFloat() / 15 * (level.random.nextBoolean() ? 1 : -1);
        this.yd = 0.025f * level.random.nextFloat();
        this.zd = level.random.nextFloat() / 15 * (level.random.nextBoolean() ? 1 : -1);
        this.setSize(0.2F, 0.2F);
        this.quadSize = 0.1F * (this.random.nextFloat() * 0.5F + 0.5F) * 1.5f;
        this.hasPhysics = false;
//        this.rotationMultiplier = (this.random.nextFloat()/4) - 0.125f;
        this.rotationMultiplier = 0;
        this.setSprite(spriteProvider.get(level.random));
        this.rCol = (float) getColor(power).x;
        this.gCol = 0;
        this.bCol = 0;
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
        this.yd *= 0.97f;
        this.xd *= 0.85f;
        this.zd *= 0.85f;
        this.roll += this.rotationMultiplier;
        this.quadSize *= 1 - ((float) this.age / this.lifetime) / 2;
        this.rCol *= (1 - ((float) this.age / this.lifetime) / 4);
        this.move(this.xd, this.yd, this.zd);
    }

    @Override
    public ParticleRenderType getRenderType() {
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
            return new TintedRedstoneGleamParticle(world, x, y, z, power * 15, this.SPRITES);
        }
    }
}
