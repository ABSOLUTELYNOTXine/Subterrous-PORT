package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.lib.util.ItemGroupAddition;
import net.hecco.nexuslib.lib.util.ItemGroupAdditionType;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.definition.item.CitrineSpectaclesItem;
import net.hecco.subterrous.registry.STRegistryHelp;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.*;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

public class STItemGroups {

    public static final List<ResourceKey<Enchantment>> BULWARK_ENCHANTMENTS = List.of(STDataRegistries.Enchantments.BATTERING, Enchantments.KNOCKBACK, STDataRegistries.Enchantments.CONCUSSIVE);

    public static void register() {
        NLServices.REGISTRY.register(Subterrous.MOD_ID, "subterrous", BuiltInRegistries.CREATIVE_MODE_TAB,
                () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("itemgroup.subterrous"))
                        .icon(() -> new ItemStack(STItems.THROWING_PICK.get()))
                        .displayItems((displayParameters, entry) -> {
                            //ROOTWOOD
                            entry.accept(STItems.ROOT_FRUIT.get());
                            entry.accept(STItems.GOLDEN_ROOT_FRUIT.get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_log").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_stairs").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_slab").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_fence").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_fence_gate").get());
                            entry.accept(STBlocks.ROOTWOOD_DOOR.get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_trapdoor").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_pressure_plate").get());
                            entry.accept(STBlocks.ROOTWOOD.getBlock("rootwood_button").get());
                            entry.accept(STItems.ROOTWOOD_SIGN.get());
                            entry.accept(STItems.ROOTWOOD_HANGING_SIGN.get());
                            entry.accept(STItems.ROOTWOOD_BOAT.get());
                            entry.accept(STItems.ROOTWOOD_CHEST_BOAT.get());

                            //LUSH CAVES
                            entry.accept(STBlocks.VIRID.getBlock("virid_log").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_wood").get());
//                            entry.accept(STBlocks.ARCHIVY_STEM.get());
//                            entry.accept(STBlocks.ARCHIVY_CORDON.get());
//                            entry.accept(STBlocks.ARCHIVY_TENDRIL.get());
                            entry.accept(STBlocks.VIRID.getBlock("stripped_virid_log").get());
                            entry.accept(STBlocks.VIRID.getBlock("stripped_virid_wood").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_planks").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_stairs").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_slab").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_fence").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_fence_gate").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_door").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_trapdoor").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_pressure_plate").get());
                            entry.accept(STBlocks.VIRID.getBlock("virid_button").get());
                            entry.accept(STItems.VIRID_SIGN.get());
                            entry.accept(STItems.VIRID_HANGING_SIGN.get());
                            entry.accept(STItems.VIRID_BOAT.get());
                            entry.accept(STItems.VIRID_CHEST_BOAT.get());
                            entry.accept(STBlocks.MOSS_SETAE.get());
                            entry.accept(STBlocks.TALL_MOSS_SETAE.get());
                            entry.accept(STBlocks.CONFERVA.get());
                            entry.accept(Items.FLOWERING_AZALEA_LEAVES);
                            entry.accept(STBlocks.YELLOW_AZALEA_LEAVES.get());
                            entry.accept(STBlocks.WHITE_AZALEA_LEAVES.get());
                            entry.accept(Items.FLOWERING_AZALEA);
                            entry.accept(STBlocks.YELLOW_AZALEA.get());
                            entry.accept(STBlocks.WHITE_AZALEA.get());
                            entry.accept(STBlocks.PINK_AZALEA_LILIES.get());
                            entry.accept(STBlocks.YELLOW_AZALEA_LILIES.get());
                            entry.accept(STBlocks.WHITE_AZALEA_LILIES.get());
                            entry.accept(STItems.PINK_AZALEA_CROWN.get());
                            entry.accept(STItems.YELLOW_AZALEA_CROWN.get());
                            entry.accept(STItems.WHITE_AZALEA_CROWN.get());

                            //MISC VEGETATION
                            entry.accept(Blocks.GLOW_LICHEN);
                            entry.accept(STBlocks.GLOW_ISIDIA.get());
                            entry.accept(STBlocks.OCHRE_LICHEN.get());
                            entry.accept(STBlocks.OCHRE_ISIDIA.get());
                            entry.accept(STBlocks.RUFOUS_LICHEN.get());
                            entry.accept(STBlocks.RUFOUS_ISIDIA.get());
                            entry.accept(STBlocks.VERDANT_LICHEN.get());
                            entry.accept(STBlocks.VERDANT_ISIDIA.get());
                            entry.accept(STBlocks.BICE_LICHEN.get());
                            entry.accept(STBlocks.BICE_ISIDIA.get());

                            //WOLFRAM
                            entry.accept(STBlocks.WOLFRAM_ORE.get());
                            entry.accept(STBlocks.DEEPSLATE_WOLFRAM_ORE.get());
                            entry.accept(STItems.RAW_WOLFRAM.get());
                            entry.accept(STBlocks.RAW_WOLFRAM_BLOCK.get());
                            entry.accept(STItems.WOLFRAM_INGOT.get());
                            entry.accept(STItems.WOLFRAM_NUGGET.get());
                            entry.accept(STBlocks.WOLFRAM_BLOCK.get());
                            entry.accept(STItems.WOLFRAM_SWORD.get());
                            entry.accept(STItems.WOLFRAM_PICKAXE.get());
                            entry.accept(STItems.WOLFRAM_AXE.get());
                            entry.accept(STItems.WOLFRAM_SHOVEL.get());
                            entry.accept(STItems.WOLFRAM_HOE.get());
                            entry.accept(STItems.WOLFRAM_HELMET.get());
                            entry.accept(STItems.WOLFRAM_CHESTPLATE.get());
                            entry.accept(STItems.WOLFRAM_LEGGINGS.get());
                            entry.accept(STItems.WOLFRAM_BOOTS.get());
                            entry.accept(STItems.WOLFRAM_ROD.get());
//                                entry.accept(STBlocks.WOLFRAM_ANVIL.get());
                            entry.accept(STItems.BULWARK.get());
                            displayParameters.holders().lookup(Registries.ENCHANTMENT).ifPresent(registryLookup -> {
                                for (ResourceKey<Enchantment> e : BULWARK_ENCHANTMENTS) {
                                    Optional<Holder.Reference<Enchantment>> ench = registryLookup.get(e);
                                    ench.ifPresent(enchantment -> {
                                        IntStream.rangeClosed(enchantment.value().getMaxLevel(), enchantment.value().getMaxLevel()).mapToObj(level -> EnchantedBookItem.createForEnchantment(new EnchantmentInstance(enchantment, level))).forEach(stack -> entry.accept(stack));
                                    });
                                }
                            });

                            //TOOLS AND UTILITIES
                            entry.accept(STItems.THROWING_PICK.get());
                            entry.accept(STItems.STOPWATCH.get());
                            entry.accept(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get());
                            entry.accept(STBlocks.REDSTONE_LANTERN.get());

                            //AMETHYST
                            entry.accept(Blocks.AMETHYST_BLOCK);
                            entry.accept(Blocks.BUDDING_AMETHYST);
                            entry.accept(Blocks.SMALL_AMETHYST_BUD);
                            entry.accept(Blocks.MEDIUM_AMETHYST_BUD);
                            entry.accept(Blocks.LARGE_AMETHYST_BUD);
                            entry.accept(Blocks.AMETHYST_CLUSTER);
                            entry.accept(Items.AMETHYST_SHARD);
                            entry.accept(STBlocks.AMETHYST.getBlock("cut_amethyst").get());
                            entry.accept(STBlocks.AMETHYST.getBlock("cut_amethyst_stairs").get());
                            entry.accept(STBlocks.AMETHYST.getBlock("cut_amethyst_slab").get());
                            entry.accept(STBlocks.CHISELED_AMETHYST.get());
                            entry.accept(STBlocks.NOTE_CHANNEL.get());

                            //CITRINE
                            entry.accept(STBlocks.CITRINE_BLOCK.get());
                            entry.accept(STBlocks.BUDDING_CITRINE.get());
                            entry.accept(STBlocks.SMALL_CITRINE_BUD.get());
                            entry.accept(STBlocks.MEDIUM_CITRINE_BUD.get());
                            entry.accept(STBlocks.LARGE_CITRINE_BUD.get());
                            entry.accept(STBlocks.CITRINE_CLUSTER.get());
                            entry.accept(STItems.CITRINE_SHARD.get());
                            entry.accept(STBlocks.CITRINE.getBlock("cut_citrine").get());
                            entry.accept(STBlocks.CITRINE.getBlock("cut_citrine_stairs").get());
                            entry.accept(STBlocks.CITRINE.getBlock("cut_citrine_slab").get());
                            entry.accept(STBlocks.CHISELED_CITRINE.get());
                            entry.accept(citrineSpecs());
                            entry.accept(STBlocks.LUCENT_GLASS.get());
                            entry.accept(STBlocks.LUCENT_GLASS_PANE.get());
                            entry.accept(STBlocks.GLIMMERING_ROSEBUD.get());
                            entry.accept(STBlocks.CITRINE_ROSE.get());
                            entry.accept(STBlocks.CALIBRATED_DAYLIGHT_DETECTOR.get());
//                                entry.accept(STItems.CITRINE_GOLEM_SPAWN_EGG.get());

                            entry.accept(STBlocks.AMETRINE_BLOCK.get());
                            entry.accept(STBlocks.BUDDING_AMETRINE.get());
                            entry.accept(STBlocks.AMETRINE.getBlock("cut_ametrine").get());
                            entry.accept(STBlocks.AMETRINE.getBlock("cut_ametrine_stairs").get());
                            entry.accept(STBlocks.AMETRINE.getBlock("cut_ametrine_slab").get());
                            entry.accept(STBlocks.CHISELED_AMETRINE.get());

                            //DECORATION
                            entry.accept(STItems.AMETHYST_TORCH.get());
                            entry.accept(STItems.CITRINE_TORCH.get());
                            entry.accept(STItems.QUARTZ_TORCH.get());
                            entry.accept(STItems.EMERALD_TORCH.get());
                            entry.accept(STItems.LAPIS_TORCH.get());
                            entry.accept(STItems.DIAMOND_TORCH.get());
                            entry.accept(STBlocks.GLASS_BULBS.get(null).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.WHITE).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.LIGHT_GRAY).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.GRAY).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.BLACK).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.BROWN).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.RED).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.ORANGE).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.YELLOW).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.LIME).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.GREEN).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.CYAN).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.LIGHT_BLUE).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.BLUE).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.PURPLE).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.MAGENTA).get());
                            entry.accept(STBlocks.GLASS_BULBS.get(DyeColor.PINK).get());


                            //REDSTONE
                            entry.accept(STBlocks.REDSTONE_CRUST.get());
                            entry.accept(STBlocks.DEEPSLATE_REDSTONE_CRUST.get());
                            entry.accept(STBlocks.REDSTONE_BUDS.get());
                            entry.accept(STBlocks.REDSTONE_CLUSTER.get());
                            entry.accept(STBlocks.REDSTONE_HEART.get());
                            entry.accept(STBlocks.CALIBRATED_REDSTONE_HEART.get());
                            entry.accept(STBlocks.REDSTONE_CRYSTAL_BLOCK.get());
                            entry.accept(STItems.ERYTHMITE_SPAWN_EGG.get());
                            entry.accept(STItems.SPARKSLIME_SPAWN_EGG.get());
                            entry.accept(STItems.MIASMER_SPAWN_EGG.get());
                            entry.accept(STBlocks.ERYTHMITE_EGGS.get());
                            entry.accept(STItems.ANTENNA.get());
                            entry.accept(STBlocks.REDSTONE_NODE.get());
                            entry.accept(STItems.TRANSPONDER_COMPASS.get());
                            entry.accept(STItems.SPARKGEL.get());
                            entry.accept(STBlocks.SPARKGEL_BLOCK.get());
                            entry.accept(STBlocks.REDSTONE_BORE.get());
                            entry.accept(STItems.SPARKGEL_ARROW.get());
                            entry.accept(STItems.REDRIFT_BOTTLE.get());
                            entry.accept(STBlocks.DNT.get());
                            entry.accept(STItems.DNT_MINECART.get());
                            entry.accept(STBlocks.STOCHASTOR.get());
                            entry.accept(STBlocks.MIASMER_HEAD.get());
                            entry.accept(STItems.MUSIC_DISC_JELJAMSTRA.get());
                            entry.accept(STItems.MUSIC_DISC_CHALCOGEN.get());
                            entry.accept(STItems.MUSIC_DISC_KRYSTELLE.get());
                            for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
                                entry.accept(STItems.LEDGERS.get(color).get());
                                entry.accept(STBlocks.INVENTORY_NODES.get(color).get());
                            }
                            displayParameters.holders().lookup(Registries.POTION).ifPresent((p_337908_) -> {
                                generatePotionEffectTypes(entry, p_337908_, STItems.BILLOWING_POTION.get(), displayParameters.enabledFeatures());
                            });

                            //STONES
                            entry.accept(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_bricks").get());
                            entry.accept(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_stairs").get());
                            entry.accept(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_slab").get());
                            entry.accept(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_wall").get());
                            entry.accept(STBlocks.GRANITE_EXTENSION.getBlock("granite_pillar").get());
                            entry.accept(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_bricks").get());
                            entry.accept(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_stairs").get());
                            entry.accept(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_slab").get());
                            entry.accept(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_wall").get());
                            entry.accept(STBlocks.DIORITE_EXTENSION.getBlock("diorite_pillar").get());
                            entry.accept(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_bricks").get());
                            entry.accept(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_stairs").get());
                            entry.accept(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_slab").get());
                            entry.accept(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_wall").get());
                            entry.accept(STBlocks.ANDESITE_EXTENSION.getBlock("andesite_pillar").get());
                            entry.accept(STBlocks.DACITE.getBlock("dacite").get());
                            entry.accept(STBlocks.DACITE.getBlock("dacite_stairs").get());
                            entry.accept(STBlocks.DACITE.getBlock("dacite_slab").get());
                            entry.accept(STBlocks.DACITE.getBlock("dacite_wall").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite_stairs").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite_slab").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite_bricks").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite_brick_stairs").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite_brick_slab").get());
                            entry.accept(STBlocks.DACITE.getBlock("polished_dacite_brick_wall").get());
                            entry.accept(STBlocks.DACITE.getBlock("dacite_pillar").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_stairs").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_slab").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_wall").get());
//                            entry.accept(STBlocks.SHALE.getBlock("polished_shale").get());
//                            entry.accept(STBlocks.SHALE.getBlock("polished_shale_stairs").get());
//                            entry.accept(STBlocks.SHALE.getBlock("polished_shale_slab").get());
//                            entry.accept(STBlocks.SHALE.getBlock("polished_shale_wall").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_bricks").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_brick_stairs").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_brick_slab").get());
                            entry.accept(STBlocks.SHALE.getBlock("shale_brick_wall").get());
                            entry.accept(STBlocks.GRUS.get());
                            entry.accept(STBlocks.ARKOSE.getBlock("arkose").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("arkose_stairs").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("arkose_slab").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("arkose_wall").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("cut_arkose").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("cut_arkose_slab").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("smooth_arkose").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("smooth_arkose_stairs").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("smooth_arkose_slab").get());
                            entry.accept(STBlocks.ARKOSE.getBlock("smooth_arkose_wall").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_stairs").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_slab").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_wall").get());
                            entry.accept(STBlocks.GABBRO.getBlock("polished_gabbro").get());
                            entry.accept(STBlocks.GABBRO.getBlock("polished_gabbro_stairs").get());
                            entry.accept(STBlocks.GABBRO.getBlock("polished_gabbro_slab").get());
                            entry.accept(STBlocks.GABBRO.getBlock("polished_gabbro_wall").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_bricks").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_brick_stairs").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_brick_slab").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_brick_wall").get());
                            entry.accept(STBlocks.GABBRO.getBlock("chiseled_gabbro_bricks").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_tiles").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_tile_stairs").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_tile_slab").get());
                            entry.accept(STBlocks.GABBRO.getBlock("gabbro_tile_wall").get());
                            entry.accept(STBlocks.MARL.get());
                            entry.accept(STItems.MARL_BALL.get());
                            entry.accept(STItems.GRAY_BRICK.get());
                            entry.accept(STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get());
                            entry.accept(STBlocks.GRAY_BRICKS.getBlock("gray_brick_stairs").get());
                            entry.accept(STBlocks.GRAY_BRICKS.getBlock("gray_brick_slab").get());
                            entry.accept(STBlocks.GRAY_BRICKS.getBlock("gray_brick_wall").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_stairs").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_slab").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_wall").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_bricks").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_brick_stairs").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_brick_slab").get());
                            entry.accept(STBlocks.MARLSTONE.getBlock("marlstone_brick_wall").get());
                            for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_stairs").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_slab").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_wall").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_bricks").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_stairs").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_slab").get());
                                entry.accept(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_wall").get());
                            }
                            for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
                                entry.accept(STBlocks.GLAZED_MARLSTONE.get(color).get());
                            }

                            addPainting(entry, "subterrous:dreamy_bug");
                            addPainting(entry, "subterrous:redstone_vision");
                            addPainting(entry, "subterrous:subrooms");
                            addPainting(entry, "subterrous:subterrarium");
                            addPainting(entry, "subterrous:tungsten_cube");

                            //CREATIVE
                            entry.accept(STItems.AMBIENCE_DISC_ENDLESS_CITRINE.get());
                            entry.accept(STItems.AMBIENCE_DISC_REDSUN.get());
                            entry.accept(STItems.AMBIENCE_DISC_SCARLET_ASPHYXIATION.get());
                        }).build());

//            NLServices.REGISTRY.register(Subterrous.MOD_ID, "subterrous_stones", BuiltInRegistries.CREATIVE_MODE_TAB,
//                    () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("itemgroup.subterrous_stones"))
//                            .icon(() -> new ItemStack(STBlocks.SHALE.getBlock("shale").get()))
//                            .displayItems((displayParameters, entry) -> {
//                            }).build());

        NLServices.REGISTRY.register(Subterrous.MOD_ID, "subterrous_compatibility", BuiltInRegistries.CREATIVE_MODE_TAB,
                () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("itemgroup.subterrous_compatibility"))
                        .icon(STItemGroups::getCompatTabIcon)
                        .displayItems((displayParameters, entry) -> {
                            entry.accept(BountifulFaresIntegration.ROOTWOOD_TRELLIS.get());
                            entry.accept(BountifulFaresIntegration.VIRID_TRELLIS.get());
                            entry.accept(BountifulFaresIntegration.ROOTWOOD_PICKETS.get());
                            entry.accept(BountifulFaresIntegration.VIRID_PICKETS.get());
                            entry.accept(FarmersDelightIntegration.WOLFRAM_KNIFE.get());
                            entry.accept(FarmersDelightIntegration.ROOTWOOD_CABINET.get());
                            entry.accept(FarmersDelightIntegration.VIRID_CABINET.get());
                            if (NLServices.PLATFORM.isModLoaded(STCompat.CAVERNS_AND_CHASMS_MOD_ID)) {
                                entry.accept(STItems.GRAY_BRICK.get());
                            }
                            if (NLServices.PLATFORM.isModLoaded(STCompat.CAVERNS_AND_CHASMS_MOD_ID)) {
                                entry.accept(STItems.WOLFRAM_INGOT.get());
                            }
                            entry.accept(CavernsAndChasmsIntegration.WOLFRAM_BRICKS.get());
                            entry.accept(CavernsAndChasmsIntegration.WOLFRAM_BRICK_STAIRS.get());
                            entry.accept(CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get());
                            entry.accept(CavernsAndChasmsIntegration.WOLFRAM_BRICK_WALL.get());
                            entry.accept(CavernsAndChasmsIntegration.CHISELED_WOLFRAM_BRICKS.get());
                            entry.accept(CavernsAndChasmsIntegration.SPINEL_TORCH_ITEM.get());
                            entry.accept(CavernsAndChasmsIntegration.ZIRCONIA_TORCH_ITEM.get());
                            entry.accept(CavernsAndChasmsIntegration.TURQUOISE_TORCH_ITEM.get());
                            entry.accept(NoMansLandIntegration.ROOTWOOD_BOOKSHELF.get());
                            entry.accept(NoMansLandIntegration.VIRID_BOOKSHELF.get());
                            entry.accept(NoMansLandIntegration.TRIMMED_ROOTWOOD_PLANKS.get());
                            entry.accept(NoMansLandIntegration.TRIMMED_VIRID_PLANKS.get());
                            for (String color : DelicateDyesIntegration.DYES) {
                                entry.accept(DelicateDyesIntegration.GLASS_BULBS.get(color).get());
                            }
                            for (String color : DelicateDyesIntegration.DYES) {
                                entry.accept(DelicateDyesIntegration.LEDGERS.get(color).get());
                                entry.accept(DelicateDyesIntegration.INVENTORY_NODES.get(color).get());
                            }
                            for (String color : DelicateDyesIntegration.DYES) {
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_stairs").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_slab").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_wall").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_bricks").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_brick_stairs").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_brick_slab").get());
                                entry.accept(DelicateDyesIntegration.MARLSTONES.get(color).getBlock(color + "_marlstone_brick_wall").get());
                            }
                        }).build());
    }

    public static ItemStack citrineSpecs() {
        ItemStack itemstack = new ItemStack(STItems.CITRINE_SPECTACLES.get());
        itemstack.set(STComponents.SUN_CHARGE.get(), CitrineSpectaclesItem.getMaxCharge());
        return itemstack;
    }

    private static ItemStack getCreativeClad() {
        ItemStack stack = new ItemStack(STItems.WOLFRAM_PICKAXE.get());
        Optional<CladdingMaterial> cladding = CladdingMaterials.getFromIngredient(new ItemStack(Items.REDSTONE));

        if (cladding.isPresent()) {
            ToolCladding toolCladding = stack.get(STComponents.TOOL_CLADDING.get());
            if (toolCladding != null && cladding.get().equals(toolCladding.material())) {
                return ItemStack.EMPTY;
            }
            stack.set(STComponents.TOOL_CLADDING.get(), new ToolCladding(cladding.get()));
        }
        return stack;
    }

    private static void addPainting(CreativeModeTab.Output entries, String id) {
        CustomData nbtComponent = CustomData.EMPTY.update((nbt) -> nbt.putString("id", "minecraft:painting")).update((nbt) -> nbt.putString("variant", id));
        ItemStack itemStack = new ItemStack(Items.PAINTING);
        itemStack.set(DataComponents.ENTITY_DATA, nbtComponent);
        entries.accept(itemStack);
    }

    private static ItemStack getCompatTabIcon() {
        List<Item> compatItemPriority = List.of(
                BountifulFaresIntegration.VIRID_TRELLIS.get().asItem(),
                FarmersDelightIntegration.WOLFRAM_KNIFE.get().asItem(),
                CavernsAndChasmsIntegration.SPINEL_TORCH.get().asItem(),
                NoMansLandIntegration.VIRID_BOOKSHELF.get().asItem(),
                DelicateDyesIntegration.LEDGERS.get("rose").get().asItem()
        );
        for (Item item : compatItemPriority) {
            if (item.isEnabled(FeatureFlags.DEFAULT_FLAGS)) {
                return item.getDefaultInstance();
            }
        }
        return getCreativeClad();
    }

    public static void registerVanilla() {
        ArrayList<ItemGroupAddition> building_blocks = new ArrayList<>();
        building_blocks.add(ItemGroupAddition.create(Items.BAMBOO_BUTTON, STBlocks.ROOTWOOD.getBlock("rootwood_log").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_log").get(), STBlocks.ROOTWOOD.getBlock("rootwood").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood").get(), STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get(), STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get(), STBlocks.ROOTWOOD.getBlock("rootwood_planks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get(), STBlocks.ROOTWOOD.getBlock("rootwood_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_stairs").get(), STBlocks.ROOTWOOD.getBlock("rootwood_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_slab").get(), STBlocks.ROOTWOOD.getBlock("rootwood_fence").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_fence").get(), STBlocks.ROOTWOOD.getBlock("rootwood_fence_gate").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_fence_gate").get(), STBlocks.ROOTWOOD_DOOR.get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD_DOOR.get(), STBlocks.ROOTWOOD.getBlock("rootwood_trapdoor").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_trapdoor").get(), STBlocks.ROOTWOOD.getBlock("rootwood_pressure_plate").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_pressure_plate").get(), STBlocks.ROOTWOOD.getBlock("rootwood_button").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_button").get(), STBlocks.VIRID.getBlock("virid_log").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_log").get(), STBlocks.VIRID.getBlock("virid_wood").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_wood").get(), STBlocks.VIRID.getBlock("stripped_virid_log").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("stripped_virid_log").get(), STBlocks.VIRID.getBlock("stripped_virid_wood").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("stripped_virid_wood").get(), STBlocks.VIRID.getBlock("virid_planks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_planks").get(), STBlocks.VIRID.getBlock("virid_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_stairs").get(), STBlocks.VIRID.getBlock("virid_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_slab").get(), STBlocks.VIRID.getBlock("virid_fence").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_fence").get(), STBlocks.VIRID.getBlock("virid_fence_gate").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_fence_gate").get(), STBlocks.VIRID.getBlock("virid_door").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_door").get(), STBlocks.VIRID.getBlock("virid_trapdoor").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_trapdoor").get(), STBlocks.VIRID.getBlock("virid_pressure_plate").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.VIRID.getBlock("virid_pressure_plate").get(), STBlocks.VIRID.getBlock("virid_button").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.POLISHED_DIORITE_SLAB, STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_bricks").get().asItem(), STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_stairs").get().asItem(), STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_slab").get().asItem(), STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DIORITE_EXTENSION.getBlock("polished_diorite_brick_wall").get().asItem(), STBlocks.DIORITE_EXTENSION.getBlock("diorite_pillar").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.POLISHED_GRANITE_SLAB, STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_bricks").get().asItem(), STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_stairs").get().asItem(), STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_slab").get().asItem(), STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRANITE_EXTENSION.getBlock("polished_granite_brick_wall").get().asItem(), STBlocks.GRANITE_EXTENSION.getBlock("granite_pillar").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.POLISHED_ANDESITE_SLAB, STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_bricks").get().asItem(), STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_stairs").get().asItem(), STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_slab").get().asItem(), STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ANDESITE_EXTENSION.getBlock("polished_andesite_brick_wall").get().asItem(), STBlocks.ANDESITE_EXTENSION.getBlock("andesite_pillar").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ANDESITE_EXTENSION.getBlock("andesite_pillar").get().asItem(), STBlocks.DACITE.getBlock("dacite").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("dacite").get().asItem(), STBlocks.DACITE.getBlock("dacite_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("dacite_stairs").get().asItem(), STBlocks.DACITE.getBlock("dacite_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("dacite_slab").get().asItem(), STBlocks.DACITE.getBlock("dacite_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("dacite_wall").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite_stairs").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite_slab").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite_bricks").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite_brick_stairs").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite_brick_slab").get().asItem(), STBlocks.DACITE.getBlock("polished_dacite_brick_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.DACITE.getBlock("polished_dacite_brick_wall").get().asItem(), STBlocks.DACITE.getBlock("dacite_pillar").get().asItem().getDefaultInstance()));


        building_blocks.add(ItemGroupAddition.create(Items.CHISELED_TUFF_BRICKS, STBlocks.SHALE.getBlock("shale").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale").get().asItem(), STBlocks.SHALE.getBlock("shale_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale_stairs").get().asItem(), STBlocks.SHALE.getBlock("shale_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale_slab").get().asItem(), STBlocks.SHALE.getBlock("shale_wall").get().asItem().getDefaultInstance()));
//        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("polished_shale").get().asItem(), STBlocks.SHALE.getBlock("polished_shale_stairs").get().asItem().getDefaultInstance()));
//        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("polished_shale_stairs").get().asItem(), STBlocks.SHALE.getBlock("polished_shale_slab").get().asItem().getDefaultInstance()));
//        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("polished_shale_slab").get().asItem(), STBlocks.SHALE.getBlock("polished_shale_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale_wall").get().asItem(), STBlocks.SHALE.getBlock("shale_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale_bricks").get().asItem(), STBlocks.SHALE.getBlock("shale_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale_brick_stairs").get().asItem(), STBlocks.SHALE.getBlock("shale_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.SHALE.getBlock("shale_brick_slab").get().asItem(), STBlocks.SHALE.getBlock("shale_brick_wall").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.CHISELED_TUFF_BRICKS, STBlocks.GABBRO.getBlock("gabbro").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_stairs").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_slab").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_wall").get().asItem(), STBlocks.GABBRO.getBlock("polished_gabbro").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("polished_gabbro").get().asItem(), STBlocks.GABBRO.getBlock("polished_gabbro_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("polished_gabbro_stairs").get().asItem(), STBlocks.GABBRO.getBlock("polished_gabbro_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("polished_gabbro_slab").get().asItem(), STBlocks.GABBRO.getBlock("polished_gabbro_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("polished_gabbro_wall").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_bricks").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_brick_stairs").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_brick_slab").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_brick_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_brick_wall").get().asItem(), STBlocks.GABBRO.getBlock("chiseled_gabbro_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("chiseled_gabbro_bricks").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_tiles").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_tiles").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_tile_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_tile_stairs").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_tile_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GABBRO.getBlock("gabbro_tile_slab").get().asItem(), STBlocks.GABBRO.getBlock("gabbro_tile_wall").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.BRICK_WALL, STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRAY_BRICKS.getBlock("gray_bricks").get().asItem(), STBlocks.GRAY_BRICKS.getBlock("gray_brick_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRAY_BRICKS.getBlock("gray_brick_stairs").get().asItem(), STBlocks.GRAY_BRICKS.getBlock("gray_brick_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.GRAY_BRICKS.getBlock("gray_brick_slab").get().asItem(), STBlocks.GRAY_BRICKS.getBlock("gray_brick_wall").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.CUT_RED_SANDSTONE_SLAB, STBlocks.ARKOSE.getBlock("arkose").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("arkose").get().asItem(), STBlocks.ARKOSE.getBlock("arkose_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("arkose_stairs").get().asItem(), STBlocks.ARKOSE.getBlock("arkose_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("arkose_slab").get().asItem(), STBlocks.ARKOSE.getBlock("arkose_wall").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("arkose_wall").get().asItem(), STBlocks.ARKOSE.getBlock("cut_arkose").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("cut_arkose").get().asItem(), STBlocks.ARKOSE.getBlock("cut_arkose_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("cut_arkose_slab").get().asItem(), STBlocks.ARKOSE.getBlock("smooth_arkose").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("smooth_arkose").get().asItem(), STBlocks.ARKOSE.getBlock("smooth_arkose_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("smooth_arkose_stairs").get().asItem(), STBlocks.ARKOSE.getBlock("smooth_arkose_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.ARKOSE.getBlock("smooth_arkose_slab").get().asItem(), STBlocks.ARKOSE.getBlock("smooth_arkose_wall").get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.CHAIN, STItems.WOLFRAM_ROD.get().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(Items.DIAMOND_BLOCK, STBlocks.WOLFRAM_BLOCK.get().asItem().getDefaultInstance()));

        building_blocks.add(ItemGroupAddition.create(Items.AMETHYST_BLOCK, STBlocks.AMETHYST.getBlock("cut_amethyst").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETHYST.getBlock("cut_amethyst").get().asItem(), STBlocks.AMETHYST.getBlock("cut_amethyst_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETHYST.getBlock("cut_amethyst_stairs").get().asItem(), STBlocks.AMETHYST.getBlock("cut_amethyst_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETHYST.getBlock("cut_amethyst_slab").get().asItem(), STBlocks.CHISELED_AMETHYST.get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.CHISELED_AMETHYST.get().asItem(), STBlocks.CITRINE_BLOCK.get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.CITRINE_BLOCK.get().asItem(), STBlocks.CITRINE.getBlock("cut_citrine").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.CITRINE.getBlock("cut_citrine").get().asItem(), STBlocks.CITRINE.getBlock("cut_citrine_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.CITRINE.getBlock("cut_citrine_stairs").get().asItem(), STBlocks.CITRINE.getBlock("cut_citrine_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.CITRINE.getBlock("cut_citrine_slab").get().asItem(), STBlocks.CHISELED_CITRINE.get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.CHISELED_CITRINE.get().asItem(), STBlocks.AMETRINE_BLOCK.get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETRINE_BLOCK.get().asItem(), STBlocks.AMETRINE.getBlock("cut_ametrine").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETRINE.getBlock("cut_ametrine").get().asItem(), STBlocks.AMETRINE.getBlock("cut_ametrine_stairs").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETRINE.getBlock("cut_ametrine_stairs").get().asItem(), STBlocks.AMETRINE.getBlock("cut_ametrine_slab").get().asItem().getDefaultInstance()));
        building_blocks.add(ItemGroupAddition.create(STBlocks.AMETRINE.getBlock("cut_ametrine_slab").get().asItem(), STBlocks.CHISELED_AMETRINE.get().asItem().getDefaultInstance()));


        ArrayList<ItemGroupAddition> natural = new ArrayList<>();
        natural.add(ItemGroupAddition.create(Items.RED_SANDSTONE, STBlocks.GRUS.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.GRUS.get().asItem(), STBlocks.ARKOSE.getBlock("arkose").get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.ANDESITE, STBlocks.DACITE.getBlock("dacite").get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.AMETHYST_CLUSTER, STBlocks.CITRINE_BLOCK.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.CITRINE_BLOCK.get().asItem(), STBlocks.BUDDING_CITRINE.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.BUDDING_CITRINE.get().asItem(), STBlocks.SMALL_CITRINE_BUD.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.SMALL_CITRINE_BUD.get().asItem(), STBlocks.MEDIUM_CITRINE_BUD.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.MEDIUM_CITRINE_BUD.get().asItem(), STBlocks.LARGE_CITRINE_BUD.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.LARGE_CITRINE_BUD.get().asItem(), STBlocks.CITRINE_CLUSTER.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.CITRINE_CLUSTER.get().asItem(), STBlocks.AMETRINE_BLOCK.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.AMETRINE_BLOCK.get().asItem(), STBlocks.BUDDING_AMETRINE.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.BUDDING_AMETRINE.get().asItem(), STBlocks.REDSTONE_CRYSTAL_BLOCK.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.REDSTONE_CRYSTAL_BLOCK.get().asItem(), STBlocks.REDSTONE_HEART.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.REDSTONE_HEART.get().asItem(), STBlocks.REDSTONE_BUDS.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.REDSTONE_BUDS.get().asItem(), STBlocks.REDSTONE_CLUSTER.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.CLAY, STBlocks.MARL.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.CHERRY_LOG, STBlocks.ROOTWOOD.getBlock("rootwood_log").get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.ROOTWOOD.getBlock("rootwood_log").get().asItem(), STBlocks.VIRID.getBlock("virid_log").get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.END_STONE, STBlocks.REDSTONE_CRUST.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.REDSTONE_CRUST.get().asItem(), STBlocks.DEEPSLATE_REDSTONE_CRUST.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.DEEPSLATE_DIAMOND_ORE, STBlocks.WOLFRAM_ORE.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.WOLFRAM_ORE.get().asItem(), STBlocks.DEEPSLATE_WOLFRAM_ORE.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.FLOWERING_AZALEA_LEAVES, STBlocks.YELLOW_AZALEA_LEAVES.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.YELLOW_AZALEA_LEAVES.get().asItem(), STBlocks.WHITE_AZALEA_LEAVES.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.CHERRY_SAPLING, STBlocks.ROOTWOOD_ROOTLET.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.FLOWERING_AZALEA, STBlocks.YELLOW_AZALEA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.YELLOW_AZALEA.get().asItem(), STBlocks.WHITE_AZALEA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.PINK_PETALS, STBlocks.PINK_AZALEA_LILIES.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.PINK_AZALEA_LILIES.get().asItem(), STBlocks.YELLOW_AZALEA_LILIES.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.YELLOW_AZALEA_LILIES.get().asItem(), STBlocks.WHITE_AZALEA_LILIES.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.SPORE_BLOSSOM, STBlocks.MOSS_SETAE.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.MOSS_SETAE.get().asItem(), STBlocks.TALL_MOSS_SETAE.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.RAW_GOLD_BLOCK, STBlocks.RAW_WOLFRAM_BLOCK.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.FROGSPAWN, STBlocks.ERYTHMITE_EGGS.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(Items.GLOW_LICHEN, STBlocks.GLOW_ISIDIA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(ItemGroupAdditionType.ADD_BEFORE, Items.PINK_PETALS, STBlocks.GLIMMERING_ROSEBUD.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.GLOW_ISIDIA.get().asItem(), STBlocks.OCHRE_LICHEN.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.OCHRE_LICHEN.get().asItem(), STBlocks.OCHRE_ISIDIA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.OCHRE_ISIDIA.get().asItem(), STBlocks.RUFOUS_LICHEN.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.RUFOUS_LICHEN.get().asItem(), STBlocks.RUFOUS_ISIDIA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.RUFOUS_ISIDIA.get().asItem(), STBlocks.VERDANT_LICHEN.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.VERDANT_LICHEN.get().asItem(), STBlocks.VERDANT_ISIDIA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.VERDANT_ISIDIA.get().asItem(), STBlocks.BICE_LICHEN.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(STBlocks.BICE_LICHEN.get().asItem(), STBlocks.BICE_ISIDIA.get().asItem().getDefaultInstance()));
        natural.add(ItemGroupAddition.create(ItemGroupAdditionType.ADD_BEFORE, Items.LILY_PAD, STBlocks.CONFERVA.get().asItem().getDefaultInstance()));

        ArrayList<ItemGroupAddition> redstone = new ArrayList<>();
        redstone.add(ItemGroupAddition.create(Items.REDSTONE_BLOCK, STBlocks.REDSTONE_CRYSTAL_BLOCK.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(STBlocks.REDSTONE_CRYSTAL_BLOCK.get(), STBlocks.REDSTONE_HEART.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(STBlocks.REDSTONE_HEART.get(), STBlocks.CALIBRATED_REDSTONE_HEART.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.REDSTONE_LAMP, STBlocks.REDSTONE_LANTERN.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.DAYLIGHT_DETECTOR, STBlocks.CALIBRATED_DAYLIGHT_DETECTOR.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.COMPARATOR, STBlocks.REDSTONE_NODE.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.COMPARATOR, STBlocks.STOCHASTOR.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.HONEY_BLOCK, STBlocks.SPARKGEL_BLOCK.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.OBSERVER, STBlocks.MIASMER_HEAD.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.CRAFTER, STBlocks.REDSTONE_BORE.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.TNT, STBlocks.DNT.get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.TNT_MINECART, STItems.DNT_MINECART.get().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.DECORATED_POT, STItems.LEDGERS.get(DyeColor.WHITE).get().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(Items.WAXED_OXIDIZED_COPPER_BULB, STBlocks.GLASS_BULBS.get(null).get().asItem().getDefaultInstance()));
        redstone.add(ItemGroupAddition.create(STItems.LEDGERS.get(DyeColor.WHITE).get(), STBlocks.INVENTORY_NODES.get(DyeColor.WHITE).get().asItem().getDefaultInstance()));
        for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
            if (color != DyeColor.WHITE) {
                redstone.add(ItemGroupAddition.create(STBlocks.INVENTORY_NODES.get(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1)).get(), STItems.LEDGERS.get(color).get().getDefaultInstance()));
                redstone.add(ItemGroupAddition.create(STItems.LEDGERS.get(color).get(), STBlocks.INVENTORY_NODES.get(color).get().asItem().getDefaultInstance()));
            }
        }

        ArrayList<ItemGroupAddition> functional = new ArrayList<>();
        functional.add(ItemGroupAddition.create(Items.REDSTONE_TORCH, STItems.AMETHYST_TORCH.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.AMETHYST_TORCH.get(), STItems.CITRINE_TORCH.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.CITRINE_TORCH.get(), STItems.QUARTZ_TORCH.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.QUARTZ_TORCH.get(), STItems.EMERALD_TORCH.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.EMERALD_TORCH.get(), STItems.LAPIS_TORCH.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.LAPIS_TORCH.get(), STItems.DIAMOND_TORCH.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(Items.SOUL_LANTERN, STBlocks.REDSTONE_LANTERN.get().asItem().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(Items.NOTE_BLOCK, STBlocks.NOTE_CHANNEL.get().asItem().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(Items.BELL, STBlocks.CITRINE_ROSE.get().asItem().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(Items.BAMBOO_HANGING_SIGN, STItems.ROOTWOOD_SIGN.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.ROOTWOOD_SIGN.get(), STItems.ROOTWOOD_HANGING_SIGN.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.ROOTWOOD_HANGING_SIGN.get(), STItems.VIRID_SIGN.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.VIRID_SIGN.get(), STItems.VIRID_HANGING_SIGN.get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(Items.CREEPER_HEAD, STBlocks.MIASMER_HEAD.get().asItem().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(Items.PINK_SHULKER_BOX, STItems.LEDGERS.get(DyeColor.WHITE).get().getDefaultInstance()));
        functional.add(ItemGroupAddition.create(STItems.LEDGERS.get(DyeColor.WHITE).get(), STBlocks.INVENTORY_NODES.get(DyeColor.WHITE).get().asItem().getDefaultInstance()));
        for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
            if (color != DyeColor.WHITE) {
                functional.add(ItemGroupAddition.create(STBlocks.INVENTORY_NODES.get(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1)).get(), STItems.LEDGERS.get(color).get().getDefaultInstance()));
                functional.add(ItemGroupAddition.create(STItems.LEDGERS.get(color).get(), STBlocks.INVENTORY_NODES.get(color).get().asItem().getDefaultInstance()));
            }
        }
        functional.add(ItemGroupAddition.create(STBlocks.INVENTORY_NODES.get(STRegistryHelp.VANILLA_DYES.getLast()).get().asItem(), STBlocks.GLASS_BULBS.get(STRegistryHelp.VANILLA_DYES.getFirst()).get().asItem().getDefaultInstance()));
        for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
            if (color != DyeColor.WHITE) {
                functional.add(ItemGroupAddition.create(STBlocks.GLASS_BULBS.get(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1)).get(), STBlocks.GLASS_BULBS.get(color).get().asItem().getDefaultInstance()));
            }
        }

        ArrayList<ItemGroupAddition> colored = new ArrayList<>();
        colored.add(ItemGroupAddition.create(Items.PINK_GLAZED_TERRACOTTA, STBlocks.GLAZED_MARLSTONE.get(DyeColor.WHITE).get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(Items.PINK_GLAZED_TERRACOTTA, STBlocks.MARLSTONE.getBlock("marlstone").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone").get(), STBlocks.MARLSTONE.getBlock("marlstone_stairs").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_stairs").get(), STBlocks.MARLSTONE.getBlock("marlstone_slab").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_slab").get(), STBlocks.MARLSTONE.getBlock("marlstone_wall").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_wall").get(), STBlocks.MARLSTONE.getBlock("marlstone_bricks").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_bricks").get(), STBlocks.MARLSTONE.getBlock("marlstone_brick_stairs").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_brick_stairs").get(), STBlocks.MARLSTONE.getBlock("marlstone_brick_slab").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_brick_slab").get(), STBlocks.MARLSTONE.getBlock("marlstone_brick_wall").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.MARLSTONE.getBlock("marlstone_brick_wall").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_stairs").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_stairs").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_slab").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_slab").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_wall").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_wall").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_bricks").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_bricks").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_brick_stairs").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_brick_stairs").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_brick_slab").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_brick_slab").get(), STBlocks.DYED_MARLSTONE.get(DyeColor.WHITE).getBlock(DyeColor.WHITE.getName() + "_marlstone_brick_wall").get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(Items.TINTED_GLASS, STBlocks.LUCENT_GLASS.get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(Items.GLASS_PANE, STBlocks.LUCENT_GLASS_PANE.get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(Items.PINK_STAINED_GLASS_PANE, STBlocks.GLASS_BULBS.get(null).get().asItem().getDefaultInstance()));
        colored.add(ItemGroupAddition.create(STBlocks.GLASS_BULBS.get(null).get().asItem(), STBlocks.GLASS_BULBS.get(DyeColor.WHITE).get().asItem().getDefaultInstance()));
        for (DyeColor color : STRegistryHelp.VANILLA_DYES) {
            if (color != DyeColor.WHITE) {
                colored.add(ItemGroupAddition.create(STBlocks.GLASS_BULBS.get(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1)).get(), STBlocks.GLASS_BULBS.get(color).get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1)).getBlock(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1).getName() + "_marlstone_brick_wall").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_stairs").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_stairs").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_slab").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_slab").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_wall").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_wall").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_bricks").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_bricks").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_stairs").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_stairs").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_slab").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_slab").get(), STBlocks.DYED_MARLSTONE.get(color).getBlock(color.getName() + "_marlstone_brick_wall").get().asItem().getDefaultInstance()));
                colored.add(ItemGroupAddition.create(STBlocks.GLAZED_MARLSTONE.get(STRegistryHelp.VANILLA_DYES.get(STRegistryHelp.VANILLA_DYES.indexOf(color) - 1)).get(), STBlocks.GLAZED_MARLSTONE.get(color).get().asItem().getDefaultInstance()));
            }
        }

        ArrayList<ItemGroupAddition> tools = new ArrayList<>();
        tools.add(ItemGroupAddition.create(Items.DIAMOND_HOE, STItems.WOLFRAM_SHOVEL.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.WOLFRAM_SHOVEL.get(), STItems.WOLFRAM_PICKAXE.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.WOLFRAM_PICKAXE.get(), STItems.WOLFRAM_AXE.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.WOLFRAM_AXE.get(), STItems.WOLFRAM_HOE.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(Items.SHEARS, STItems.THROWING_PICK.get().asItem().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(Items.COMPASS, STItems.TRANSPONDER_COMPASS.get().asItem().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(Items.CLOCK, STItems.STOPWATCH.get().asItem().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(Items.SPYGLASS, citrineSpecs()));
        tools.add(ItemGroupAddition.create(Items.CHERRY_CHEST_BOAT, STItems.ROOTWOOD_BOAT.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.ROOTWOOD_BOAT.get(), STItems.ROOTWOOD_CHEST_BOAT.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.ROOTWOOD_CHEST_BOAT.get(), STItems.VIRID_BOAT.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.VIRID_BOAT.get(), STItems.VIRID_CHEST_BOAT.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(Items.TNT_MINECART, STItems.PINK_AZALEA_CROWN.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(Items.TNT_MINECART, STItems.DNT_MINECART.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.PINK_AZALEA_CROWN.get(), STItems.YELLOW_AZALEA_CROWN.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.YELLOW_AZALEA_CROWN.get(), STItems.WHITE_AZALEA_CROWN.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(ItemGroupAdditionType.ADD_BEFORE, Items.MUSIC_DISC_PIGSTEP, STItems.MUSIC_DISC_JELJAMSTRA.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.MUSIC_DISC_JELJAMSTRA.get(), STItems.MUSIC_DISC_CHALCOGEN.get().getDefaultInstance()));
        tools.add(ItemGroupAddition.create(STItems.MUSIC_DISC_CHALCOGEN.get(), STItems.MUSIC_DISC_KRYSTELLE.get().getDefaultInstance()));

        ArrayList<ItemGroupAddition> combat = new ArrayList<>();
        combat.add(ItemGroupAddition.create(Items.DIAMOND_SWORD, STItems.WOLFRAM_SWORD.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(Items.DIAMOND_AXE, STItems.WOLFRAM_AXE.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(Items.MACE, STItems.WOLFRAM_ROD.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(Items.DIAMOND_BOOTS, STItems.WOLFRAM_HELMET.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(STItems.WOLFRAM_HELMET.get(), STItems.WOLFRAM_CHESTPLATE.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(STItems.WOLFRAM_CHESTPLATE.get(), STItems.WOLFRAM_LEGGINGS.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(STItems.WOLFRAM_LEGGINGS.get(), STItems.WOLFRAM_BOOTS.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(Items.WIND_CHARGE, STItems.THROWING_PICK.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(Items.ARROW, STItems.SPARKGEL_ARROW.get().getDefaultInstance()));
        combat.add(ItemGroupAddition.create(Items.SHIELD, STItems.BULWARK.get().getDefaultInstance()));


        ArrayList<ItemGroupAddition> food = new ArrayList<>();
        food.add(ItemGroupAddition.create(Items.BEETROOT, STItems.ROOT_FRUIT.get().asItem().getDefaultInstance()));
        food.add(ItemGroupAddition.create(STItems.ROOT_FRUIT.get(), STItems.GOLDEN_ROOT_FRUIT.get().asItem().getDefaultInstance()));
        for (Holder<Potion> potion : BuiltInRegistries.POTION.holders().toList()) {
            food.add(ItemGroupAddition.create(ItemGroupAdditionType.ADD_BEFORE, Items.LINGERING_POTION, PotionContents.createItemStack(STItems.BILLOWING_POTION.get(), potion)));
        }

        ArrayList<ItemGroupAddition> ingredients = new ArrayList<>();
        ingredients.add(ItemGroupAddition.create(Items.RAW_GOLD, STItems.RAW_WOLFRAM.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.GOLD_NUGGET, STItems.WOLFRAM_NUGGET.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.AMETHYST_SHARD, STItems.CITRINE_SHARD.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.GOLD_INGOT, STItems.WOLFRAM_INGOT.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.ARMADILLO_SCUTE, STItems.ANTENNA.get().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.SLIME_BALL, STItems.SPARKGEL.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.CLAY_BALL, STItems.MARL_BALL.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.BRICK, STItems.GRAY_BRICK.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(ItemGroupAdditionType.ADD_BEFORE, Items.DRAGON_BREATH, STItems.REDRIFT_BOTTLE.get().asItem().getDefaultInstance()));
        ingredients.add(ItemGroupAddition.create(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get().asItem().getDefaultInstance()));

        ArrayList<ItemGroupAddition> spawn_eggs = new ArrayList<>();
        spawn_eggs.add(ItemGroupAddition.create(Items.ENDERMITE_SPAWN_EGG, STItems.ERYTHMITE_SPAWN_EGG.get().asItem().getDefaultInstance()));
        spawn_eggs.add(ItemGroupAddition.create(Items.MAGMA_CUBE_SPAWN_EGG, STItems.MIASMER_SPAWN_EGG.get().asItem().getDefaultInstance()));
        spawn_eggs.add(ItemGroupAddition.create(Items.SNOW_GOLEM_SPAWN_EGG, STItems.SPARKSLIME_SPAWN_EGG.get().asItem().getDefaultInstance()));

        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("building_blocks")), building_blocks);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("redstone_blocks")), redstone);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("functional_blocks")), functional);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("colored_blocks")), colored);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("tools_and_utilities")), tools);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("natural_blocks")), natural);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("combat")), combat);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("food_and_drinks")), food);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("ingredients")), ingredients);
        NLServices.REGISTRY.addItemsToItemGroup(ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("spawn_eggs")), spawn_eggs);
    }

    private static void generatePotionEffectTypes(CreativeModeTab.Output output, HolderLookup<Potion> potions, Item item, FeatureFlagSet requiredFeatures) {
        potions.listElements().filter((p_337926_) -> p_337926_.value().isEnabled(requiredFeatures)).map((p_330083_) -> PotionContents.createItemStack(item, p_330083_)).forEach(output::accept);
    }
}