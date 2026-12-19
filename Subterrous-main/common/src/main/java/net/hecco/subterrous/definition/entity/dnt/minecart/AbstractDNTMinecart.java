package net.hecco.subterrous.definition.entity.dnt.minecart;

import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.large_area_effect.RedriftCloud;
import net.hecco.subterrous.definition.util.STMinecartTypes;
import net.hecco.subterrous.registry.content.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.entity.vehicle.Minecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

import java.util.List;

import static net.hecco.subterrous.definition.entity.dnt.DntEntity.*;

public abstract class AbstractDNTMinecart extends AbstractMinecart {

    private static final EntityDataAccessor<Integer> DATA_FUSE_ID = SynchedEntityData.defineId(AbstractDNTMinecart.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_SPEW_TIME = SynchedEntityData.defineId(AbstractDNTMinecart.class, EntityDataSerializers.INT);

    public AbstractDNTMinecart(EntityType<? extends AbstractDNTMinecart> entityType, Level level) {
        super(entityType, level);
        this.setFuse(-999);
        this.setSpewTime(DEFAULT_SPEW);
    }

    public AbstractDNTMinecart(Level level, double x, double y, double z) {
        super(STEntities.DNT_MINECART.get(), level, x, y, z);
        this.setFuse(-999);
        this.setSpewTime(DEFAULT_SPEW);
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_FUSE_ID, DEFAULT_FUSE);
        builder.define(DATA_SPEW_TIME, DEFAULT_SPEW);
    }

    @Override
    public ItemStack getPickResult() {
        return STItems.DNT_MINECART.get().getDefaultInstance();
    }

    public void tick() {
        super.tick();
        Level level = this.level();

        if (getFuse() == -999 && this.horizontalCollision) {
            this.setFuse(20);
            playSound(STSounds.DNT_PRIMED
                    .get(), 1.0F, 1.0F);
        }

        if (getFuse() != -999) {
            int fuse = this.getFuse() - 1;
            int spew = this.getSpewTime() - 1;
            this.setFuse(fuse);

            if (fuse <= 0) {
                if (fuse == -1) {
                    playSound(STSounds.DNT_RELEASE_REDRIFT.get(), 1.0F, 1.2F);
                    level.gameEvent(GameEvent.ENTITY_ACTION, this.position(), GameEvent.Context.of(this));
                }
                this.setSpewTime(spew);

                boolean attemptCloudUp = spew % 10 == 0;
                if (attemptCloudUp) {
                    makeRedrift();
                }

                if (spew <= 0) {
                    this.gameEvent(GameEvent.ENTITY_DIE);
                    if (!level.isClientSide) {
                        for (int i = 0; i < 20; i++) {
                            double d0 = level.random.nextGaussian() * 0.02;
                            double d1 = level.random.nextGaussian() * 0.02;
                            double d2 = level.random.nextGaussian() * 0.02;

                            double x2 = level.random.nextIntBetweenInclusive(-5, 5) * 0.2;
                            double z2 = level.random.nextIntBetweenInclusive(-5, 5) * 0.2;
                            ((ServerLevel) level).sendParticles(ParticleTypes.POOF, this.getX() + x2, this.getY() + 0.5, this.getZ() + z2, 1, d0, d1, d2, 0.0);
                        }

                        // Comment out if we want to despawn the entire entity
                        Minecart minecart = new Minecart(level, this.position().x, this.position().y, this.position().z);
                        minecart.setPos(this.lerpTargetX(), this.lerpTargetY(), this.lerpTargetZ());
                        minecart.setXRot(this.lerpTargetXRot());
                        minecart.setYRot(this.lerpTargetYRot());
                        minecart.lerpTo(this.getX(), this.getY(), this.getZ(), this.getXRot(), this.getYRot(), 2);
                        minecart.setDeltaMovement(this.getDeltaMovement());
                        level.addFreshEntity(minecart);
                    }
                    this.discard();
                }
            }

            if (level.isClientSide) {
                double x1 = Mth.lerp(level.random.nextFloat(), -0.2, 0.2);
                double z1 = Mth.lerp(level.random.nextFloat(), -0.2, 0.2);

                boolean doSmoke = level.random.nextFloat() > 0.75F;
                boolean doSmog = (fuse <= 0) && level.random.nextFloat() > 0.2F;
                boolean flyingSmoke = (fuse <= 0) && !(this.getDeltaMovement().equals(Vec3.ZERO));

                level.addParticle(STParticles.REDSTONE_SPARK.get(), this.getX() + x1, this.getY() + 1, this.getZ() + z1, 0.0F, 0.2F, 0.0F);
                if (doSmoke) {
                    double x2 = level.random.nextIntBetweenInclusive(-5, 5) * 0.01;
                    double z2 = level.random.nextIntBetweenInclusive(-5, 5) * 0.01;
                    float ySpd = level.random.nextIntBetweenInclusive(1, 10) * 0.01F;
                    level.addParticle(STParticles.REDSTONE_GLEAM.get(), this.getX() + x2, this.getY() + 0.5, this.getZ() + z2, 0.0F, ySpd, 0.0F);
                }

                if (flyingSmoke) {
                    level.addParticle(STParticles.REDRIFT_CLOUD.get(), this.getX(), this.getY() + 0.5, this.getZ(), 0.0, 0.0, 0.0);
                }

                if (doSmog) {
                    double x2 = level.random.nextIntBetweenInclusive(-5, 5) * 0.01;
                    double z2 = level.random.nextIntBetweenInclusive(-5, 5) * 0.01;
                    float xSpd2 = level.random.nextIntBetweenInclusive(-10, 10) * 0.01F;
                    float ySpd2 = level.random.nextIntBetweenInclusive(0, 3) * 0.01F;
                    float zSpd2 = level.random.nextIntBetweenInclusive(-10, 10) * 0.01F;
                    level.addParticle(STParticles.REDRIFT_CLOUD.get(), this.getX() + x2, this.getY() + 0.5, this.getZ() + z2, xSpd2, ySpd2, zSpd2);
                }
            }
        }
    }

    @Override
    public void activateMinecart(int x, int y, int z, boolean powered) {
        if (powered && this.getFuse() == -999) {
            this.setFuse(DEFAULT_FUSE);
            playSound(STSounds.DNT_PRIMED.get(), 1.0F, 1.0F);
        }
    }

    public void handleEntityEvent(byte id) {
        if (id == 10 && this.getFuse() == -999) {
            this.setFuse(DEFAULT_FUSE);
            playSound(STSounds.DNT_PRIMED.get(), 1.0F, 1.0F);
        } else {
            super.handleEntityEvent(id);
        }

    }

    protected void makeRedrift() {
        List<LargeAreaEffectCloud> clouds = this.level().getEntitiesOfClass(LargeAreaEffectCloud.class, this.getBoundingBox());
        boolean canEmit = true;
        if (!clouds.isEmpty()) {
            for (LargeAreaEffectCloud checkCloud : clouds) {
                if (checkCloud.isRedrift()) canEmit = false;
            }
        }

        if (canEmit) {
            LargeAreaEffectCloud cloud = RedriftCloud.createAtPos(this.level(), getX(), getY(), getZ());
            cloud.setRadius(1F);
            cloud.setPresetVeloc(new Vec3(0.0, 0.0, 0.0));
            cloud.setWaitTime(4);
            cloud.setRadiusPerTick(cloud.getRadius() * 5 / (float)cloud.getDuration());
            cloud.setDuration(350);
            cloud.setParticleEndOffset(300);
            cloud.setParticle(STParticles.REDRIFT_CLOUD.get());
            cloud.setSecondaryParticle(STParticles.REDRIFT_FLECKS.get());
            cloud.addEffect(new MobEffectInstance(STEffects.RED_FEVER, EFFECT_TIME, 2));


            this.level().addFreshEntity(cloud);
        }
    }

    protected void addAdditionalSaveData(CompoundTag compound) {
        compound.putShort("fuse", (short)this.getFuse());
        compound.putShort("spew", (short)this.getSpewTime());
    }

    protected void readAdditionalSaveData(CompoundTag compound) {
        this.setFuse(compound.getShort("fuse"));

        if (compound.contains("spew", CompoundTag.TAG_SHORT)) this.setSpewTime(compound.getShort("spew"));
        else this.setSpewTime(DEFAULT_SPEW);
    }

    public void setSpewTime(int life) {
        this.entityData.set(DATA_SPEW_TIME, life);
    }
    public int getSpewTime() { return this.entityData.get(DATA_SPEW_TIME); }

    public void setFuse(int life) {
        this.entityData.set(DATA_FUSE_ID, life);
    }
    public int getFuse() { return this.entityData.get(DATA_FUSE_ID); }

    @Override
    public BlockState getDefaultDisplayBlockState() {
        return STBlocks.DNT.get().defaultBlockState();
    }

    protected Item getDntDropItem() {
        return STItems.DNT_MINECART.get();
    }

    @Override
    public Type getMinecartType() {
        return STMinecartTypes.DNT;
    }

    ///////////////////////////////

    public static <T extends AbstractDNTMinecart> T tryCreateDNT(Level level, double x, double y, double z) {
        try {
            return ReflectionUtils.createReflection("net.hecco.subterrous.entity.DNTMinecart", new Class<?>[]{Level.class, double.class, double.class, double.class}, level, x, y, z);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
