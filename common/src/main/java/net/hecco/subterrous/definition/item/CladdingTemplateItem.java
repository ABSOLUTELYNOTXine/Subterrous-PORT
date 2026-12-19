package net.hecco.subterrous.definition.item;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.item.SmithingTemplateItem;

import java.util.ArrayList;
import java.util.List;

public class CladdingTemplateItem extends SmithingTemplateItem {

    public static final List<ResourceLocation> compatResourceEmptySlots = new ArrayList<>();

    public CladdingTemplateItem(Component appliesTo, Component ingredients, Component upgradeDescription, Component baseSlotDescription, Component additionsSlotDescription, List<ResourceLocation> baseSlotEmptyIcons, List<ResourceLocation> additionalSlotEmptyIcons, FeatureFlag... requiredFeatures) {
        super(appliesTo, ingredients, upgradeDescription, baseSlotDescription, additionsSlotDescription, baseSlotEmptyIcons, additionalSlotEmptyIcons, requiredFeatures);
    }

    @Override
    public List<ResourceLocation> getAdditionalSlotEmptyIcons() {
        List<ResourceLocation> resourceLocations = new ArrayList<>(super.getAdditionalSlotEmptyIcons());
        resourceLocations.addAll(compatResourceEmptySlots);
        return resourceLocations;
    }
}
