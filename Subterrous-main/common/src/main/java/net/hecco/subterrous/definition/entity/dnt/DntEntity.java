package net.hecco.subterrous.definition.entity.dnt;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.large_area_effect.RedriftCloud;
import net.hecco.subterrous.registry.content.*;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DntEntity extends Entity implements TraceableEntity {
    public static final int EFFECT_TIME = 4800;
    public static final int DEFAULT_SPEW = 200;
    public static final int DEFAULT_FUSE = 40;

    private static final EntityDataAccessor<Integer> DATA_FUSE_ID;
    private static final EntityDataAccessor<Integer> DATA_SPEW_TIME;
    private static final EntityDataAccessor<BlockState> DATA_BLOCK_STATE_ID;
    @Nullable
    private LivingEntity owner;
    public DntEntity(EntityType<? extends DntEntity> entityType, Level level) {
        super(entityType, level);
        this.blocksBuilding = true;
    }

    public DntEntity(Level level, double x, double y, double z, @Nullable LivingEntity owner) {
        this(STEntities.DNT.get(), level);
        this.setPos(x, y, z);
        double d0 = level.random.nextDouble() * (double)((float)Math.PI * 2F);
        this.setDeltaMovement(-Math.sin(d0) * 0.02, 0.2F, -Math.cos(d0) * 0.02);
        this.setFuse(DEFAULT_FUSE);
        this.setSpewTime(DEFAULT_SPEW);
        this.xo = x;
        this.yo = y;
        this.zo = z;
        this.owner = owner;
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_FUSE_ID, DEFAULT_FUSE);
        builder.define(DATA_SPEW_TIME, DEFAULT_SPEW);
        builder.define(DATA_BLOCK_STATE_ID, STBlocks.DNT.get().defaultBlockState());
    }

    protected Entity.MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    public boolean isPickable() {
        return !this.isRemoved();
    }

    protected double getDefaultGravity() {
        return 0.04;
    }

    public void tick() {
        this.handlePortal();
        this.applyGravity();
        this.move(MoverType.SELF, this.getDeltaMovement());
        this.setDeltaMovement(this.getDeltaMovement().scale(0.98));
        if (this.onGround()) {
            this.setDeltaMovement(this.getDeltaMovement().multiply(0.7, -0.5F, 0.7));
        }

        Level level = this.level();
        int fuse = this.getFuse() - 1;
        int spew = this.getSpewTime() - 1;
        this.setFuse(fuse);

        if (fuse <= 0) {
            if (fuse == 0) {
                playSound(STSounds.DNT_RELEASE_REDRIFT.get(), 1.0F, 1.2F);
                level.gameEvent(GameEvent.ENTITY_ACTION, this.position(), GameEvent.Context.of(this));
            }
            this.setSpewTime(spew);
            int interval = 6;
            if (this.getDeltaMovement().length() > 2) {
                interval = 3;
            }
            if (this.getDeltaMovement().length() > 5) {
                interval = 2;
            }
            boolean attemptCloudUp = spew % interval == 0;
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
                        ((ServerLevel)level).sendParticles(ParticleTypes.POOF, this.getX() + x2, this.getY() + 0.5, this.getZ() + z2, 1, d0, d1, d2, 0.0);
                    }
                }
                this.discard();
            }
        }

        this.updateInWaterStateAndDoFluidPushing();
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
            cloud.setDuration(370);
            cloud.setParticleEndOffset(300);
            cloud.setParticle(STParticles.REDRIFT_CLOUD.get());
            cloud.setSecondaryParticle(STParticles.REDRIFT_FLECKS.get());
            cloud.addEffect(new MobEffectInstance(STEffects.RED_FEVER, EFFECT_TIME, 2));

            if (this.getOwner() instanceof LivingEntity) cloud.setOwner(this.getOwner());

            this.level().addFreshEntity(cloud);
        }
    }

    protected void addAdditionalSaveData(CompoundTag compound) {
        compound.putShort("fuse", (short)this.getFuse());
        compound.putShort("spew", (short)this.getSpewTime());
        compound.put("block_state", NbtUtils.writeBlockState(this.getBlockState()));
    }

    protected void readAdditionalSaveData(CompoundTag compound) {
        this.setFuse(compound.getShort("fuse"));

        if (compound.contains("spew", CompoundTag.TAG_SHORT)) this.setSpewTime(compound.getShort("spew"));
        else this.setSpewTime(DEFAULT_SPEW);

        if (compound.contains("block_state", 10)) {
            this.setBlockState(NbtUtils.readBlockState(this.level().holderLookup(Registries.BLOCK), compound.getCompound("block_state")));
        }

    }

    @Nullable
    public LivingEntity getOwner() {
        return this.owner;
    }

    public void restoreFrom(Entity entity) {
        super.restoreFrom(entity);
        if (entity instanceof DntEntity primedtnt) {
            this.owner = primedtnt.owner;
        }

    }

    public void setSpewTime(int life) {
        this.entityData.set(DATA_SPEW_TIME, life);
    }
    public int getSpewTime() { return this.entityData.get(DATA_SPEW_TIME); }

    public void setFuse(int life) {
        this.entityData.set(DATA_FUSE_ID, life);
    }
    public int getFuse() { return this.entityData.get(DATA_FUSE_ID); }

    public void setBlockState(BlockState blockState) {
        this.entityData.set(DATA_BLOCK_STATE_ID, blockState);
    }

    public BlockState getBlockState() {
        return this.entityData.get(DATA_BLOCK_STATE_ID);
    }

    static {
        DATA_FUSE_ID = SynchedEntityData.defineId(DntEntity.class, EntityDataSerializers.INT);
        DATA_SPEW_TIME = SynchedEntityData.defineId(DntEntity.class, EntityDataSerializers.INT);
        DATA_BLOCK_STATE_ID = SynchedEntityData.defineId(DntEntity.class, EntityDataSerializers.BLOCK_STATE);
    }
}
