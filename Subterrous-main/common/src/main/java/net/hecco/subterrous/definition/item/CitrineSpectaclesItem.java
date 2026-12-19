package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STEffects;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import org.apache.commons.lang3.math.Fraction;

import java.util.function.IntSupplier;

public class CitrineSpectaclesItem extends AbstractSpectaclesItem {

    public CitrineSpectaclesItem(Properties settings) {
        super(settings.component(STComponents.SUN_CHARGE.get(), getMaxCharge()));
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (entity instanceof ServerPlayer player) {
            int i = stack.getComponents().get(STComponents.SUN_CHARGE.get());
            if ((level.isDay() && level.getBrightness(LightLayer.SKY, entity.blockPosition()) >= 10) || level.getBrightness(LightLayer.BLOCK, entity.blockPosition()) >= 12) {
                if (i < getMaxCharge()) {
                    if (level.getGameTime() % 20 == 0) {
                        stack.set(STComponents.SUN_CHARGE.get(), i + 1);
                    }
                }
            } else {
                if (player.getItemBySlot(EquipmentSlot.HEAD) == stack) {
                    if (i > 0) {
                        if (level.getGameTime() % 40 == 0) {
                            if (level.getGameTime() % 60 == 0 && (!player.isCreative() || !player.isSpectator())) {
                                stack.set(STComponents.SUN_CHARGE.get(), i - 1);
                            }
                        }
                    }
                }
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }

    public static boolean isDepleted(ItemStack stack) { return stack.getOrDefault(STComponents.SUN_CHARGE.get(), getMaxCharge()) == 0; }

    public static boolean canLookThrough(Entity entity) {
        return entity instanceof LocalPlayer player &&
                player.getInventory().getArmor(3).is(STItems.CITRINE_SPECTACLES.get()) &&
                Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON
                ;
    }

    public boolean isBarVisible(ItemStack stack) {
        return stack.getOrDefault(STComponents.SUN_CHARGE.get(), getMaxCharge()) < getMaxCharge();
    }

    public int getBarWidth(ItemStack stack) {
        return Math.min(1 + Mth.mulAndTruncate(Fraction.getFraction(stack.getOrDefault(STComponents.SUN_CHARGE.get(), getMaxCharge()), getMaxCharge()), 12), 13);
    }

    public int getBarColor(ItemStack stack) {
        return 0xf88e00;
    }

    public static int getMaxCharge() {
        return Services.CONFIG.getIntConfigValue("citrineSpectaclesMaxCharge");
    }
}
