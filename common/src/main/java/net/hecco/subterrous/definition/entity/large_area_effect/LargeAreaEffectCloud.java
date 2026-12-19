package net.hecco.subterrous.definition.entity.large_area_effect;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.dnt.DntEntity;
import net.hecco.subterrous.registry.content.STEffects;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.RegistryOps;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;

import java.util.*;
import java.util.stream.Stream;

public class LargeAreaEffectCloud extends Entity implements TraceableEntity {
    private static final int TIME_BETWEEN_APPLICATIONS = 5;
    private static final float MAX_RADIUS = 32.0F;
    private static final float MINIMAL_RADIUS = 0.5F;
    private static final float DEFAULT_RADIUS = 3.0F;
    public static final float DEFAULT_WIDTH = 6.0F;
    public static final float HEIGHT = 0.5F;
    private PotionContents potionContents;
    private final Map<Entity, Integer> victims;
    private int duration;
    private int waitTime;
    private int reapplicationDelay;
    private int durationOnUse;
    private float radiusPerTick;
    @Nullable private LivingEntity owner;
    @Nullable private UUID ownerUUID;

    private static final EntityDataAccessor<Float> DATA_RADIUS = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> DATA_WAITING = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_APPLICATIONS_LEFT = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Vector3f> DATA_PRESET_VELOC = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.VECTOR3);
    private static final EntityDataAccessor<Integer> DATA_PARTICLE_END_OFFSET = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<ParticleOptions> DATA_PARTICLE = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.PARTICLE);
    private static final EntityDataAccessor<ParticleOptions> DATA_SECONDARY_PARTICLE = SynchedEntityData.defineId(LargeAreaEffectCloud.class, EntityDataSerializers.PARTICLE);

    public LargeAreaEffectCloud(EntityType<? extends LargeAreaEffectCloud> entityType, Level level) {
        super(entityType, level);
        this.potionContents = PotionContents.EMPTY;
        this.victims = Maps.newHashMap();
        this.duration = 600;
        this.waitTime = 20;
        this.reapplicationDelay = 20;
        this.noPhysics = true;
    }

    // THANK YOU REGISTRY THANK YOU REGISTRY THANK YOU REGISTRY - Artyrian (losing his mind)
    public static LargeAreaEffectCloud createAtPos(Level level, double x, double y, double z) {
        LargeAreaEffectCloud cloud = new LargeAreaEffectCloud(STEntities.LARGE_EFFECT_CLOUD.get(), level);
        cloud.setPos(x, y, z);
        return cloud;
    }

    public void addEffect(MobEffectInstance effectInstance) {
        this.setPotionContents(this.potionContents.withEffectAdded(effectInstance));
    }

    public ParticleOptions getParticle() {
        return this.getEntityData().get(DATA_PARTICLE);
    }
    public void setParticle(ParticleOptions particleOption) {
        this.getEntityData().set(DATA_PARTICLE, particleOption);
    }

    public void setPresetVeloc(Vec3 veloc) {
        this.getEntityData().set(DATA_PRESET_VELOC, veloc.toVector3f());
    }
    public Vec3 getPresetVeloc() { return new Vec3(this.getEntityData().get(DATA_PRESET_VELOC)); }

    protected void setApplications(int apps) { this.getEntityData().set(DATA_APPLICATIONS_LEFT, apps); }
    public int getApplications() { return this.getEntityData().get(DATA_APPLICATIONS_LEFT); }
    private int removeOneApplication() {
        int setter = this.getEntityData().get(DATA_APPLICATIONS_LEFT) - 1;
        this.getEntityData().set(DATA_APPLICATIONS_LEFT, setter);
        return setter;
    }

    protected void setWaiting(boolean waiting) { this.getEntityData().set(DATA_WAITING, waiting); }
    public boolean isWaiting() { return this.getEntityData().get(DATA_WAITING); }

    public int getDuration() {
        return this.duration;
    }
    public void setDuration(int duration) {
        this.duration = duration;
    }

    public float getRadiusPerTick() {
        return this.radiusPerTick;
    }
    public void setRadiusPerTick(float radiusPerTick) {
        this.radiusPerTick = radiusPerTick;
    }

    public int getParticleEndOffset() {
        return this.getEntityData().get(DATA_PARTICLE_END_OFFSET);
    }
    public void setParticleEndOffset(int particleEndOffset) {
        this.getEntityData().set(DATA_PARTICLE_END_OFFSET, particleEndOffset);
    }

    public int getDurationOnUse() {
        return this.durationOnUse;
    }
    public void setDurationOnUse(int durationOnUse) {
        this.durationOnUse = durationOnUse;
    }

    public int getWaitTime() {
        return this.waitTime;
    }
    public void setWaitTime(int waitTime) {
        this.waitTime = waitTime;
    }

    public void setOwner(@Nullable LivingEntity owner) {
        this.owner = owner;
        this.ownerUUID = owner == null ? null : owner.getUUID();
    }

    public boolean isRedrift() {
        for (MobEffectInstance pot : this.potionContents.getAllEffects()) {
            if (pot.is(STEffects.RED_FEVER) && pot.getDuration() >= DntEntity.EFFECT_TIME) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public LivingEntity getOwner() {
        if (this.owner == null && this.ownerUUID != null && this.level() instanceof ServerLevel) {
            Entity entity = ((ServerLevel)this.level()).getEntity(this.ownerUUID);
            if (entity instanceof LivingEntity) {
                this.owner = (LivingEntity)entity;
            }
        }
        return this.owner;
    }

    public ParticleOptions getSecondaryParticle() {
        return this.getEntityData().get(DATA_SECONDARY_PARTICLE);
    }
    public void setSecondaryParticle(ParticleOptions particleOption) {this.getEntityData().set(DATA_SECONDARY_PARTICLE, particleOption);}

    public float getRadius() {
        return this.getEntityData().get(DATA_RADIUS);
    }
    public void setRadius(float radius) {
        if (!this.level().isClientSide) this.getEntityData().set(DATA_RADIUS, Mth.clamp(radius, 0.0F, MAX_RADIUS));
    }

    public void refreshDimensions() {
        double d0 = this.getX();
        double d1 = this.getY();
        double d2 = this.getZ();
        super.refreshDimensions();
        this.setPos(d0, d1, d2);
    }

    public void setPotionContents(PotionContents potionContents) {
        this.potionContents = potionContents;
        this.updateColor();
    }

    private void updateColor() {
        ParticleOptions particleoptions1 = this.entityData.get(DATA_PARTICLE);
        ParticleOptions particleoptions2 = this.entityData.get(DATA_SECONDARY_PARTICLE);
        int col = this.potionContents.equals(PotionContents.EMPTY) ? 0 : this.potionContents.getColor();

        if (particleoptions1 instanceof ColorParticleOption colorparticleoption) {
            this.entityData.set(DATA_PARTICLE, ColorParticleOption.create(colorparticleoption.getType(), FastColor.ARGB32.opaque(col)));
        }

        if (particleoptions2 instanceof ColorParticleOption colorparticleoption) {
            this.entityData.set(DATA_SECONDARY_PARTICLE, ColorParticleOption.create(colorparticleoption.getType(), FastColor.ARGB32.opaque(col)));
        }
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_RADIUS, DEFAULT_RADIUS);
        builder.define(DATA_WAITING, false);
        builder.define(DATA_APPLICATIONS_LEFT, 10);
        builder.define(DATA_PRESET_VELOC, new Vec3(0.0, 0.0, 0.0).toVector3f());
        builder.define(DATA_PARTICLE_END_OFFSET, 350);
        builder.define(DATA_PARTICLE, ColorParticleOption.create(STParticles.BILLOWING_EFFECT.get(), -1));
        builder.define(DATA_SECONDARY_PARTICLE, ColorParticleOption.create(ParticleTypes.ENTITY_EFFECT, -1));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
        RegistryOps<Tag> registryops = this.registryAccess().createSerializationContext(NbtOps.INSTANCE);

        compound.putInt("Age", this.tickCount);
        compound.putInt("Duration", this.duration);
        compound.putInt("WaitTime", this.waitTime);
        compound.putInt("ReapplicationDelay", this.reapplicationDelay);
        compound.putInt("ApplicationsLeft", this.getApplications());
        compound.putInt("DurationOnUse", this.durationOnUse);
        compound.putFloat("RadiusPerTick", this.radiusPerTick);
        compound.putFloat("Radius", this.getRadius());
        compound.putInt("ParticleEndOffset", this.getParticleEndOffset());

        Vec3 veloc = this.getPresetVeloc();
        compound.putDouble("VelocX", veloc.x);
        compound.putDouble("VelocY", veloc.y);
        compound.putDouble("VelocZ", veloc.z);

        if (this.ownerUUID != null) {
            compound.putUUID("Owner", this.ownerUUID);
        }

        if (!this.potionContents.equals(PotionContents.EMPTY)) {
            Tag tag = PotionContents.CODEC.encodeStart(registryops, this.potionContents).getOrThrow();
            compound.put("potion_contents", tag);
        }

        compound.put("Particle", ParticleTypes.CODEC.encodeStart(registryops, this.getParticle()).getOrThrow());
        compound.put("SecondaryParticle", ParticleTypes.CODEC.encodeStart(registryops, this.getSecondaryParticle()).getOrThrow());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
        RegistryOps<Tag> registryops = this.registryAccess().createSerializationContext(NbtOps.INSTANCE);

        this.tickCount = compound.getInt("Age");
        this.duration = compound.getInt("Duration");
        this.waitTime = compound.getInt("WaitTime");
        this.reapplicationDelay = compound.getInt("ReapplicationDelay");
        this.setApplications(compound.getInt("ApplicationsLeft"));
        this.durationOnUse = compound.getInt("DurationOnUse");
        this.radiusPerTick = compound.getFloat("RadiusPerTick");
        this.setParticleEndOffset(compound.getInt("ParticleEndOffset"));
        this.setRadius(compound.getFloat("Radius"));
        if (compound.hasUUID("Owner")) {
            this.ownerUUID = compound.getUUID("Owner");
        }

        Vec3 vecset = new Vec3(compound.getDouble("VelocX"), compound.getDouble("VelocY"), compound.getDouble("VelocZ"));
        this.setPresetVeloc(vecset);

        if (compound.contains("Particle", 10)) {
            ParticleTypes.CODEC.parse(registryops, compound.get("Particle")).resultOrPartial((stringy) -> {
                Subterrous.LOGGER.warn("Failed to parse large AOE cloud primary particle options: '{}'", stringy);
            }).ifPresent(this::setParticle);
        }
        if (compound.contains("SecondaryParticle", 10)) {
            ParticleTypes.CODEC.parse(registryops, compound.get("SecondaryParticle")).resultOrPartial((stringy) ->
                    Subterrous.LOGGER.warn("Failed to parse large AOE cloud secondary particle options: '{}'", stringy)
            ).ifPresent(this::setSecondaryParticle);
        }

        if (compound.contains("potion_contents")) {
            PotionContents.CODEC.parse(registryops, compound.get("potion_contents")).resultOrPartial((stringy) -> {
                Subterrous.LOGGER.warn("Failed to parse large AOE cloud content options potions: '{}'", stringy);
            }).ifPresent(this::setPotionContents);
        }

    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (DATA_RADIUS.equals(key)) this.refreshDimensions();
        super.onSyncedDataUpdated(key);
    }

    public void tick() {
        super.tick();

        Vec3 velo = getPresetVeloc();
        if (this.tickCount % 5 == 0 && !velo.equals(Vec3.ZERO)) {
            AABB bb = this.getBoundingBox();
            List<BlockPos> corners = List.of(
                    BlockPos.containing(bb.minX, bb.minY, bb.minZ),
                    BlockPos.containing(bb.maxX, bb.minY, bb.minZ),
                    BlockPos.containing(bb.minX, bb.maxY, bb.minZ),
                    BlockPos.containing(bb.maxX, bb.maxY, bb.minZ),

                    BlockPos.containing(bb.minX, bb.minY, bb.maxZ),
                    BlockPos.containing(bb.maxX, bb.minY, bb.maxZ),
                    BlockPos.containing(bb.minX, bb.maxY, bb.maxZ),
                    BlockPos.containing(bb.maxX, bb.maxY, bb.maxZ)
            );

            int cnt = 0;
            BlockState chkSte;
            for (BlockPos pos : corners) {
                chkSte = this.level().getBlockState(pos);
                if (this.isColliding(pos, chkSte) && !chkSte.is(STTags.BlockTags.REDRIFT_PASSES_THROUGH)) cnt++;

                if (cnt >= 4) {
                    this.setPresetVeloc(Vec3.ZERO);
                    velo = Vec3.ZERO;
                    break;
                }
            }
        }

        boolean flag = this.isWaiting();
        float f = this.getRadius();

        this.setDeltaMovement(velo.x, velo.y/2, velo.z);
        Vec3 motion = this.getDeltaMovement();
        this.setPos(this.getX() + motion.x, this.getY() + motion.y, this.getZ() + motion.z);

        if (this.level().isClientSide) {
            customVisualEffect();
            if (flag && this.random.nextFloat() < 0.8f) return;
            if (tickCount < getDuration() - this.getParticleEndOffset()) {
                ParticleOptions particleoptions = this.getParticle();
                ParticleOptions particleoptions2 = this.getSecondaryParticle();

                int rad = (int) (f * 1.5F) * 100;
                int rad2 = (int) (f * 2.0F) * 100;

                if (random.nextFloat() < 0.6F) {
                    int unsc0 = this.random.nextIntBetweenInclusive(-rad, rad);
                    int unsc2 = this.random.nextIntBetweenInclusive(0, rad2);
                    int unsc4 = this.random.nextIntBetweenInclusive(-rad, rad);

                    double d0 = this.getX() + (unsc0 / 100.0F);
                    double d2 = this.getY() + (unsc2 / 100.0F);
                    double d4 = this.getZ() + (unsc4 / 100.0F);

                    for (int i = 0; i < this.getBoundingBox().getSize(); i++) {
                        this.level().addAlwaysVisibleParticle(particleoptions, d0, d2, d4, motion.x, 0.0, motion.z);
                    }
                }

                if (random.nextFloat() < 0.8F) {
                    int unsc0 = this.random.nextIntBetweenInclusive(-rad, rad);
                    int unsc2 = this.random.nextIntBetweenInclusive(0, rad2);
                    int unsc4 = this.random.nextIntBetweenInclusive(-rad, rad);

                    double d0 = this.getX() + (unsc0 / 100.0F);
                    double d2 = this.getY() + (unsc2 / 100.0F);
                    double d4 = this.getZ() + (unsc4 / 100.0F);

                    this.level().addAlwaysVisibleParticle(particleoptions2, d0, d2, d4, motion.x, 0.0, motion.z);
                }
            }
        } else {

            if (this.tickCount >= this.waitTime + this.duration) {
                this.discard();
                return;
            }

            boolean flag1 = this.tickCount < this.waitTime;
            if (flag != flag1) this.setWaiting(flag1);

            if (flag1) return;

            if (this.radiusPerTick != 0.0F) {
                f += this.radiusPerTick;
                if (f < MINIMAL_RADIUS) {
                    this.discard();
                    return;
                }
                this.setRadius(f);
            }

            if (this.tickCount % 5 == 0) {
                this.victims.entrySet().removeIf((mapper) -> this.tickCount >= mapper.getValue());

                if (!this.potionContents.hasEffects()) {
                    this.victims.clear();
                } else {
                    List<MobEffectInstance> list = Lists.newArrayList();
                    if (this.potionContents.potion().isPresent()) {
                        for (MobEffectInstance mobeffectinstance1 : ((Potion)((Holder)this.potionContents.potion().get()).value()).getEffects()) {
                            list.add(new MobEffectInstance(mobeffectinstance1.getEffect(), mobeffectinstance1.getDuration(),
                                    mobeffectinstance1.getAmplifier(), mobeffectinstance1.isAmbient(), mobeffectinstance1.isVisible()));
                        }
                    }

                    list.addAll(this.potionContents.customEffects());
                    List<LivingEntity> list1 = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox(), (entityCheck) -> {
                        return (!entityCheck.getItemBySlot(EquipmentSlot.HEAD).is(STTags.ItemTags.LARGE_AOE_CLOUD_IMMUNE) && !entityCheck.isSpectator());
                    });
                    if (!list1.isEmpty()) {
                        Iterator<LivingEntity> livEntIt = list1.iterator();

                        while (true) {
                            double d3;
                            LivingEntity livingentity;
                            do {
                                Stream<MobEffectInstance> var10000 = list.stream();
                                do {
                                    do {
                                        do {
                                            if (!livEntIt.hasNext()) return;
                                            livingentity = livEntIt.next();
                                        } while(this.victims.containsKey(livingentity));
                                    } while (!livingentity.isAffectedByPotions());
                                    Objects.requireNonNull(livingentity);
                                } while (var10000.noneMatch(livingentity::canBeAffected));

                                double d5 = livingentity.getX() - this.getX();
                                double d1 = livingentity.getZ() - this.getZ();
                                d3 = d5 * d5 + d1 * d1;
                            } while (!(d3 <= (double)(f * f)));

                            this.victims.put(livingentity, this.tickCount + this.reapplicationDelay);

                            for (MobEffectInstance mobeffectinstance : list)
                            {
                                Holder<MobEffect> holder = mobeffectinstance.getEffect();
                                if (holder.value().isInstantenous()) {
                                    holder.value().applyInstantenousEffect(this, this.getOwner(), livingentity, mobeffectinstance.getAmplifier(), 0.2);
                                } else {
                                    MobEffectInstance existy = livingentity.getEffect(mobeffectinstance.getEffect());
                                    int additional_time = (existy != null) ? existy.getDuration() : 0;
                                    livingentity.addEffect(new MobEffectInstance(mobeffectinstance.getEffect(), mobeffectinstance.mapDuration((timeron) -> {
                                        return Math.min(timeron + 5, Math.max(25, ((timeron / 2) / 10) + additional_time));
                                            }),
                                                    mobeffectinstance.getAmplifier(), mobeffectinstance.isAmbient(), mobeffectinstance.isVisible()),
                                            this);
                                }
                            }

                            int subtr = this.removeOneApplication();
                            if (subtr <= 0) {
                                this.discard();
                                return;
                            }

                            if (this.durationOnUse != 0) {
                                this.duration += this.durationOnUse;
                                if (this.duration <= 0) {
                                    this.discard();
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void customVisualEffect() {
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return EntityDimensions.scalable(this.getRadius() * 2.0F, this.getRadius() * 1.5F);
    }

    @Override
    public PushReaction getPistonPushReaction() {
        return PushReaction.IGNORE;
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}
