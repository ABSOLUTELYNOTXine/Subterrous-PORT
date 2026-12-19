package net.hecco.subterrous.definition.client.particle;

import net.hecco.nexuslib.lib.util.NLParticleRenderTypes;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RedriftFlecksParticle extends TextureSheetParticle {

    private float xRandCount = 0;
    private float yRandCount = 0;
    private float zRandCount = 0;

    public RedriftFlecksParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z, velocityX, velocityY, velocityZ);
        this.lifetime = 100 + clientWorld.random.nextIntBetweenInclusive(0, 100);
        this.age = clientWorld.random.nextIntBetweenInclusive(0, 20);
        this.quadSize = 1/16f;
        this.alpha = 1;
        this.hasPhysics = false;
        this.roll = (float) (2*Math.PI * ((double) clientWorld.random.nextIntBetweenInclusive(0, 3) /4));
        this.oRoll = roll;
        this.setSprite(spriteProvider.get(clientWorld.random));
        this.targetX = velocityX / Math.max(Math.abs(velocityX), Math.abs(velocityZ)) / 20;
        this.targetZ = velocityZ / Math.max(Math.abs(velocityX), Math.abs(velocityZ)) / 20;
        this.targetX = velocityX == 0 ? 0 : targetX;
        this.targetZ = velocityZ == 0 ? 0 : targetZ;
        this.yd = velocityY;
        this.alpha = 0;
    }

    private double targetX;
    private double targetZ;

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.oRoll = this.roll;
        if (this.age++ >= this.lifetime) {
            this.remove();
        }
        float i = Math.clamp((random.nextFloat()/2)+0.75f, 0, 1);
        this.rCol = i;
        this.alpha =  Mth.lerp(Math.clamp(age, 0, 20)/20f, 0, 1) - Mth.lerp((float) this.age /this.lifetime, 0, 1);
        this.gCol = i/2;
        this.bCol = i/2;
//        this.rCol = Math.clamp(1-((float)this.age/this.lifetime), 0, 1) * Math.clamp(this.age/10, 0, 1);
//        this.gCol = Math.clamp(1-((float)this.age/this.lifetime), 0, 1) * Math.clamp(this.age/10, 0, 1);
        float xRand = (random.nextFloat() - 0.5f) / 32;
        this.xd = Mth.lerp(0.2, this.xd, targetX) + xRand;
        xRandCount += xRand;
        float yRand = (random.nextFloat() - 0.5f) / 32;
        this.yd = Mth.lerp(0.05, this.yd, 0) + yRand;
        yRandCount += yRand;
        float zRand = (random.nextFloat() - 0.5f) / 32;
        this.zd = Mth.lerp(0.2, this.zd, targetZ) + zRand;
        zRandCount += zRand;
        if (xRandCount > 0.5 || yRandCount > 0.5 || zRandCount > 0.5) {
            this.age += 16;
        }
        this.move(this.xd, this.yd, this.zd);
        this.x -= xRand;
        this.y -= yRand;
        this.z -= zRand;
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return NLParticleRenderTypes.PARTICLE_SHEET_CLOUD;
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
            return new RedriftFlecksParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.SPRITES);
        }
    }
}
