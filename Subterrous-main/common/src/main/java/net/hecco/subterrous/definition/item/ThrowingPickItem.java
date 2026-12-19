package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.definition.entity.throwing_pick.ThrowingPick;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ThrowingPickItem extends Item {
    public ThrowingPickItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ThrowingPick throwingPick = new ThrowingPick(STEntities.THROWING_PICK.get(), player, level, player.getItemInHand(usedHand).copyWithCount(1), null);

        throwingPick.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, player.hasEffect(MobEffects.DIG_SLOWDOWN) ? 0.2f : (Services.CONFIG.getIntConfigValue("throwingPickThrowDistance")/10f), 0.5F);
        throwingPick.moveTo(throwingPick.getX(), throwingPick.getY(), throwingPick.getZ());

        level.addFreshEntity(throwingPick);
        throwingPick.setOwner(player);
        if (!player.hasInfiniteMaterials()) {
            player.getItemInHand(usedHand).shrink(1);
        }
        int cooldown = Services.CONFIG.getIntConfigValue("throwingPickCooldownAmount");
        if (player.getAttributes().hasAttribute(Attributes.ATTACK_SPEED)) {
            cooldown = (int) (Services.CONFIG.getIntConfigValue("throwingPickCooldownAmount") - (player.getAttribute(Attributes.ATTACK_SPEED).getValue()-4)*(Services.CONFIG.getIntConfigValue("throwingPickCooldownAmount") / 2f));
            if (player.getAttribute(Attributes.ATTACK_SPEED).getValue() < 3.9f) {
                cooldown += 80;
            }
        }
        if (cooldown > 1) {
            player.getCooldowns().addCooldown(this, cooldown);
        }
        level.playSound(null, throwingPick, STSounds.THROWING_PICK_THROW.get(), SoundSource.PLAYERS, 2.0f, 0.8f + (level.random.nextFloat()/3f));
        return InteractionResultHolder.success(player.getItemInHand(usedHand));
    }
}
