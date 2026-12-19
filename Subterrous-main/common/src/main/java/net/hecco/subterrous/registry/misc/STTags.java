package net.hecco.subterrous.registry.misc;

import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.integration.STCompat;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class STTags {
    public static class BlockTags {
        public static final TagKey<Block> C_OBSIDIANS = createCommonTag("obsidians");
        public static final TagKey<Block> C_CHEAP_GLASS_BLOCKS = createCommonTag("glass_blocks/cheap");
        public static final TagKey<Block> C_GLASS_PANES = createCommonTag("glass_panes");
        public static final TagKey<Block> C_ORES = createCommonTag("ores");
        public static final TagKey<Block> C_ORES_TUNGSTEN = createCommonTag("ores/tungsten");
        public static final TagKey<Block> C_STONE_ORES = createCommonTag("ores_in_ground/stone");
        public static final TagKey<Block> C_DEEPSLATE_ORES = createCommonTag("ores_in_ground/deepslate");
        public static final TagKey<Block> C_BUDDING_BLOCKS = createCommonTag("budding_blocks");
        public static final TagKey<Block> C_BUDS = createCommonTag("buds");
        public static final TagKey<Block> C_CLUSTERS = createCommonTag("clusters");
        public static final TagKey<Block> C_GRAVELS = createCommonTag("gravels");
        public static final TagKey<Block> C_STONES = createCommonTag("stones");
        public static final TagKey<Block> C_TUNGSTEN_STORAGE_BLOCKS = createCommonTag("storage_blocks/tungsten");
        public static final TagKey<Block> C_STORAGE_BLOCKS = createCommonTag("storage_blocks");
        public static final TagKey<Block> C_STRIPPED_LOGS = createCommonTag("stripped_logs");
        public static final TagKey<Block> C_STRIPPED_WOODS = createCommonTag("stripped_woods");

        public static final TagKey<Block> SABLE_BOUNCY = createTag(STCompat.SABLE_MOD_ID, "bouncy");
        public static final TagKey<Block> SABLE_NORMAL_SLABS = createTag(STCompat.SABLE_MOD_ID, "normal_slabs");
        public static final TagKey<Block> SABLE_SUPER_LIGHT = createTag(STCompat.SABLE_MOD_ID, "super_light");
        public static final TagKey<Block> SABLE_WEIGHTLESS = createTag(STCompat.SABLE_MOD_ID, "weightless");
        public static final TagKey<Block> SABLE_QUARTER_VOLUME = createTag(STCompat.SABLE_MOD_ID, "quarter_volume");
        public static final TagKey<Block> SABLE_FRAGILE = createTag(STCompat.SABLE_MOD_ID, "fragile");
        
        public static final TagKey<Block> BF_PICKETS = createTag(STCompat.BOUNTIFUL_FARES_MOD_ID, "pickets");

        public static final TagKey<Block> GLASS_BULBS = createTagKey("glass_bulbs");
        public static final TagKey<Block> MOSS_SETAE_PLANTABLE_ON = createTagKey("moss_setae_plantable_on");
        public static final TagKey<Block> ROOTWOOD_CANNOT_REPLACE = createTagKey("rootwood_cannot_replace");
        public static final TagKey<Block> REDSTONE_HEART_PULSE_CONDUCTIVE = createTagKey("redstone_heart_pulse_conductive");
        public static final TagKey<Block> REDSTONE_VEGETATION_PLACEABLE_ON = createTagKey("redstone_vegetation_placeable_on");
        public static final TagKey<Block> REDSTONE_CRYSTALS_REPLACEABLE = createTagKey("redstone_crystal_replaceable");
        public static final TagKey<Block> DEEPSLATE_GROWTH_REPLACEABLE = createTagKey("deepslate_growth_replaceable");
        public static final TagKey<Block> STONE_GROWTH_REPLACEABLE = createTagKey("stone_growth_replaceable");
        public static final TagKey<Block> REDSTONE_CRUST = createTagKey("redstone_crust");
        public static final TagKey<Block> ERYTHMITES_BASK_ON = createTagKey("erythmites_bask_on");
        public static final TagKey<Block> WOLFRAM_ORES = createTagKey("wolfram_ores");
        public static final TagKey<Block> WOLFRAM_BLOCKS = createTagKey("wolfram_blocks");
        public static final TagKey<Block> NOTE_CHANNEL_CHANNEL_BLOCKS = createTagKey("note_channel_channel_blocks");
        public static final TagKey<Block> NOTE_CHANNEL_BLOCKS = createTagKey("note_channel_blocks");
        public static final TagKey<Block> INVENTORY_NODES = createTagKey("inventory_nodes");
        public static final TagKey<Block> INVENTORY_NODE_BLACKLIST = createTagKey("inventory_node_blacklist");
        public static final TagKey<Block> GLIMMERING_ROSEBUD_GROWS_ON = createTagKey("glimmering_bud_grows_on");
        public static final TagKey<Block> QUARTZ_STONE_FORMING = createTagKey("quartz_stone_forming");
        public static final TagKey<Block> REDRIFT_PASSES_THROUGH = createTagKey("redrift_passes_through");
        public static final TagKey<Block> AZALEA_REPLACEABLE = createTagKey("azalea_replaceable");

        public static final TagKey<Block> FD_WOODEN_CABINETS = TagKey.create(BuiltInRegistries.BLOCK.key(), ResourceLocation.fromNamespaceAndPath(STCompat.FARMERS_DELIGHT_MOD_ID, "cabinets/wooden"));

        private static TagKey<Block> createTagKey(String id) {
            return TagKey.create(BuiltInRegistries.BLOCK.key(), Subterrous.id(id));
        }

        private static TagKey<Block> createCommonTag(String name) {
            return TagKey.create(Registries.BLOCK,
                    ResourceLocation.fromNamespaceAndPath("c", name));
        }

        private static TagKey<Block> createTag(String modId, String name) {
            return TagKey.create(Registries.BLOCK,
                    ResourceLocation.fromNamespaceAndPath(modId, name));
        }
    }

    public static class ItemTags {
        public static final TagKey<Item> C_CHEAP_GLASS_BLOCKS = createCommonTag("glass_blocks/cheap");
        public static final TagKey<Item> C_GLASS_PANES = createCommonTag("glass_panes");
        public static final TagKey<Item> C_ORES = createCommonTag("ores");
        public static final TagKey<Item> C_ORES_TUNGSTEN = createCommonTag("ores/tungsten");
        public static final TagKey<Item> C_STONE_ORES = createCommonTag("ores_in_ground/stone");
        public static final TagKey<Item> C_DEEPSLATE_ORES = createCommonTag("ores_in_ground/deepslate");
        public static final TagKey<Item> C_BUDDING_BLOCKS = createCommonTag("budding_blocks");
        public static final TagKey<Item> C_BUDS = createCommonTag("buds");
        public static final TagKey<Item> C_CLUSTERS = createCommonTag("clusters");
        public static final TagKey<Item> C_GRAVELS = createCommonTag("gravels");
        public static final TagKey<Item> C_STONES = createCommonTag("stones");
        public static final TagKey<Item> C_TUNGSTEN_STORAGE_BLOCKS = createCommonTag("storage_blocks/tungsten");
        public static final TagKey<Item> C_STORAGE_BLOCKS = createCommonTag("storage_blocks");
        public static final TagKey<Item> C_STRIPPED_LOGS = createCommonTag("stripped_logs");
        public static final TagKey<Item> C_STRIPPED_WOODS = createCommonTag("stripped_woods");
        public static final TagKey<Item> C_COBBLESTONES = createCommonTag("cobblestones/normal");

        public static final TagKey<Item> C_BRICKS = createCommonTag("bricks");
        public static final TagKey<Item> C_VEGETABLES = createCommonTag("foods/vegetable");
        public static final TagKey<Item> C_GOLDEN_FOODS = createCommonTag("foods/golden");
        public static final TagKey<Item> C_CITRINE = createCommonTag("gems/citrine");
        public static final TagKey<Item> C_GEMS = createCommonTag("gems");
        public static final TagKey<Item> C_TUNGSTEN_INGOTS = createCommonTag("ingots/tungsten");
        public static final TagKey<Item> C_INGOTS = createCommonTag("ingots");
        public static final TagKey<Item> C_TUNGSTEN_NUGGETS = createCommonTag("nuggets/tungsten");
        public static final TagKey<Item> C_NUGGETS = createCommonTag("nuggets");
        public static final TagKey<Item> C_BOTTLE_POTIONS = createCommonTag("potions/bottle");
        public static final TagKey<Item> C_RAW_TUNGSTEN = createCommonTag("raw_materials/tungsten");
        public static final TagKey<Item> C_RAW_MATERIALS = createCommonTag("raw_materials");
        public static final TagKey<Item> C_RODS = createCommonTag("rods");
        public static final TagKey<Item> C_MUSIC_DISCS = createCommonTag("music_discs");


        public static final TagKey<Item> ROOTWOOD_LOGS = createTagKey("rootwood_logs");
        public static final TagKey<Item> VIRID_LOGS = createTagKey("virid_logs");
        public static final TagKey<Item> WOLFRAM_ARMOR = createTagKey("wolfram_armor");
        public static final TagKey<Item> WOLFRAM_ITEMS = createTagKey("wolfram_items");
        public static final TagKey<Item> CLADDABLE_TOOLS = createTagKey("claddable_tools");
        public static final TagKey<Item> LARGE_AOE_CLOUD_IMMUNE = createTagKey("large_aoe_cloud_immune");
        public static final TagKey<Item> LEDGERS = createTagKey("ledgers");
        public static final TagKey<Item> INVENTORY_NODES = createTagKey("inventory_nodes");
        public static final TagKey<Item> CLAY_BALLS = createTagKey("clay_balls");
        public static final TagKey<Item> MIASMER_DISCS = createTagKey("miasmer_discs");
        public static final TagKey<Item> HEAVY_SHIELD_ENCHANTABLE = createTagKey("enchantable/heavy_shield");

        public static final TagKey<Item> BF_PICKETS = createTagKey(STCompat.BOUNTIFUL_FARES_MOD_ID, "pickets");
        public static final TagKey<Item> FD_KNIVES = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.fromNamespaceAndPath(STCompat.FARMERS_DELIGHT_MOD_ID, "tools/knives"));
        public static final TagKey<Item> FD_WOODEN_CABINETS = TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.fromNamespaceAndPath(STCompat.FARMERS_DELIGHT_MOD_ID, "cabinets/wooden"));

        private static TagKey<Item> createTagKey(String id) {
            return TagKey.create(BuiltInRegistries.ITEM.key(), Subterrous.id(id));
        }
        private static TagKey<Item> createTagKey(String modId, String id) {
            return TagKey.create(BuiltInRegistries.ITEM.key(), ResourceLocation.fromNamespaceAndPath(modId, id));
        }

        private static TagKey<Item> createCommonTag(String name) {
            return TagKey.create(Registries.ITEM,
                    ResourceLocation.fromNamespaceAndPath("c", name));
        }
    }

    public static class EntityTags {
        public static final TagKey<EntityType<?>> TRANSPONDER_COMPASS_LINKABLE_PETS = createTagKey("transponder_compass_linkable_pets");
        public static final TagKey<EntityType<?>> CITRINE_ROSE_BURNS = createTagKey("citrine_rose_burns");
        public static final TagKey<EntityType<?>> REDUCED_HEALTH_NEGATION = createTagKey("reduced_health_negation");
        public static final TagKey<EntityType<?>> PARTIALLY_REDUCED_HEALTH_NEGATION = createTagKey("partially_reduced_health_negation");
        public static final TagKey<EntityType<?>> HEALTH_NEGATION_IMMUNE = createTagKey("health_negation_immune");

        private static TagKey<EntityType<?>> createTagKey(String id) {
            return TagKey.create(BuiltInRegistries.ENTITY_TYPE.key(), Subterrous.id(id));
        }
    }

    public static class DamageTags {
        public static final TagKey<DamageType> NEGATES_HEALTH = createTagKey("negates_health");
        public static final TagKey<DamageType> MINES_MIASMERS = createTagKey("mines_miasmers");

        private static TagKey<DamageType> createTagKey(String id) {
            return TagKey.create(Registries.DAMAGE_TYPE, Subterrous.id(id));
        }
    }

    public static class EnchantmentTags {
        public static final TagKey<Enchantment> SHIELD_BASH_EXCLUSIVE_SET = createTagKey("exclusive_set/shield_bash");

        private static TagKey<Enchantment> createTagKey(String id) {
            return TagKey.create(Registries.ENCHANTMENT, Subterrous.id(id));
        }
    }

    public static class DataComponentTags {
        public static final TagKey<DataComponentType<?>> HAND_ANIMATION_IGNORED = createTagKey("nexuslib", "hand_animation_ignored");

        private static TagKey<DataComponentType<?>> createTagKey(String modid, String id) {
            return TagKey.create(Registries.DATA_COMPONENT_TYPE, ResourceLocation.fromNamespaceAndPath(modid, id));
        }
    }

    public static class PoITags {
        public static final TagKey<PoiType> INVENTORY_NODES = TagKey.create(Registries.POINT_OF_INTEREST_TYPE, Subterrous.id("inventory_nodes"));
        public static final TagKey<PoiType> CREATES_LIGHT_LEVEL_DEPENDENT_MAGIC = TagKey.create(Registries.POINT_OF_INTEREST_TYPE, Subterrous.id("creates_light_level_dependent_magic"));
    }

    public static class BiomeTags {
        public static final TagKey<Biome> CAVE_DWELLING_BLOCKING = createTagKey("cave_dwelling_blocking");

        private static TagKey<Biome> createTagKey(String id) {
            return TagKey.create(Registries.BIOME, Subterrous.id(id));
        }
    }
}
