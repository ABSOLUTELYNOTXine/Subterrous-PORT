package net.hecco.subterrous.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.gui.entries.SubCategoryListEntry;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.hecco.subterrous.SubterrousFabric;
import net.hecco.subterrous.definition.config.Category;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import oshi.util.tuples.Quartet;

import java.util.ArrayList;
import java.util.List;

public class STModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return this::buildConfigScreen;
    }

    private Screen buildConfigScreen(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setSavingRunnable(STFabricConfigValues::save)
                .setTitle(Component.translatable("subterrous.configuration.title"));
        ConfigEntryBuilder entryBuilder = builder.entryBuilder();
        STFabricConfigValues.CATEGORIES.values().stream().filter(category -> !category.isChild()).forEach(category -> buildCategory(builder, entryBuilder, category));
        return builder.build();
    }

    private void buildCategory(ConfigBuilder builder, ConfigEntryBuilder entryBuilder, Category category) {
        ConfigCategory configCategory = builder.getOrCreateCategory(Component.translatable("subterrous.configuration." + category.title()));
        List<Entry<?>> entries = new ArrayList<>();
        for (String id : category.values()) {
            buildEntries(id, entries);
        }

        List<Category> children = new ArrayList<>();
        for (String id : category.categoryChildrenIds()) {
            if (STFabricConfigValues.CATEGORIES.containsKey(id)) {
                children.add(STFabricConfigValues.CATEGORIES.get(id));
            }
        }
        entries.forEach(entry -> {
            if (entry != null) {
            configCategory.addEntry(entry.build(entryBuilder));
            }
        });
        children.forEach(entry -> configCategory.addEntry(buildSubCategory(entryBuilder.startSubCategory(Component.translatable("subterrous.configuration." + entry.title())), entryBuilder, entry)));

    }

    private static void buildEntries(String id, List<Entry<?>> entries) {
        if (STFabricConfigValues.BOOL_CONFIGS.containsKey(id)) {
            var value = STFabricConfigValues.BOOL_CONFIGS.get(id);
            String tooltip = "";
            if (value.getC()) {
                tooltip = "subterrous.configuration.restart_warning";
            }
            entries.add(Entry.booleanEntry("subterrous.configuration." + value.getA(), () -> SubterrousFabric.CONFIG.getBoolConfigValue(id), newValue -> SubterrousFabric.CONFIG.setBoolConfigValue(id, newValue), value.getB(), tooltip));
        }
        if (STFabricConfigValues.INT_CONFIGS.containsKey(id)) {
            var value = STFabricConfigValues.INT_CONFIGS.get(id);
            String tooltip = "";
            if (value.getC()) {
                tooltip = "subterrous.configuration.restart_warning";
            }
            entries.add(Entry.integerEntry("subterrous.configuration." + value.getA(), () -> SubterrousFabric.CONFIG.getIntConfigValue(id), newValue -> SubterrousFabric.CONFIG.setIntConfigValue(id, newValue), value.getB().defaultValue, value.getB().min, value.getB().max, tooltip));
        }
        if (STFabricConfigValues.FLOAT_CONFIGS.containsKey(id)) {
            var value = STFabricConfigValues.FLOAT_CONFIGS.get(id);
            String tooltip = "";
            if (value.getC()) {
                tooltip = "subterrous.configuration.restart_warning";
            }
            entries.add(Entry.floatEntry("subterrous.configuration." + value.getA(), () -> SubterrousFabric.CONFIG.getFloatConfigValue(id), newValue -> SubterrousFabric.CONFIG.setFloatConfigValue(id, newValue), value.getB().defaultValue, value.getB().min, value.getB().max, tooltip));
        }
        if (STFabricConfigValues.ENUM_CONFIGS.containsKey(id)) {
            var value = STFabricConfigValues.ENUM_CONFIGS.get(id);
            String tooltip = "";
            if (value.getD()) {
                tooltip = "subterrous.configuration.restart_warning";
            }
            addEnumEntry(entries, id, value, tooltip);
        }
    }

    private static void addEnumEntry(List<Entry<?>> entries, String id, Quartet<String, Class<? extends Enum<?>>, Enum<?>, Boolean> value, String tooltip) {
        Class enumClass = value.getB();
        Enum defaultValue = value.getC();

        entries.add(Entry.enumEntry(
                "subterrous.configuration." + value.getA(),
                () -> SubterrousFabric.CONFIG.getEnumConfigValue(id),
                newValue -> SubterrousFabric.CONFIG.setEnumConfigValue(id, newValue),
                enumClass,
                defaultValue,
                tooltip
        ));
    }

    private SubCategoryListEntry buildSubCategory(SubCategoryBuilder subCategoryBuilder, ConfigEntryBuilder entryBuilder, Category category) {
        List<Entry<?>> entries = new ArrayList<>();
        for (String id : category.values()) {
            buildEntries(id, entries);
        }
        entries.forEach(entry -> {
            if (entry != null) {
                subCategoryBuilder.add(entry.build(entryBuilder));
            }
        });
        List<Category> children = new ArrayList<>();
        for (String id : category.categoryChildrenIds()) {
            if (STFabricConfigValues.CATEGORIES.containsKey(id)) {
                children.add(STFabricConfigValues.CATEGORIES.get(id));
            }
        }
        children.forEach(entry -> subCategoryBuilder.add(buildSubCategory(entryBuilder.startSubCategory(Component.translatable("subterrous.configuration." + entry.title())), entryBuilder, entry)));
        return subCategoryBuilder.build();
    }
}