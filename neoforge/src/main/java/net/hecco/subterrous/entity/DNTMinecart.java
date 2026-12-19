package net.hecco.subterrous.entity;

import net.hecco.subterrous.definition.entity.dnt.minecart.AbstractDNTMinecart;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class DNTMinecart extends AbstractDNTMinecart {
    public DNTMinecart(EntityType<? extends AbstractDNTMinecart> entityType, Level level) {
        super(entityType, level);
    }

    public DNTMinecart(Level level, double x, double y, double z) {
        super(level, x, y, z);
    }

    @Override
    protected Item getDropItem() {
        return getDntDropItem();
    }
}
