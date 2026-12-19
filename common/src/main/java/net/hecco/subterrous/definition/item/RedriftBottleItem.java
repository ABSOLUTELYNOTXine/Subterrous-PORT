package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class RedriftBottleItem extends Item {
    public RedriftBottleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(), STSounds.REDRIFT_BOTTLE_THROW.get(), SoundSource.PLAYERS, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));

            ThrownPotion proj = throwPotion(level, itemstack, player.position(), player);
            proj.shootFromRotation(player, player.getXRot(), player.getYRot(), -20.0F, 0.4F, 1.0F);
            level.addFreshEntity(proj);
        }

        player.awardStat(Stats.ITEM_USED.get(this));
        itemstack.consume(1, player);
        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    public static ThrownPotion throwPotion(Level level, ItemStack stack, Vec3 position, LivingEntity entity) {
        ItemStack itemstack2 = PotionContents.createItemStack(stack.getItem(), Potions.HEALING);
        ThrownPotion proj;

        if (entity == null) proj = new ThrownPotion(level, position.x(), position.y(), position.z());
        else proj = new ThrownPotion(level, entity);

        proj.setItem(itemstack2);

        return proj;
    }
}
