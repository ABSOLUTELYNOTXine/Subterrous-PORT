package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.component.TransponderTracker;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.FastColor;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

import java.awt.*;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.function.IntSupplier;

public class TransponderCompassItem extends Item {

    public static final IntSupplier TRANSPONDER_COMPASS_UPDATE_INTERVAL = () -> Services.CONFIG.getIntConfigValue("transponderCompassUpdateInterval");

    public TransponderCompassItem(Properties properties) {
        super(properties);
    }

    public static int calculateDisplayColor(ItemStack stack) {
        if (stack.has(DataComponents.DYED_COLOR)) {
            int color = FastColor.ARGB32.opaque(Objects.requireNonNull(stack.getComponents().get(DataComponents.DYED_COLOR)).rgb());
            float[] hsb = Color.RGBtoHSB(
                    (color >> 16) & 0xFF,
                    (color >> 8) & 0xFF,
                    color & 0xFF,
                    null
            );
            hsb[1] = Math.clamp(hsb[1] + 0.1f, 0.2f, 1.0f);
            hsb[2] = Math.clamp(hsb[2] + 0.3f, 0.5f, 1.0f);
            return FastColor.ARGB32.opaque(Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]) & 0xFFFFFF);
        } else {
            return FastColor.ARGB32.opaque(0xFF0000);
        }
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity entity, InteractionHand usedHand) {
        if (stack.has(STComponents.TRANSPONDER_FREQUENCY.get())) {
            if (entity instanceof TamableAnimal tamableAnimal && entity.getType().is(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS) && tamableAnimal.isTame() && tamableAnimal.getOwner() == player) {
                if (((AnimalTransponderAccessor) tamableAnimal).subterrous$getTransponderFrequency().isEmpty()) {
                    ((AnimalTransponderAccessor) tamableAnimal).subterrous$setTransponderFrequency(stack.copy());
                    tamableAnimal.playSound(STSounds.TRANSPONDER_COMPASS_EQUIP.get());
                    tamableAnimal.gameEvent(GameEvent.ENTITY_INTERACT);
                    stack.setCount(0);
                    player.setItemInHand(usedHand, stack);
                    return InteractionResult.SUCCESS;
                }
            }
            if (entity instanceof AbstractHorse horse && entity.getType().is(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS) && horse.isTamed() && horse.getOwner() == player) {
                if (((AnimalTransponderAccessor) horse).subterrous$getTransponderFrequency().isEmpty()) {
                    ((AnimalTransponderAccessor) horse).subterrous$setTransponderFrequency(stack.copy());
                    horse.playSound(STSounds.TRANSPONDER_COMPASS_EQUIP.get());
                    horse.gameEvent(GameEvent.ENTITY_INTERACT);
                    stack.setCount(0);
                    player.setItemInHand(usedHand, stack);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        String frequency = stack.get(STComponents.TRANSPONDER_FREQUENCY.get());
        if (frequency != null) {
            if (!level.isClientSide() && (level.getGameTime() + frequency.hashCode()) % TRANSPONDER_COMPASS_UPDATE_INTERVAL.getAsInt() == 0) {
                TransponderTracker transponderTracker = stack.get(STComponents.TRANSPONDER_TRACKER.get());
                if (transponderTracker == null) {
                    transponderTracker = new TransponderTracker(Optional.empty());
                    stack.set(STComponents.TRANSPONDER_TRACKER.get(), transponderTracker);
                }
                TransponderTracker transponderTracker1 = transponderTracker.tick((ServerLevel) level, stack, stack.get(STComponents.TRANSPONDER_FREQUENCY.get()), entity instanceof LivingEntity player ? player : null);
                if (transponderTracker1 != transponderTracker) {
                    stack.set(STComponents.TRANSPONDER_TRACKER.get(), transponderTracker1);
                }
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack stack, Slot slot, ClickAction action, Player player) {
        if (slot.allowModification(player) && action == ClickAction.SECONDARY) {
            if (slot.hasItem() && slot.getItem().is(this)) {
                String otherId = slot.getItem().get(STComponents.TRANSPONDER_FREQUENCY.get());
                if (otherId == null || (stack.has(STComponents.TRANSPONDER_FREQUENCY.get()) && !otherId.equals(stack.get(STComponents.TRANSPONDER_FREQUENCY.get())))) {
                    UUID newId = UUID.randomUUID();
                    setLinkComponents(slot.getItem(), newId);
                    setLinkComponents(stack, newId);

                    player.playSound(STSounds.TRANSPONDER_COMPASS_LINK.get());
                    return true;
                } else if (stack.has(STComponents.TRANSPONDER_FREQUENCY.get()) && otherId.equals(stack.get(STComponents.TRANSPONDER_FREQUENCY.get()))) {
                    resetLinkComponents(slot.getItem());
                    resetLinkComponents(stack);

                    player.playSound(STSounds.TRANSPONDER_COMPASS_UNLINK.get(), 0.8f, 0.5f);
                    return true;
                }
            }
        }
        return super.overrideStackedOnOther(stack, slot, action, player);
    }

    private void setLinkComponents(ItemStack stack, UUID uuid) {
        stack.set(STComponents.TRANSPONDER_FREQUENCY.get(), uuid.toString());
        stack.set(STComponents.TRANSPONDER_TRACKER.get(), new TransponderTracker(Optional.empty()));
        if (stack.has(DataComponents.CUSTOM_NAME)) {
            stack.set(STComponents.LINKED_COMPASS_INFO.get(), stack.get(DataComponents.CUSTOM_NAME));
        }
    }

    private void resetLinkComponents(ItemStack stack) {
        stack.remove(STComponents.TRANSPONDER_FREQUENCY.get());
        stack.remove(STComponents.TRANSPONDER_TRACKER.get());
        stack.remove(STComponents.LINKED_COMPASS_INFO.get());
        stack.remove(STComponents.LINKED_ENTITY_INFO.get());
        stack.remove(STComponents.LINKED_ENTITY.get());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        if (stack.has(STComponents.TRANSPONDER_FREQUENCY.get())) {
            if (stack.has(STComponents.LINKED_COMPASS_INFO.get())) {
                Component info = stack.getComponents().getOrDefault(STComponents.LINKED_COMPASS_INFO.get(), Component.empty());
                if (!info.equals(Component.empty())) {
                    tooltipComponents.add(Component.translatable("tooltip.subterrous.transponder_compass.linked_to").withStyle(ChatFormatting.GRAY));
                    tooltipComponents.add(info.copy().withStyle(ChatFormatting.ITALIC, ChatFormatting.BLUE));
                }
            } else if (stack.has(STComponents.LINKED_ENTITY_INFO.get())) {
                Component info = stack.getComponents().getOrDefault(STComponents.LINKED_ENTITY_INFO.get(), Component.empty());
                if (!info.equals(Component.empty())) {
                    tooltipComponents.add(Component.translatable("tooltip.subterrous.transponder_compass.linked_to").withStyle(ChatFormatting.GRAY));
                    tooltipComponents.add(info.copy().withStyle(ChatFormatting.BLUE));
                }
            } else {
                tooltipComponents.add(Component.translatable("tooltip.subterrous.transponder_compass.linked").withStyle(ChatFormatting.GRAY));
            }
            if (tooltipFlag.isAdvanced()) {
                String frequency = stack.getComponents().getOrDefault(STComponents.TRANSPONDER_FREQUENCY.get(), "");
                if (!frequency.isEmpty()) {
                    tooltipComponents.add(Component.literal(frequency).withStyle(ChatFormatting.DARK_GRAY));
                }
            }
        } else {
            tooltipComponents.add(Component.translatable("tooltip.subterrous.transponder_compass.stack_on_other_to_link").withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
        }
    }

    public static InteractionResult onPetInteract(ItemStack stack, TamableAnimal animal, Player player) {
        Subterrous.LOGGER.debug("running!");
        if (stack.is(STItems.TRANSPONDER_COMPASS.get())) {
            return null;
        } else {
            AnimalTransponderAccessor accessor = (AnimalTransponderAccessor) animal;
            if (stack.isEmpty() && !accessor.subterrous$getTransponderFrequency().isEmpty() && animal.getOwner() == player && player.isCrouching()) {
                animal.playSound(STSounds.TRANSPONDER_COMPASS_UNEQUIP.get());
                animal.gameEvent(GameEvent.ENTITY_INTERACT);
                animal.spawnAtLocation(accessor.subterrous$getTransponderFrequency().copy());
                accessor.subterrous$setTransponderFrequency(ItemStack.EMPTY);
                return InteractionResult.SUCCESS;
            }
        }
        return null;
    }

    public static boolean isWoke(ItemStack stack) {
        if (stack.getItem() instanceof TransponderCompassItem) {
            Component name = stack.get(DataComponents.CUSTOM_NAME);
            if (name != null) return name.getString().equalsIgnoreCase("trans compass");
        }
        return false;
    }
}
