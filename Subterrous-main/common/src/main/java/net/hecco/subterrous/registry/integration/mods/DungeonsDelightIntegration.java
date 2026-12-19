package net.hecco.subterrous.registry.integration.mods;

import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.item.CladdingTemplateItem;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.hecco.subterrous.registry.integration.STCompat.DUNGEONS_DELIGHT_MOD_ID;

public class DungeonsDelightIntegration implements ModIntegration {
    @Override
    public CompatManager getCompatManager() {
        return Subterrous.COMPAT_MANAGER;
    }

    @Override
    public List<String> modIds() {
        return List.of(DUNGEONS_DELIGHT_MOD_ID);
    }

    @Override
    public boolean shouldCreateDatapack() {
        return true;
    }

    @Override
    public @Nullable String getDatapackName() {
        return "Dungeon's Delight x Subterrous";
    }

    @Override
    public void registerContent() {
        if (NLServices.PLATFORM.isModLoaded(DUNGEONS_DELIGHT_MOD_ID)) {
            CladdingTemplateItem.compatResourceEmptySlots.add(ResourceLocation.fromNamespaceAndPath(DUNGEONS_DELIGHT_MOD_ID, "item/empty_slot_stained_scrap"));
        }
    }
}
