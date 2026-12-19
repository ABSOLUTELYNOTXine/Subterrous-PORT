package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.HangingSignEditScreen;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HangingSignEditScreen.class)
public abstract class HangingSignEditScreenMixin extends AbstractSignEditScreen {
	@Mutable
	@Shadow @Final private ResourceLocation texture;

	private HangingSignEditScreenMixin(SignBlockEntity blockEntity, boolean filtered, boolean bl) {
		super(blockEntity, filtered, bl);
	}

	@Inject(method = "<init>", at = @At("TAIL"))
	private void init(SignBlockEntity p_278017_, boolean p_277942_, boolean p_277778_, CallbackInfo ci) {
		if (woodType == STBlockItemRegistries.WoodTypes.ROOTWOOD || woodType == STBlockItemRegistries.WoodTypes.VIRID) {
			this.texture = Subterrous.id("textures/gui/hanging_signs/" + woodType.name() + ".png");
		}
	}
}