package net.hecco.subterrous.definition.entity.large_area_effect;

import net.hecco.subterrous.definition.block.RedstoneClusterBlock;
import net.hecco.subterrous.registry.content.STEntities;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class RedriftCloud extends LargeAreaEffectCloud {
    public RedriftCloud(EntityType<? extends LargeAreaEffectCloud> entityType, Level level) {
        super(entityType, level);
    }

    public static RedriftCloud createAtPos(Level level, double x, double y, double z) {
        RedriftCloud cloud = new RedriftCloud(STEntities.REDRIFT_CLOUD.get(), level);
        cloud.setPos(x, y, z);
        return cloud;
    }

    @Override
    public void customVisualEffect() {
        if (tickCount < 40 || random.nextFloat() < 0.98f) return;
        AABB bb = getBoundingBox();
        for (int j = 0; j < random.nextIntBetweenInclusive(1, 2); j++) {
            Vec3 pos1 = new Vec3(
                    Mth.lerp(random.nextFloat(), bb.minX, bb.maxX),
                    Mth.lerp(random.nextFloat(), bb.minY, bb.maxY),
                    Mth.lerp(random.nextFloat(), bb.minZ, bb.maxZ)
            );

            Vec3 pos2 = new Vec3(
                    Mth.lerp(random.nextFloat(), bb.minX, bb.maxX),
                    Mth.lerp(random.nextFloat(), bb.minY, bb.maxY),
                    Mth.lerp(random.nextFloat(), bb.minZ, bb.maxZ)
            );
            for (int i = 0; i < 10; i++) {
                if (pos1.distanceTo(pos2) > 2) {
                    break;
                }
                pos1 = new Vec3(
                        Mth.lerp(random.nextFloat(), bb.minX, bb.maxX),
                        Mth.lerp(random.nextFloat(), bb.minY, bb.maxY),
                        Mth.lerp(random.nextFloat(), bb.minZ, bb.maxZ)
                );

                pos2 = new Vec3(
                        Mth.lerp(random.nextFloat(), bb.minX, bb.maxX),
                        Mth.lerp(random.nextFloat(), bb.minY, bb.maxY),
                        Mth.lerp(random.nextFloat(), bb.minZ, bb.maxZ)
                );
            }
            RedstoneClusterBlock.createRedstoneArc(level(), pos1, pos2, 0, (float) pos1.distanceTo(pos2)/5);
            if (random.nextFloat() < 0.5f) {
            for (int i = 0; i < 10; i++) {
                if (pos1.distanceTo(pos2) > 2) {
                    break;
                }
                pos2 = new Vec3(
                        Mth.lerp(random.nextFloat(), bb.minX, bb.maxX),
                        Mth.lerp(random.nextFloat(), bb.minY, bb.maxY),
                        Mth.lerp(random.nextFloat(), bb.minZ, bb.maxZ)
                );
            }
            RedstoneClusterBlock.createRedstoneArc(level(), pos1, pos2, 0, (float) pos1.distanceTo(pos2)/5);
            }
        }
    }
}
