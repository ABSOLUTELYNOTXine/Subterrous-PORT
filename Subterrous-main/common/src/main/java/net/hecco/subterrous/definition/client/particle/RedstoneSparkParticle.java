package net.hecco.subterrous.definition.client.particle;

import net.hecco.nexuslib.lib.util.NLParticleRenderTypes;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.SimpleParticleType;
import org.jetbrains.annotations.Nullable;

public class RedstoneSparkParticle extends TextureSheetParticle {
    private final SpriteSet spriteProvider;

    public RedstoneSparkParticle(ClientLevel clientWorld, double x, double y, double z, SpriteSet spriteProvider) {
        super(clientWorld, x, y, z);
        this.spriteProvider = spriteProvider;
        this.setSpriteFromAge(spriteProvider);
        this.quadSize = 0.1F * (this.random.nextFloat() * 0.5F + 0.5F) * 1.5F;
        this.lifetime = 20 + clientWorld.random.nextIntBetweenInclusive(0, 30);
        this.age = level.random.nextBoolean() ? 0 : 1;
        this.xd = level.random.nextFloat() / 10 * (level.random.nextBoolean() ? 1 : -1);
        this.yd = 0.2f * level.random.nextFloat();
        this.zd = level.random.nextFloat() / 10 * (level.random.nextBoolean() ? 1 : -1);
        this.setSize(0.5F, 0.5F);
        this.gravity = 0.06F;
        this.hasPhysics = false;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
        }
        if (this.age < 2) {
            this.setSprite(spriteProvider.get(0, 3));
        }

        if (this.age == 3 && random.nextFloat() < 0.8) {
            this.remove();
        }

        this.quadSize *= 1 - ((float) this.age / (this.lifetime * 1.5f)) / 6;
        boolean onGround = false;
        BlockPos blockPos = BlockPos.containing(this.x, this.y, this.z);
        double d = this.level.getBlockState(blockPos).getCollisionShape(this.level, blockPos).max(Direction.Axis.Y, this.x - (double)blockPos.getX(), this.z - (double)blockPos.getZ()) + 0.5f;
        if (d > 0 && this.y < (double)blockPos.getY() + d) {
            onGround = true;
            if (this.yd > 0.025f) {
                this.yd = Math.abs(this.yd) * 0.5f < 0.01f ? 0 : Math.abs(this.yd) * 0.5f;
                this.xd = Math.abs(this.xd) * 0.4f < 0.01f ? 0 : this.xd * 0.4f;
                this.zd = Math.abs(this.zd) * 0.4f < 0.01f ? 0 : this.zd * 0.4f;
            } else {
                this.xd = 0;
                this.yd = 0;
                this.zd = 0;
            }
        }
        if (this.onGround) {
            this.zd = 0;
            this.yd = 0;
            this.xd = 0;
        }
        if (!onGround) {
            this.setSprite(spriteProvider.get(this.age % 2 + 1, 3));
            this.yd -= 0.03f;
        } else {
            this.setSprite(spriteProvider.get(4, 4));
        }
        this.move(this.xd, this.yd, this.zd);
    }

    @Override
    public ParticleRenderType getRenderType() {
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
            return new RedstoneSparkParticle(world, x, y, z, this.SPRITES);
        }
    }
}
