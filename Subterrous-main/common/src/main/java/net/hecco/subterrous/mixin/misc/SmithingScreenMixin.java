package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.Subterrous;
import net.minecraft.client.gui.screens.inventory.SmithingScreen;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

import java.util.ArrayList;
import java.util.List;

@Mixin(SmithingScreen.class)
public abstract class SmithingScreenMixin {
    @Shadow
    @Final
    @Mutable
    private static List<ResourceLocation> EMPTY_SLOT_SMITHING_TEMPLATES;

    static {
        EMPTY_SLOT_SMITHING_TEMPLATES = new ArrayList<>(EMPTY_SLOT_SMITHING_TEMPLATES);
        EMPTY_SLOT_SMITHING_TEMPLATES.add(Subterrous.id("item/empty_slot_smithing_template_tool_cladding"));
    }
}
