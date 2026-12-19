package net.hecco.subterrous.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.trigger.*;
import net.hecco.subterrous.registry.content.STBiomes;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderOwner;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class STAdvancementProvider extends FabricAdvancementProvider {
    public STAdvancementProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.THROWING_PICK.get()),
                        Component.translatable("advancement.subterrous.root"),
                        Component.translatable("advancement.subterrous.root.description"), Optional.of(ResourceLocation.parse("minecraft:textures/block/deepslate.png")), AdvancementType.TASK,
                        false,
                        false,
                        false))
                .addCriterion("go_mining", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(ItemTags.PICKAXES)))
                .addCriterion("go_pih", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(STItems.THROWING_PICK.get())))
                .requirements(AdvancementRequirements.anyOf(List.of("go_mining", "go_pih")))
                .save(consumer, Subterrous.MOD_ID + ":root");

        //ROOTWOOD
        AdvancementHolder enter_rootwood_thicket = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.ROOTWOOD_ROOTLET.get()),
                        Component.translatable("advancement.subterrous.enter_rootwood_thicket"),
                        Component.translatable("advancement.subterrous.enter_rootwood_thicket.description"), Optional.empty(), AdvancementType.GOAL,
                        true,
                        true,
                        false))
                .parent(root)
                .addCriterion("rootwood_thicket", PlayerTrigger.TriggerInstance.located(LocationPredicate.Builder.inBiome(Holder.Reference.createStandAlone(new HolderOwner<Biome>() {
                    @Override
                    public boolean canSerializeIn(HolderOwner<Biome> owner) {
                        return true;
                    }
                }, STBiomes.ROOTWOOD_THICKET))))
                .save(consumer, Subterrous.MOD_ID + ":enter_rootwood_thicket");

        AdvancementHolder obtain_root_fruit = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.ROOT_FRUIT.get()),
                        Component.translatable("advancement.subterrous.obtain_root_fruit"),
                        Component.translatable("advancement.subterrous.obtain_root_fruit.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(enter_rootwood_thicket)
                .addCriterion("obtain_root_fruit", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.ROOT_FRUIT.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_root_fruit");

        AdvancementHolder eat_golden_root_fruit = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.GOLDEN_ROOT_FRUIT.get()),
                        Component.translatable("advancement.subterrous.eat_golden_root_fruit"),
                        Component.translatable("advancement.subterrous.eat_golden_root_fruit.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_root_fruit)
                .addCriterion("eat_golden_root_fruit", ConsumeItemTrigger.TriggerInstance.usedItem(STItems.GOLDEN_ROOT_FRUIT.get()))
                .save(consumer, Subterrous.MOD_ID + ":eat_golden_root_fruit");

        //WOLFRAM
        AdvancementHolder obtain_raw_wolfram = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.RAW_WOLFRAM.get()),
                        Component.translatable("advancement.subterrous.obtain_raw_wolfram"),
                        Component.translatable("advancement.subterrous.obtain_raw_wolfram.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(root)
                .addCriterion("obtain_raw_wolfram", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.RAW_WOLFRAM.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_raw_wolfram");
        AdvancementHolder wolfram_armor = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.WOLFRAM_CHESTPLATE.get()),
                        Component.translatable("advancement.subterrous.wolfram_armor"),
                        Component.translatable("advancement.subterrous.wolfram_armor.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_raw_wolfram)
                .addCriterion("wolfram_armor", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.WOLFRAM_HELMET.get(), STItems.WOLFRAM_CHESTPLATE.get(), STItems.WOLFRAM_LEGGINGS.get(), STItems.WOLFRAM_BOOTS.get()))
                .save(consumer, Subterrous.MOD_ID + ":wolfram_armor");
        AdvancementHolder mine_obsidian_with_wolfram_pickaxe = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.WOLFRAM_PICKAXE.get()),
                        Component.translatable("advancement.subterrous.mine_obsidian_with_wolfram_pickaxe"),
                        Component.translatable("advancement.subterrous.mine_obsidian_with_wolfram_pickaxe.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_raw_wolfram)
                .addCriterion("mine_obsidian_with_wolfram_pickaxe", NegateHardnessTrigger.TriggerInstance.negatesHardness(Blocks.OBSIDIAN))
                .save(consumer, Subterrous.MOD_ID + ":mine_obsidian_with_wolfram_pickaxe");
        AdvancementHolder obtain_bulwark = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.BULWARK.get()),
                        Component.translatable("advancement.subterrous.obtain_bulwark"),
                        Component.translatable("advancement.subterrous.obtain_bulwark.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_raw_wolfram)
                .addCriterion("obtain_bulwark", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.BULWARK.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_bulwark");
        AdvancementHolder bash_bulwark = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.BULWARK.get()),
                        Component.translatable("advancement.subterrous.bash_bulwark"),
                        Component.translatable("advancement.subterrous.bash_bulwark.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_bulwark)
                .addCriterion("bash_bulwark", BulwarkBashTrigger.TriggerInstance.bash(3))
                .save(consumer, Subterrous.MOD_ID + ":bash_bulwark");

        //CITRINE
        AdvancementHolder obtain_geode_crystals = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.CITRINE_SHARD.get()),
                        Component.translatable("advancement.subterrous.obtain_geode_crystals"),
                        Component.translatable("advancement.subterrous.obtain_geode_crystals.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(root)
                .addCriterion("obtain_amethyst", InventoryChangeTrigger.TriggerInstance.hasItems(Items.AMETHYST_SHARD))
                .addCriterion("obtain_citrine", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.CITRINE_SHARD.get()))
                .requirements(AdvancementRequirements.Strategy.AND)
                .save(consumer, Subterrous.MOD_ID + ":obtain_geode_crystals");

        AdvancementHolder obtain_citrine_spectacles = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.CITRINE_SPECTACLES.get()),
                        Component.translatable("advancement.subterrous.obtain_citrine_spectacles"),
                        Component.translatable("advancement.subterrous.obtain_citrine_spectacles.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_geode_crystals)
                .addCriterion("obtain_citrine_spectacles", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.CITRINE_SPECTACLES.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_citrine_spectacles");

        AdvancementHolder obtain_glimmering_rosebud = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.GLIMMERING_ROSEBUD.get()),
                        Component.translatable("advancement.subterrous.obtain_glimmering_rosebud"),
                        Component.translatable("advancement.subterrous.obtain_glimmering_rosebud.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_geode_crystals)
                .addCriterion("obtain_glimmering_rosebud", InventoryChangeTrigger.TriggerInstance.hasItems(STBlocks.GLIMMERING_ROSEBUD.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_glimmering_rosebud");

        AdvancementHolder obtain_citrine_rose = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.CITRINE_ROSE.get()),
                        Component.translatable("advancement.subterrous.obtain_citrine_rose"),
                        Component.translatable("advancement.subterrous.obtain_citrine_rose.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_glimmering_rosebud)
                .addCriterion("obtain_citrine_rose", InventoryChangeTrigger.TriggerInstance.hasItems(STBlocks.CITRINE_ROSE.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_citrine_rose");

        AdvancementHolder use_citrine_rose = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.CITRINE_ROSE.get()),
                        Component.translatable("advancement.subterrous.use_citrine_rose"),
                        Component.translatable("advancement.subterrous.use_citrine_rose.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_citrine_rose)
                .addCriterion("use_citrine_rose", UseCitrineRoseTrigger.TriggerInstance.use())
                .save(consumer, Subterrous.MOD_ID + ":use_citrine_rose");

        AdvancementHolder obtain_ametrine = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.BUDDING_AMETRINE.get()),
                        Component.translatable("advancement.subterrous.obtain_ametrine"),
                        Component.translatable("advancement.subterrous.obtain_ametrine.description"), Optional.empty(), AdvancementType.CHALLENGE,
                        true,
                        true,
                        false))
                .parent(obtain_geode_crystals)
                .addCriterion("obtain_ametrine", InventoryChangeTrigger.TriggerInstance.hasItems(STBlocks.AMETRINE_BLOCK.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_ametrine");

        //REDSTONE
        AdvancementHolder enter_redstone_caves = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.REDSTONE_CRYSTAL_BLOCK.get()),
                        Component.translatable("advancement.subterrous.enter_redstone_caves"),
                        Component.translatable("advancement.subterrous.enter_redstone_caves.description"), Optional.empty(), AdvancementType.GOAL,
                        true,
                        true,
                        false))
                .parent(root)
                .addCriterion("redstone_caves", PlayerTrigger.TriggerInstance.located(LocationPredicate.Builder.inBiome(Holder.Reference.createStandAlone(new HolderOwner<Biome>() {
                    @Override
                    public boolean canSerializeIn(HolderOwner<Biome> owner) {
                        return true;
                    }
                }, STBiomes.REDSTONE_CAVES))))
                .save(consumer, Subterrous.MOD_ID + ":enter_redstone_caves");

        AdvancementHolder breed_erythmites = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.ANTENNA.get()),
                        Component.translatable("advancement.subterrous.breed_erythmites"),
                        Component.translatable("advancement.subterrous.breed_erythmites.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(enter_redstone_caves)
                .addCriterion("breed_erythmites", BredAnimalsTrigger.TriggerInstance.bredAnimals(Optional.of(EntityPredicate.Builder.entity().of(STEntities.ERYTHMITE.get()).build()), Optional.of(EntityPredicate.Builder.entity().of(STEntities.ERYTHMITE.get()).build()), Optional.empty()))
                .save(consumer, Subterrous.MOD_ID + ":breed_erythmites");

        AdvancementHolder place_erythmite_eggs_on_redstone = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.ERYTHMITE_EGGS.get()),
                        Component.translatable("advancement.subterrous.place_erythmite_eggs_on_redstone"),
                        Component.translatable("advancement.subterrous.place_erythmite_eggs_on_redstone.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(breed_erythmites)
                .addCriterion("relocate", RelocateErythmiteEggsTrigger.TriggerInstance.use())
                .save(consumer, Subterrous.MOD_ID + ":place_erythmite_eggs_on_redstone");
        AdvancementHolder obtain_antenna = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.ANTENNA.get()),
                        Component.translatable("advancement.subterrous.obtain_antenna"),
                        Component.translatable("advancement.subterrous.obtain_antenna.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(breed_erythmites)
                .addCriterion("obtain_antenna", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.ANTENNA.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_antenna");
        AdvancementHolder correctly_place_redstone_nodes = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.REDSTONE_NODE.get()),
                        Component.translatable("advancement.subterrous.correctly_place_redstone_nodes"),
                        Component.translatable("advancement.subterrous.correctly_place_redstone_nodes.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_antenna)
                .addCriterion("correctly_place_redstone_nodes", PlaceRedstoneNodesTrigger.TriggerInstance.use())
                .save(consumer, Subterrous.MOD_ID + ":correctly_place_redstone_nodes");
        AdvancementHolder obtain_redrift_bottle = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.REDRIFT_BOTTLE.get()),
                        Component.translatable("advancement.subterrous.obtain_redrift_bottle"),
                        Component.translatable("advancement.subterrous.obtain_redrift_bottle.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(enter_redstone_caves)
                .addCriterion("obtain_redrift_bottle", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.REDRIFT_BOTTLE.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_redrift_bottle");
        AdvancementHolder obtain_billowing_potion = Advancement.Builder.advancement()
                .display(new DisplayInfo(PotionContents.createItemStack(STItems.BILLOWING_POTION.get(), Potions.WATER),
                        Component.translatable("advancement.subterrous.obtain_billowing_potion"),
                        Component.translatable("advancement.subterrous.obtain_billowing_potion.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_redrift_bottle)
                .addCriterion("obtain_billowing_potion", InventoryChangeTrigger.TriggerInstance.hasItems(STItems.BILLOWING_POTION.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_billowing_potion");
        AdvancementHolder obtain_miasmer_head = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.MIASMER_HEAD.get()),
                        Component.translatable("advancement.subterrous.obtain_miasmer_head"),
                        Component.translatable("advancement.subterrous.obtain_miasmer_head.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_redrift_bottle)
                .addCriterion("obtain_miasmer_head", DecapitateMiasmerTrigger.TriggerInstance.use())
                .save(consumer, Subterrous.MOD_ID + ":obtain_miasmer_head");
        AdvancementHolder summon_miasmer = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.MIASMER_HEAD.get()),
                        Component.translatable("advancement.subterrous.summon_miasmer"),
                        Component.translatable("advancement.subterrous.summon_miasmer.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_miasmer_head)
                .addCriterion("summon_miasmer", SummonedEntityTrigger.TriggerInstance.summonedEntity(EntityPredicate.Builder.entity().of(STEntities.MIASMER.get())))
                .save(consumer, Subterrous.MOD_ID + ":summon_miasmer");

        AdvancementHolder avoid_sparkslime_attack = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.SPARKGEL.get()),
                        Component.translatable("advancement.subterrous.avoid_sparkslime_attack"),
                        Component.translatable("advancement.subterrous.avoid_sparkslime_attack.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(enter_redstone_caves)
                .addCriterion("avoid_sparkslime_attack", AvoidSparkslimeAttackTrigger.TriggerInstance.avoidSparkslime())
                .save(consumer, Subterrous.MOD_ID + ":avoid_sparkslime_attack");
        AdvancementHolder obtain_redstone_bore = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.REDSTONE_BORE.get()),
                        Component.translatable("advancement.subterrous.obtain_redstone_bore"),
                        Component.translatable("advancement.subterrous.obtain_redstone_bore.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(avoid_sparkslime_attack)
                .addCriterion("obtain_redstone_bore", InventoryChangeTrigger.TriggerInstance.hasItems(STBlocks.REDSTONE_BORE.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_redstone_bore");
        AdvancementHolder open_ledger = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.LEDGERS.get(DyeColor.LIME).get()),
                        Component.translatable("advancement.subterrous.open_ledger"),
                        Component.translatable("advancement.subterrous.open_ledger.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_antenna)
                .addCriterion("open_ledger", LedgerTrigger.TriggerInstance.openLedger(Optional.of(1)))
                .save(consumer, Subterrous.MOD_ID + ":open_ledger");
        AdvancementHolder open_ledger_with_many_nodes = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.INVENTORY_NODES.get(DyeColor.MAGENTA).get()),
                        Component.translatable("advancement.subterrous.open_ledger_with_many_nodes"),
                        Component.translatable("advancement.subterrous.open_ledger_with_many_nodes.description"), Optional.empty(), AdvancementType.CHALLENGE,
                        true,
                        true,
                        false))
                .parent(open_ledger)
                .addCriterion("open_ledger_with_many_nodes", LedgerTrigger.TriggerInstance.openLedger(Optional.empty(), Optional.of(16)))
                .save(consumer, Subterrous.MOD_ID + ":open_ledger_with_many_nodes");

        //MISC
        AdvancementHolder obtain_note_channel = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.NOTE_CHANNEL.get()),
                        Component.translatable("advancement.subterrous.obtain_note_channel"),
                        Component.translatable("advancement.subterrous.obtain_note_channel.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_geode_crystals)
                .addCriterion("obtain_note_channel", InventoryChangeTrigger.TriggerInstance.hasItems(STBlocks.NOTE_CHANNEL.get()))
                .save(consumer, Subterrous.MOD_ID + ":obtain_note_channel");

        AdvancementHolder play_long_note = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STBlocks.NOTE_CHANNEL.get()),
                        Component.translatable("advancement.subterrous.play_long_note"),
                        Component.translatable("advancement.subterrous.play_long_note.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(obtain_note_channel)
                .addCriterion("play_long_note", PlayNoteChannelTrigger.TriggerInstance.playNote(20))
                .save(consumer, Subterrous.MOD_ID + ":play_long_note");

        AdvancementHolder clad_tool = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get()),
                        Component.translatable("advancement.subterrous.clad_tool"),
                        Component.translatable("advancement.subterrous.clad_tool.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(root)
                .addCriterion("amethyst", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("amethyst_tool_cladding_smithing")))
                .addCriterion("echo_shard", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("echo_shard_tool_cladding_smithing")))
                .addCriterion("emerald", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("emerald_tool_cladding_smithing")))
                .addCriterion("citrine", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("citrine_tool_cladding_smithing")))
                .addCriterion("lapis", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("lapis_tool_cladding_smithing")))
                .addCriterion("redstone", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("redstone_tool_cladding_smithing")))
                .addCriterion("quartz", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("quartz_tool_cladding_smithing")))
                .requirements(AdvancementRequirements.anyOf(List.of("amethyst", "echo_shard", "emerald", "citrine", "lapis", "redstone", "quartz")))
                .save(consumer, Subterrous.MOD_ID + ":clad_tool");

        AdvancementHolder clad_tools_with_all_materials = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get()),
                        Component.translatable("advancement.subterrous.clad_tools_with_all_materials"),
                        Component.translatable("advancement.subterrous.clad_tools_with_all_materials.description"), Optional.empty(), AdvancementType.CHALLENGE,
                        true,
                        true,
                        false))
                .parent(clad_tool)
                .addCriterion("amethyst", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("amethyst_tool_cladding_smithing")))
                .addCriterion("echo_shard", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("echo_shard_tool_cladding_smithing")))
                .addCriterion("emerald", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("emerald_tool_cladding_smithing")))
                .addCriterion("citrine", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("citrine_tool_cladding_smithing")))
                .addCriterion("lapis", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("lapis_tool_cladding_smithing")))
                .addCriterion("redstone", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("redstone_tool_cladding_smithing")))
                .addCriterion("quartz", RecipeCraftedTrigger.TriggerInstance.craftedItem(Subterrous.id("quartz_tool_cladding_smithing")))
                .requirements(AdvancementRequirements.allOf(List.of("amethyst", "echo_shard", "emerald", "citrine", "lapis", "redstone", "quartz")))
                .save(consumer, Subterrous.MOD_ID + ":clad_tools_with_all_materials");

        AdvancementHolder throw_throwing_pick_above = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.THROWING_PICK.get()),
                        Component.translatable("advancement.subterrous.throw_throwing_pick_above"),
                        Component.translatable("advancement.subterrous.throw_throwing_pick_above.description"), Optional.empty(), AdvancementType.TASK,
                        true,
                        true,
                        false))
                .parent(root)
                .addCriterion("throw_throwing_pick_above", ThrowingPickTrigger.TriggerInstance.unique(false, true, 6, true))
                .save(consumer, Subterrous.MOD_ID + ":throw_throwing_pick_above");

        AdvancementHolder throw_throwing_pick_far = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.THROWING_PICK.get()),
                        Component.translatable("advancement.subterrous.throw_throwing_pick_far"),
                        Component.translatable("advancement.subterrous.throw_throwing_pick_far.description"), Optional.empty(), AdvancementType.CHALLENGE,
                        true,
                        true,
                        false))
                .parent(throw_throwing_pick_above)
                .addCriterion("throw_throwing_pick_far", ThrowingPickTrigger.TriggerInstance.unique(false, true, 20, false))
                .save(consumer, Subterrous.MOD_ID + ":throw_throwing_pick_far");

        AdvancementHolder throw_throwing_pick_at_entity_which_then_mines_a_block = Advancement.Builder.advancement()
                .display(new DisplayInfo(new ItemStack(STItems.THROWING_PICK.get()),
                        Component.translatable("advancement.subterrous.throw_throwing_pick_at_entity_which_then_mines_a_block"),
                        Component.translatable("advancement.subterrous.throw_throwing_pick_at_entity_which_then_mines_a_block.description"), Optional.empty(), AdvancementType.CHALLENGE,
                        true,
                        true,
                        false))
                .parent(throw_throwing_pick_above)
                .addCriterion("throw_throwing_pick_at_entity_which_then_mines_a_block", ThrowingPickTrigger.TriggerInstance.unique(true, true, 0, false))
                .save(consumer, Subterrous.MOD_ID + ":throw_throwing_pick_at_entity_which_then_mines_a_block");
    }
}
