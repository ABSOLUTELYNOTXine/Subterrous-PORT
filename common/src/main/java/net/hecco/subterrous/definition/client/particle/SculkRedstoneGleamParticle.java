package net.hecco.subterrous.definition.client.particle;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

public class SculkRedstoneGleamParticle extends TextureSheetParticle {
    private final float rotationMultiplier;
    protected SculkRedstoneGleamParticle(ClientLevel clientWorld, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z, velocityX, velocityY, velocityZ);
        this.lifetime = 90 + clientWorld.random.nextIntBetweenInclusive(0, 30);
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
        this.quadSize *= 1 - ((float) this.age / this.lifetime) / 3;
        this.move(this.xd, this.yd, this.zd);
    }

    @Override
    public void render(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        float f = ((float)this.age * 2 + tickDelta) / ((float)this.lifetime + 1.0F);
        Vector3f vector3f = (Vec3.fromRGB24(2718331).toVector3f()).lerp(DustParticleOptions.REDSTONE_PARTICLE_COLOR, f);
        this.rCol = vector3f.x();
        this.gCol = vector3f.y();
        this.bCol = vector3f.z();
        super.render(vertexConsumer, camera, tickDelta);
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
            return new SculkRedstoneGleamParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.SPRITES);
        }
    }
}
