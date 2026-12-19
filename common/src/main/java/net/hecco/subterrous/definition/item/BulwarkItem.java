package net.hecco.subterrous.definition.item;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.bulwark.BulwarkEntity;
import net.hecco.subterrous.definition.networking.s2c.BulwarkBashReturnPayload;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;

public class BulwarkItem extends Item implements Equipable {

    public static final AttributeModifier BULWARK_GRAVITY = new AttributeModifier(Subterrous.id("bulwark_gravity"), 0.075f, AttributeModifier.Operation.ADD_VALUE);
    public static final AttributeModifier BULWARK_JUMP_STRENGTH = new AttributeModifier(Subterrous.id("bulwark_jump_strength"), -1f, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    public static final AttributeModifier BULWARK_MOVEMENT_SPEED = new AttributeModifier(Subterrous.id("bulwark_movement_speed"), -0.2f, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    public static final AttributeModifier BULWARK_MOVEMENT_SPEED_DISPLAY = new AttributeModifier(Subterrous.id("bulwark_movement_speed"), -0.9f, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL);
    public static final AttributeModifier BULWARK_KNOCKBACK_RESISTANCE = new AttributeModifier(Subterrous.id("bulwark_knockback_resistance"), 1.0f, AttributeModifier.Operation.ADD_VALUE);

    public static final IntSupplier START_BLOCKING = () -> Services.CONFIG.getIntConfigValue("bulwarkDeployTime");
    public static final IntSupplier BASH_COOLDOWN = () -> Services.CONFIG.getIntConfigValue("bulwarkBashCooldown");
    public static final DoubleSupplier BASH_DAMAGE = () -> Services.CONFIG.getFloatConfigValue("bulwarkBashBaseDamage");
    public static final DoubleSupplier BATTERING_DAMAGE = () -> Services.CONFIG.getFloatConfigValue("batteringDamagePerLevel");

    public BulwarkItem(Properties properties) {
        super(properties);
        DispenserBlock.registerBehavior(this, ArmorItem.DISPENSE_ITEM_BEHAVIOR);
    }

    @Override
    public Holder<SoundEvent> getEquipSound() {
        return BuiltInRegistries.SOUND_EVENT.wrapAsHolder(STSounds.BULWARK_EQUIP.get());
    }

    @Override
    public EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.OFFHAND;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BLOCK;
    }

    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        player.startUsingItem(hand);
        player.playSound(STSounds.BULWARK_PULL_UP.get(), 0.5f, Mth.lerp(level.random.nextFloat(), 0.6f, 0.8f));
        return InteractionResultHolder.consume(itemstack);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }

    @Override
    public void onUseTick(Level level, LivingEntity livingEntity, ItemStack stack, int remainingUseDuration) {
        super.onUseTick(level, livingEntity, stack, remainingUseDuration);

        if (livingEntity instanceof Player player) {
            int charged = getUseDuration(stack, player) - remainingUseDuration;
            if (charged == START_BLOCKING.getAsInt()-5) {
                if (!level.isClientSide()) {
                    player.getAttribute(Attributes.GRAVITY).addOrUpdateTransientModifier(BULWARK_GRAVITY);
                    player.getAttribute(Attributes.JUMP_STRENGTH).addOrUpdateTransientModifier(BULWARK_JUMP_STRENGTH);
                    player.getAttribute(Attributes.MOVEMENT_SPEED).addOrUpdateTransientModifier(BULWARK_MOVEMENT_SPEED);
                    player.getAttribute(Attributes.KNOCKBACK_RESISTANCE).addOrUpdateTransientModifier(BULWARK_KNOCKBACK_RESISTANCE);
                    if (!level.isClientSide()) {
                        BulwarkEntity.spawnBulwarkEntity(player, 0.6f, 0.1f);
                        BulwarkEntity.spawnBulwarkEntity(player, -0.6f, 0.1f);
                        BulwarkEntity.spawnBulwarkEntity(player, 0, 0.4f);
                        BulwarkEntity.spawnBulwarkEntity(player, 0.4f, 0.4f);
                        BulwarkEntity.spawnBulwarkEntity(player, -0.4f, 0.4f);
                    }
                }
                player.playSound(STSounds.BULWARK_HOIST.get(), 0.5f, Mth.lerp(level.random.nextFloat(), 1.0f, 1.2f));
                level.gameEvent(livingEntity, GameEvent.ITEM_INTERACT_FINISH, livingEntity.position());
            }
        }
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity livingEntity, int timeCharged) {
        removeAttributeModifiers(livingEntity);
        super.releaseUsing(stack, level, livingEntity, timeCharged);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
        removeAttributeModifiers(livingEntity);
        return super.finishUsingItem(stack, level, livingEntity);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (entity instanceof Player player) {
            if (!level.isClientSide() && !(player.isUsingItem() && player.getUseItem().getItem() instanceof BulwarkItem)) {
                removeAttributeModifiers(player);
            }
            float v = player.getCooldowns().getCooldownPercent(this, 0) * BASH_COOLDOWN.getAsInt();
            if (v > 0 && v <= 2) {
                player.playSound(STSounds.BULWARK_BASH_READIES.get(), 0.5f, Mth.lerp(level.random.nextFloat(), 0.8f, 1.2f));
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }

    private static void removeAttributeModifiers(LivingEntity player) {
        removeAttribute(player, Attributes.GRAVITY, "bulwark_gravity");
        removeAttribute(player, Attributes.JUMP_STRENGTH, "bulwark_jump_strength");
        removeAttribute(player, Attributes.MOVEMENT_SPEED, "bulwark_movement_speed");
        removeAttribute(player, Attributes.KNOCKBACK_RESISTANCE, "bulwark_knockback_resistance");
    }

    private static void removeAttribute(LivingEntity player, Holder<Attribute> attribute, String id) {
        if (player.getAttribute(attribute).hasModifier(Subterrous.id(id))) {
            player.getAttribute(attribute).removeModifier(Subterrous.id(id));
        }
    }

    public boolean isValidRepairItem(ItemStack toRepair, ItemStack repair) {
        return repair.is(STTags.ItemTags.C_TUNGSTEN_INGOTS) || super.isValidRepairItem(toRepair, repair);
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return stack.getCount() >= 1;
    }

    public int getEnchantmentValue() {
        return 1;
    }

    public static void bash(ServerLevel level, ServerPlayer player, ItemStack stack, InteractionHand hand) {
        if (hand != null) {
            player.swing(hand, true);

            Vec3 playerPos = player.position();
            DamageSource damagesource = new DamageSource(
                    level.registryAccess()
                            .registryOrThrow(Registries.DAMAGE_TYPE)
                            .getHolderOrThrow(STDataRegistries.DamageTypes.BULWARK_BASH), playerPos);
            float knockback = EnchantmentHelper.modifyKnockback(level, player.getItemInHand(hand), player, damagesource, (float) player.getAttributeValue(Attributes.ATTACK_KNOCKBACK));
            int battering = EnchantmentHelper.getItemEnchantmentLevel(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(STDataRegistries.Enchantments.BATTERING), player.getItemInHand(hand));
            boolean concussive = EnchantmentHelper.getItemEnchantmentLevel(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(STDataRegistries.Enchantments.CONCUSSIVE), player.getItemInHand(hand)) != 0;
            Consumer<LivingEntity> concussiveEffects = entity -> {
                if (concussive) {
                    entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 50, 1, false, false));
                    entity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0, false, false));
                }
            };
            List<LivingEntity> targets = getBashTargets(level, player, playerPos);
            targets.forEach(target -> {
                Vec3 entityPos = target.position();
                Vec3 pushVector = entityPos.subtract(playerPos).normalize();
                target.push(pushVector.multiply(1, 0, 1).scale((1.8f + knockback) * (1.0f-target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE))).add(0, 0.2f, 0));
                target.hurt(damagesource, (float) (BASH_DAMAGE.getAsDouble() + (battering * BATTERING_DAMAGE.getAsDouble())));
                concussiveEffects.accept(target);
                level.sendParticles(ParticleTypes.CRIT, target.position().x, target.getEyeY()-0.2f, target.position().z, 15, 0.3f, 0.3f, 0.3f, 0.1f);
            });

            player.getCooldowns().addCooldown(stack.getItem(), BASH_COOLDOWN.getAsInt());
            NLServices.NETWORK.sendToPlayersTrackingChunk(level, player.blockPosition(), new BulwarkBashReturnPayload(player.getStringUUID(), hand, targets.stream().map(LivingEntity::getId).toList()));
            STDataRegistries.CriteriaTriggers.BULWARK_BASH.get().trigger(player, targets.size());
        }
    }

    public static @NotNull List<LivingEntity> getBashTargets(Level level, Player player, Vec3 playerPos) {
        List<LivingEntity> targets = level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(4, 1, 4), entity -> {
            if (entity == player) return false;
            if (Math.sqrt(player.distanceToSqr(entity)) > 3.5f) return false;
            if (entity.isSpectator()) return false;
            if (player.isAlliedTo(entity)) return false;
            if (entity instanceof TamableAnimal tamableAnimal) {
                if (tamableAnimal.isTame() && player.getUUID().equals(tamableAnimal.getOwnerUUID())) return false;
            }
            Vec3 entityPos = entity.position();
            Vec3 pushVector = entityPos.subtract(playerPos).normalize();
            return (Vec3.directionFromRotation(0, player.getYHeadRot()).normalize().dot(pushVector) >= Math.cos(Math.PI/2.2));
        });
        return targets;
    }

    public static void bashEffects(ClientLevel level, String playerId, InteractionHand hand, List<Integer> targets) {
        Player player = level.getPlayerByUUID(UUID.fromString(playerId));
        if (player != null) {
            if (!targets.isEmpty()) {
                player.playSound(STSounds.BULWARK_BASH.get(), 1.2f, Mth.lerp(level.random.nextFloat(), 0.9f, 1.1f));
            } else {
                player.playSound(SoundEvents.PLAYER_ATTACK_WEAK, 1.0f, Mth.lerp(level.random.nextFloat(), 0.8f, 1.2f));
            }
        }
    }
}
