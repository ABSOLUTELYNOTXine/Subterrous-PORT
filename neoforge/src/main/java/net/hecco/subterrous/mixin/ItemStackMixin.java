package net.hecco.subterrous.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow public abstract boolean is(Item item);

    @Shadow protected abstract void addModifierTooltip(Consumer<Component> tooltipAdder, @Nullable Player player, Holder<Attribute> attribute, AttributeModifier modifier);

    @Inject(method = "getTooltipLines", at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/common/util/AttributeUtil;addAttributeTooltips(Lnet/minecraft/world/item/ItemStack;Ljava/util/function/Consumer;Lnet/neoforged/neoforge/common/util/AttributeTooltipContext;)V"))
    private void subterrous$bulwarkAttributeTooltips(Item.TooltipContext tooltipContext, Player player, TooltipFlag tooltipFlag, CallbackInfoReturnable<List<Component>> cir, @Local Consumer<Component> consumer) {
        if (is(STItems.BULWARK.get())) {
            consumer.accept(CommonComponents.EMPTY);
            consumer.accept(Component.translatable("subterrous.item.modifiers.hoisted").withStyle(ChatFormatting.GRAY));
            addModifierTooltip(consumer, player, Attributes.KNOCKBACK_RESISTANCE, BulwarkItem.BULWARK_KNOCKBACK_RESISTANCE);
            addModifierTooltip(consumer, player, Attributes.GRAVITY, BulwarkItem.BULWARK_GRAVITY);
            addModifierTooltip(consumer, player, Attributes.MOVEMENT_SPEED, BulwarkItem.BULWARK_MOVEMENT_SPEED_DISPLAY);
            addModifierTooltip(consumer, player, Attributes.JUMP_STRENGTH, BulwarkItem.BULWARK_JUMP_STRENGTH);
        }
    }
}
