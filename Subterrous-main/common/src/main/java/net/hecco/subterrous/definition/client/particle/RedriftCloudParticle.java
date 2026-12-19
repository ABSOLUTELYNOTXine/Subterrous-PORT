package net.hecco.subterrous.definition.client.particle;

import net.hecco.nexuslib.lib.util.NLParticleRenderTypes;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LightLayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RedriftCloudParticle extends TextureSheetParticle {

    private final SpriteSet spriteProvider;
    private double targetX;
    private double targetZ;

    public RedriftCloudParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z);
        this.lifetime = 120 + clientWorld.random.nextIntBetweenInclusive(0, 100);
        this.age = clientWorld.random.nextIntBetweenInclusive(0, 20);
        this.quadSize = 0;
        this.hasPhysics = false;
        this.spriteProvider = spriteProvider;
        this.setSprite(spriteProvider.get(clientWorld.random));
        this.roll = (float) (Math.PI * ((double) clientWorld.random.nextIntBetweenInclusive(0, 1)));
        this.oRoll = roll;
        this.targetX = velocityX / Math.max(Math.abs(velocityX), Math.abs(velocityZ)) / 20;
        this.targetZ = velocityZ / Math.max(Math.abs(velocityX), Math.abs(velocityZ)) / 20;
        this.targetX = velocityX == 0 ? 0 : targetX;
        this.targetZ = velocityZ == 0 ? 0 : targetZ;
        this.rCol = 0.65f + (clientWorld.random.nextFloat()/3);
        this.gCol = rCol;
        this.bCol = rCol;
        this.yd = velocityY;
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
//        if (this.age % 2 == 0) {
//        this.setSprite(spriteProvider.get(age % 16, 16));
//        }
        this.alpha = 0;
//        this.quadSize = (1-((float) this.age /this.lifetime))*2.7f;
        this.quadSize = (float) ((-Math.cos(Math.clamp(this.age, 0, this.lifetime * 0.75) * (1.5*Math.PI/this.lifetime))+1.5));
        this.alpha = (float) Math.clamp(1.2f * (-Math.cos(this.age * (2*Math.PI/this.lifetime))+1), 0, 1);
//        this.alpha = Math.clamp(1-((float)this.age/this.lifetime), 0, 1) * Math.clamp(this.age/10, 0, 1);
        this.xd = Mth.lerp(0.2, this.xd, targetX);
        this.yd = Mth.lerp(0.05, this.yd, 0);
        this.zd = Mth.lerp(0.2, this.zd, targetZ);
        this.move(this.xd, this.yd, this.zd);
    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return NLParticleRenderTypes.PARTICLE_SHEET_CLOUD;
    }

    public int getLightColor(float tint) {
        return 15 << 20 | 4 << 4;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet SPRITES;
        public Factory(SpriteSet spriteProvider) {
            this.SPRITES = spriteProvider;
        }
        @Nullable
        @Override
        public Particle createParticle(SimpleParticleType parameters, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new RedriftCloudParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.SPRITES);
        }
    }
}
