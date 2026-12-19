package net.hecco.subterrous.definition.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Objects;

public class BillowingPotionItem extends ThrowablePotionItem {
    public BillowingPotionItem(Properties properties) {
        super(properties);
    }

    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        PotionContents potioncontents = stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
        Objects.requireNonNull(tooltipComponents);
        potioncontents.addPotionTooltip(tooltipComponents::add, 0.5F, context.tickRate());
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.LINGERING_POTION_THROW, SoundSource.NEUTRAL, 0.5F, 0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
        return super.use(level, player, hand);
    }

    @Override
    public Component getName(ItemStack stack) {
        String og = this.getDescriptionId(stack);
        Component base = Component.translatable(og);

        if (base.getString().equals(og)) {
            String failsafe1 = "item.subterrous.billowing_potion.prefix";
            String failsafe2 = "item.minecraft.potion.effect.";
            String potion_name = Potion.getName((stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY)).potion(), "");

            Component one = Component.translatable(failsafe1);
            Component two = Component.translatable(failsafe2 + potion_name);

            return Component.literal(one.getString() + " " + two.getString());
        }
        return base;
    }
}
