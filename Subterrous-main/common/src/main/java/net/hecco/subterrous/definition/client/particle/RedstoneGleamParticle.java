package net.hecco.subterrous.definition.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class RedstoneGleamParticle extends TextureSheetParticle {
    private final float rotationMultiplier;
    public RedstoneGleamParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z, velocityX, velocityY, velocityZ);
        this.lifetime = 60 + clientWorld.random.nextIntBetweenInclusive(0, 20);
        this.xd = velocityX;
        this.yd = velocityY;
        this.zd = velocityZ;
        this.setSize(0.2F, 0.2F);
        this.quadSize = 0.1F * (this.random.nextFloat() * 0.5F + 0.5F) * 1.5f;
        this.hasPhysics = false;
//        this.rotationMultiplier = (this.random.nextFloat()/4) - 0.125f;
        this.rotationMultiplier = 0;
        this.setSprite(spriteProvider.get(level.random));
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
        this.gCol *= (1 - ((float) this.age / this.lifetime) / 4);
        this.bCol *= (1 - ((float) this.age / this.lifetime) / 4);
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
        public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new RedstoneGleamParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.SPRITES);
        }
    }
}
