package net.hecco.subterrous.definition.client.particle;

import net.hecco.nexuslib.lib.util.NLParticleRenderTypes;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class BillowingEffectParticle extends TextureSheetParticle {

    private double targetX;
    private double targetZ;

    public BillowingEffectParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z);
        this.lifetime = 150 + clientWorld.random.nextIntBetweenInclusive(0, 100);
        this.age = clientWorld.random.nextIntBetweenInclusive(0, 20);
        this.quadSize = 0;
        this.hasPhysics = false;
        this.setSprite(spriteProvider.get(clientWorld.random));
        this.roll = (float) (Math.PI * ((double) clientWorld.random.nextIntBetweenInclusive(0, 1)));
        this.oRoll = roll;
        this.targetX = velocityX / Math.max(Math.abs(velocityX), Math.abs(velocityZ)) / 20;
        this.targetZ = velocityZ / Math.max(Math.abs(velocityX), Math.abs(velocityZ)) / 20;
        this.targetX = velocityX == 0 ? 0 : targetX;
        this.targetZ = velocityZ == 0 ? 0 : targetZ;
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
        this.quadSize = (float) ((-Math.cos(this.age * (2*Math.PI/this.lifetime))+1.5));
        this.alpha = (float) (0.5f * (-Math.cos(this.age * (2*Math.PI/this.lifetime))+1));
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
        return 15728880;
    }

    public static class Factory implements ParticleProvider<ColorParticleOption> {
        private final SpriteSet SPRITES;
        public Factory(SpriteSet spriteProvider) {
            this.SPRITES = spriteProvider;
        }

        @Override
        public Particle createParticle(ColorParticleOption type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            Particle particle = new BillowingEffectParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.SPRITES);
            particle.setColor(type.getRed(), type.getGreen(), type.getBlue());
            return particle;
        }
    }
}
