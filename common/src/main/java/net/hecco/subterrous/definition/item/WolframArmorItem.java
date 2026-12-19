package net.hecco.subterrous.definition.item;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

public class WolframArmorItem extends ArmorItem {
    private final EquipmentSlot slot;
    private final String id;
    public WolframArmorItem(EquipmentSlot slot, String id, Holder<ArmorMaterial> material, Type type, Properties settings) {
        super(material, type, settings);
        this.slot = slot;
        this.id = "wolfram_" + id + "_weight";
    }

//    @Override
//    public void inventoryTick(ItemStack stack, Level world, Entity entity, int slot, boolean selected) {
//        if (entity instanceof LivingEntity entity1 && entity1.getItemBySlot(this.slot).is(this)) {
//            entity1.getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(Subterrous.id(id));
//            if (entity1.isSprinting() && !entity1.getAttributes().hasModifier(Attributes.MOVEMENT_SPEED, Subterrous.id(id))) {
//                entity1.getAttribute(Attributes.MOVEMENT_SPEED).addTransientModifier(new AttributeModifier(Subterrous.id(id),
//                        -0.04F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
//            }
//        }
//        super.inventoryTick(stack, world, entity, slot, selected);
//    }
}
