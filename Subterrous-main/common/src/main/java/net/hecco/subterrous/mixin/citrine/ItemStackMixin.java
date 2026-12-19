package net.hecco.subterrous.mixin.citrine;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.hecco.subterrous.definition.item.CitrineSpectaclesItem;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.List;
import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow protected abstract <T extends TooltipProvider> void addToTooltip(DataComponentType<T> component, Item.TooltipContext context, Consumer<Component> tooltipAdder, TooltipFlag tooltipFlag);
    @Shadow public abstract boolean is(Item item);
    @Shadow public abstract DataComponentMap getComponents();

    @WrapOperation(
            method = "getTooltipLines",
            at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 1),
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isDamaged()Z"),
                    to = @At(value = "INVOKE", target = "Lnet/minecraft/core/component/PatchedDataComponentMap;size()I")
            )
    )
    private boolean subterrous$citrineSpecDebug(
            List instance,
            Object component,
            Operation<Boolean> original
    ) {
        if (this.is(STItems.CITRINE_SPECTACLES.get()) && this.getComponents().has(STComponents.SUN_CHARGE.get())) {
            int sun = this.getComponents().get(STComponents.SUN_CHARGE.get());
            if (sun < CitrineSpectaclesItem.getMaxCharge()) {
                instance.add(Component.translatable("item.subterrous.citrine_spectacles.charge", sun, CitrineSpectaclesItem.getMaxCharge()));
            }
        }
        return original.call(instance, component);
    }
}
