package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PotionBrewing.class)
public abstract class BrewingRecipeMixin {
    @Inject(method = "addVanillaMixes", at = @At("HEAD"))
    private static void subterrous$registerDefaults(PotionBrewing.Builder builder, CallbackInfo ci) {
        builder.addContainerRecipe(Items.SPLASH_POTION, STItems.REDRIFT_BOTTLE.get(), STItems.BILLOWING_POTION.get());
    }
}
