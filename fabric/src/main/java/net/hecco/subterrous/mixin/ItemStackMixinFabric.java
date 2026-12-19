package net.hecco.subterrous.mixin;

import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public class ItemStackMixinFabric {
    ItemStack stack = ((ItemStack) (Object) this);

    /** Note: of course this only works on Fabric because OF COURSE NEOFORGE COMPLETELY DEPRECATES THE METHOD THIS IS CALLED IN :joyousday:
     * <p>
     * For the NeoForge implementation of this, please refer to "onDisplayTooltip" inside {@link net.hecco.subterrous.NeoForgeClientEvents this class}.
    */
    @Inject(method = "addModifierTooltip", at = @At("TAIL"))
    private void subterrous$addUniqueTooltipData(Consumer<Component> textConsumer, Player player, Holder<Attribute> attribute, AttributeModifier modifier, CallbackInfo ci) {
//        if (stack.is(STTags.ItemTags.WOLFRAM_TOOLS) && modifier.is(ResourceLocation.withDefaultNamespace("generic_attack_knockback"))) {
//            if (stack.is(STTags.ItemTags.NEGATES_HEALTH)) {
//                textConsumer.accept(Component.literal(" ")
//                        .append(Component.translatable("tooltip.subterrous.health_negation").withStyle(ChatFormatting.GOLD)));
//
//                if (stack.getItem() instanceof AxeItem) {
//                    textConsumer.accept(Component.literal(" ")
//                            .append(Component.translatable("tooltip.subterrous.hardness_negation").withStyle(ChatFormatting.GOLD)));
//                }
//            } else {
//                textConsumer.accept(Component.literal(" ")
//                        .append(Component.translatable("tooltip.subterrous.hardness_negation").withStyle(ChatFormatting.GOLD)));
//            }
//        }
    }
}
