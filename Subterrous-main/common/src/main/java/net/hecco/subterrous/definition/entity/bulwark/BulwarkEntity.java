package net.hecco.subterrous.definition.entity.bulwark;


import net.hecco.subterrous.definition.item.BulwarkItem;
import net.hecco.subterrous.registry.content.STEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BulwarkEntity extends Entity {
    private LivingEntity owner;
    private float xOffset;
    private float zOffset;

    public static final EntityDataAccessor<Integer> DATA_OWNER = SynchedEntityData.defineId(BulwarkEntity.class, EntityDataSerializers.INT);

    public BulwarkEntity(EntityType<?> entityType, Level level) {
        super(entityType, level);
        this.refreshDimensions();
        this.noPhysics = true;
    }

    public static BulwarkEntity spawnBulwarkEntity(LivingEntity owner, float xOffset, float zOffset) {
        BulwarkEntity bulwark = new BulwarkEntity(STEntities.BULWARK.get(), owner.level());
        bulwark.owner = owner;
        bulwark.getEntityData().set(DATA_OWNER, owner.getId());
        bulwark.xOffset = xOffset;
        bulwark.zOffset = zOffset;
        bulwark.updatePosition();
        owner.level().addFreshEntity(bulwark);
        return bulwark;
    }

    @Override
    public boolean shouldRender(double x, double y, double z) {
        return true;
    }

    private void updatePosition() {
        Vec3 facingVec = Vec3.directionFromRotation(0, this.owner.getYHeadRot());
        Vec3 right = new Vec3(-facingVec.z, 0, facingVec.x);
        Vec3 pos = owner.position().add(facingVec.scale(0.3f + zOffset).add(right.scale(xOffset)));
        this.setPos(pos);
        this.setYRot(this.owner.getYHeadRot() + (this.xOffset * 100));
    }

    @Override
    public void tick() {
        super.tick();
        if (level() instanceof ServerLevel) {
            if (owner == null || !owner.isAlive() || owner.level() != level() || !owner.isUsingItem() || !(owner.getUseItem().getItem() instanceof BulwarkItem)) {
                discard();
                return;
            }
        }
        if (owner != null) {
            updatePosition();
        }
        if (!level().isClientSide()) {
            for (Entity target : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox(), entity -> {
                return getOwnerId() != entity.getId() && (entity.getType() != STEntities.BULWARK.get()) && !entity.isSpectator() && !entity.noPhysics && !entity.isPassenger();
            })) {
                Vec3 entityPos = target.position();
                Vec3 pushVector = entityPos.subtract(owner.position()).normalize();
                target.push(pushVector.multiply(1, 0, 1).scale(0.05f));
            }
        }
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(1, this.owner instanceof Player player && player.isCrouching() ? 0.8f : 1);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_OWNER, -1);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (getEntityData().get(DATA_OWNER) != -1) {
            tag.putInt("Owner", getEntityData().get(DATA_OWNER));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("Owner")) {
            getEntityData().set(DATA_OWNER, tag.getInt("Owner"));
        }
    }



    public boolean hurt(DamageSource source, float amount) {
        return true;
    }

    @Override
    public boolean canBeHitByProjectile() {
        return true;
    }
    @Override
    public boolean isPushable() {
        return false;
    }
    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket(ServerEntity entity) {
        return new ClientboundAddEntityPacket(this, entity);
    }

    public int getOwnerId() {
        return this.getEntityData().get(DATA_OWNER);
    }
}
