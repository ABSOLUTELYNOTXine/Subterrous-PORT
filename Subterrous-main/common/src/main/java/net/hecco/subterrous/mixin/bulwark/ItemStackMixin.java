package net.hecco.subterrous.mixin.bulwark;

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
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow public abstract Item getItem();

    @Shadow protected abstract void addModifierTooltip(Consumer<Component> tooltipAdder, @Nullable Player player, Holder<Attribute> attribute, AttributeModifier modifier);

    @Shadow public abstract boolean is(Item item);

    @Inject(method = "addAttributeTooltips", at = @At("HEAD"))
    private void subterrous$bulwarkAttributeTooltips(Consumer<Component> tooltipAdder, Player player, CallbackInfo ci) {
        if (is(STItems.BULWARK.get())) {
            tooltipAdder.accept(CommonComponents.EMPTY);
            tooltipAdder.accept(Component.translatable("subterrous.item.modifiers.hoisted").withStyle(ChatFormatting.GRAY));
            addModifierTooltip(tooltipAdder, player, Attributes.KNOCKBACK_RESISTANCE, BulwarkItem.BULWARK_KNOCKBACK_RESISTANCE);
            addModifierTooltip(tooltipAdder, player, Attributes.GRAVITY, BulwarkItem.BULWARK_GRAVITY);
            addModifierTooltip(tooltipAdder, player, Attributes.MOVEMENT_SPEED, BulwarkItem.BULWARK_MOVEMENT_SPEED);
            addModifierTooltip(tooltipAdder, player, Attributes.JUMP_STRENGTH, BulwarkItem.BULWARK_JUMP_STRENGTH);
        }
    }
}
