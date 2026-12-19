package net.hecco.subterrous.definition.entity.miasmer;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;


public class ReleaseRedriftGoal extends Goal {
    private final Miasmer miasmer;

    @Nullable
    private LivingEntity target;

    public ReleaseRedriftGoal(Miasmer thisguy) {
        this.miasmer = thisguy;
    }

    @Override
    public boolean canUse() {
        LivingEntity livingentity = this.miasmer.getTarget();
        if (!(this.miasmer.getCooldown() > 0) && (this.miasmer.getFuse() > 0)) {
            return true;
        }
        Vec3 direction = Vec3.atLowerCornerOf(this.miasmer.getDirection().getNormal()).multiply(new Vec3(2, 2, 2));
        AABB aabb = this.miasmer.getBoundingBox().inflate(1, 0, 1).move(direction.x(), direction.y(), direction.z());
        List<LivingEntity> livingEntities = this.miasmer.level().getEntitiesOfClass(LivingEntity.class, aabb, mob -> mob != this.miasmer);
        livingEntities = livingEntities.stream().filter((entity) -> livingentity != null && entity == livingentity).toList();
        if (!livingEntities.isEmpty()) {
            return !(livingentity instanceof Player player) || !player.getInventory().getArmor(3).is(STBlocks.MIASMER_HEAD.get().asItem());
        }
        return false;
    }

    public void start() {
        this.target = this.miasmer.getTarget();
    }

    public void stop() {
        this.target = null;
    }

    public boolean requiresUpdateEveryTick() {
        return true;
    }

    public void tick() {
        if (this.target == null) {
            this.miasmer.setFuse(-1);
        } else if (this.miasmer.distanceToSqr(this.target) > 16) {
            this.miasmer.setFuse(-1);
        } else if (!this.miasmer.getSensing().hasLineOfSight(this.target)) {
            this.miasmer.setFuse(-1);
        } else if (this.miasmer.getCooldown() > 0) {
            this.miasmer.setFuse(-1);
        } else {
            this.miasmer.setFuse(1);
        }
    }
}
