package net.hecco.subterrous.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.hecco.nexuslib.datagen.NLLanguageProvider;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class STLangProvider extends NLLanguageProvider {
    public STLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(Subterrous.MOD_ID, dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {

        generate(translationBuilder, "itemgroup.subterrous", "Subterrous");
        generate(translationBuilder, "itemgroup.subterrous_compatibility", "Subterrous Compatibility");
//        generate(translationBuilder, "block.subterrous.note_channel.none", "Normal");
//        generate(translationBuilder, "block.subterrous.note_channel.vibrato", "Vibrato");
//        generate(translationBuilder, "block.subterrous.note_channel.pitch_shift_up", "Raise Pitch");
//        generate(translationBuilder, "block.subterrous.note_channel.pitch_shift_down", "Lower Pitch");
        generate(translationBuilder, "effect.subterrous.red_fever", "Red Fever");
        generate(translationBuilder, "entity.subterrous.erythmite", "Erythmite");
        generate(translationBuilder, "entity.subterrous.sparkslime", "Sparkslime");
        generate(translationBuilder, "entity.subterrous.miasmer", "Miasmer");
        generate(translationBuilder, "entity.subterrous.dnt", "Primed DNT");
        generate(translationBuilder, "entity.subterrous.dnt_minecart", "Minecart with DNT");
        generate(translationBuilder, "entity.subterrous.sparkgel_arrow", "Sparkgel Arrow");
        generate(translationBuilder, "entity.subterrous.throwing_pick", "Throwing Pick");
        generate(translationBuilder, "entity.subterrous.large_effect_cloud", "Large Effect Cloud");
        generate(translationBuilder, "entity.subterrous.redrift_cloud", "Redrift Cloud");
        generate(translationBuilder, "entity.subterrous.bulwark", "Bulwark");
        generate(translationBuilder, "subtitles.subterrous.block.note_channel.note", "Note Channel plays");
        generate(translationBuilder, "subtitles.subterrous.block.redstone_bore.charge", "Redstone Bore fills");
        generate(translationBuilder, "subtitles.subterrous.block.redstone_bore.succeed", "Redstone Bore fires");
        generate(translationBuilder, "subtitles.subterrous.block.redstone_bore.fail", "Redstone Bore failed");
        generate(translationBuilder, "subtitles.subterrous.redstone_heart.ambient", "Redstone Heart thrums");
        generate(translationBuilder, "subtitles.subterrous.erythmite.ambient", "Erythmite chirps");
        generate(translationBuilder, "subtitles.subterrous.erythmite.hurt", "Erythmite hurts");
        generate(translationBuilder, "subtitles.subterrous.erythmite.step", "Erythmite steps");
        generate(translationBuilder, "subtitles.subterrous.miasmer.ambient", "Miasmer murmurs");
        generate(translationBuilder, "subtitles.subterrous.miasmer.release_redrift", "Miasmer discharges redrift");
        generate(translationBuilder, "subtitles.subterrous.miasmer_head.release_redrift", "Miasmer Head discharges");
        generate(translationBuilder, "subtitles.subterrous.entity.throwing_pick.throw", "Throwing Pick flies");
        generate(translationBuilder, "subtitles.subterrous.entity.throwing_pick.hit", "Throwing Pick twangs");
        generate(translationBuilder, "subtitles.subterrous.entity.throwing_pick.break", "Throwing Pick shatters");
        generate(translationBuilder, "subtitles.subterrous.sparkslime.hurt", "Sparkslime hurts");
        generate(translationBuilder, "subtitles.subterrous.sparkslime.death", "Sparkslime dies");
        generate(translationBuilder, "subtitles.subterrous.sparkslime.squish", "Sparkslime squishes");
        generate(translationBuilder, "subtitles.subterrous.sparkslime.leap", "Sparkslime leaps");
        generate(translationBuilder, "subtitles.subterrous.sparkslime.attack", "Sparkslime attacks");
        generate(translationBuilder, "subtitles.subterrous.dnt.release_redrift", "DNT discharges");
        generate(translationBuilder, "subtitles.subterrous.ledger.use", "Ledger closes");
        generate(translationBuilder, "subtitles.subterrous.wolfram_pipe.hit", "Wolfram Rod clangs");
        generate(translationBuilder, "subtitles.subterrous.wolfram_pipe.fall", "Wolfram Rod falls");
        generate(translationBuilder, "subtitles.subterrous.bulwark.bash", "Bulwark bashes");
        generate(translationBuilder, "subtitles.subterrous.inventory_node.ping", "Inventory Node clicks");
        generate(translationBuilder, "subtitles.subterrous.citrine_rose.ignite", "Citrine Rose radiates");
        generate(translationBuilder, "subtitles.subterrous.equip_wolfram", "Wolfram armor clangs");
        generate(translationBuilder, "subtitles.subterrous.erythmite.lay_eggs", "Erythmite lays eggs");
        generate(translationBuilder, "subtitles.subterrous.erythmite_eggs.grow", "Erythmite Eggs invigorate");
        generate(translationBuilder, "subtitles.subterrous.erythmite_eggs.hatch", "Erythmite Eggs hatch");
        generate(translationBuilder, "subtitles.subterrous.sparkgel_explosion", "Sparkgel explodes");
        generate(translationBuilder, "subtitles.subterrous.miasmer.hurt", "Miasmer hurts");
        generate(translationBuilder, "subtitles.subterrous.miasmer.death", "Miasmer dies");
        generate(translationBuilder, "subtitles.subterrous.dnt.primed", "DNT fizzes");
        generate(translationBuilder, "subtitles.subterrous.stochastor.click", "Stochastor clicks");
        generate(translationBuilder, "subtitles.subterrous.stopwatch.click", "Stopwatch clicks");
        generate(translationBuilder, "subtitles.subterrous.stopwatch.tick", "Stopwatch ticks");
        generate(translationBuilder, "subtitles.subterrous.transponder_compass.link", "Transponder Compasses link");
        generate(translationBuilder, "subtitles.subterrous.transponder_compass.unlink", "Transponder Compasses unlink");
        generate(translationBuilder, "subtitles.subterrous.transponder_compass.equip", "Transponder Compasses attaches");
        generate(translationBuilder, "subtitles.subterrous.transponder_compass.unequip", "Transponder Compasses detaches");
        generate(translationBuilder, "subtitles.subterrous.glass_bulb.activate", "Glass Bulb flicks on");
        generate(translationBuilder, "subtitles.subterrous.glass_bulb.ambient", "Buzzing");
        generate(translationBuilder, "subtitles.subterrous.bulwark.bash_readies", "Bulwark is ready to bash");
        generate(translationBuilder, "subtitles.subterrous.bulwark.pull_up", "Bulwark deploys");
        generate(translationBuilder, "subtitles.subterrous.bulwark.hoist", "Bulwark hoists");
        generate(translationBuilder, "subtitles.subterrous.bulwark.equip", "Bulwark equips");
        generate(translationBuilder, "subtitles.subterrous.redstone_heart.pulse", "Redstone surges");
        generate(translationBuilder, "subtitles.subterrous.redstone_arc", "Arcing power");
        generate(translationBuilder, STItems.ROOT_FRUIT.get(), "Root Fruit");
        generate(translationBuilder, STItems.VIRID_CHEST_BOAT.get(), "Virid Boat with Chest");
        generate(translationBuilder, STBlocks.NOTE_CHANNEL_BASE.get(), "Note Channel");
        generate(translationBuilder, STBlocks.CITRINE_BLOCK.get(), "Block of Citrine");
        generate(translationBuilder, STBlocks.AMETRINE_BLOCK.get(), "Block of Ametrine");
        generate(translationBuilder, STBlocks.WOLFRAM_BLOCK.get(), "Block of Wolfram");
        generate(translationBuilder, STBlocks.RAW_WOLFRAM_BLOCK.get(), "Block of Raw Wolfram");
        generate(translationBuilder, STItems.DNT_MINECART.get(), "Minecart with DNT");
        generate(translationBuilder, STBlocks.AMETHYST_TORCH.get(), "Amethyst Torch");
        generate(translationBuilder, STBlocks.AMETHYST_WALL_TORCH.get(), "Amethyst Torch");
        generate(translationBuilder, STItems.AMETHYST_TORCH.get(), "Amethyst Torch");
        generate(translationBuilder, STBlocks.CITRINE_TORCH.get(), "Citrine Torch");
        generate(translationBuilder, STItems.CITRINE_TORCH.get(), "Citrine Torch");
        generate(translationBuilder, STBlocks.CITRINE_WALL_TORCH.get(), "Citrine Torch");
        generate(translationBuilder, STBlocks.QUARTZ_TORCH.get(), "Quartz Torch");
        generate(translationBuilder, STItems.QUARTZ_TORCH.get(), "Quartz Torch");
        generate(translationBuilder, STBlocks.QUARTZ_WALL_TORCH.get(), "Quartz Torch");
        generate(translationBuilder, STItems.EMERALD_TORCH.get(), "Emerald Torch");
        generate(translationBuilder, STBlocks.EMERALD_WALL_TORCH.get(), "Emerald Torch");
        generate(translationBuilder, STItems.DIAMOND_TORCH.get(), "Diamond Torch");
        generate(translationBuilder, STBlocks.DIAMOND_WALL_TORCH.get(), "Diamond Torch");
        generate(translationBuilder, STItems.LAPIS_TORCH.get(), "Lapis Torch");
        generate(translationBuilder, STBlocks.LAPIS_WALL_TORCH.get(), "Lapis Torch");
        generate(translationBuilder, STItems.ROOTWOOD_SIGN.get(), "Rootwood Sign");
        generate(translationBuilder, STBlocks.ROOTWOOD_WALL_SIGN.get(), "Rootwood Sign");
        generate(translationBuilder, STBlocks.ROOTWOOD_HANGING_SIGN.get(), "Rootwood Hanging Sign");
        generate(translationBuilder, STBlocks.ROOTWOOD_WALL_HANGING_SIGN.get(), "Rootwood Hanging Sign");
        generate(translationBuilder, STItems.VIRID_SIGN.get(), "Virid Sign");
        generate(translationBuilder, STBlocks.VIRID_WALL_SIGN.get(), "Virid Sign");
        generate(translationBuilder, STBlocks.VIRID_HANGING_SIGN.get(), "Virid Hanging Sign");
        generate(translationBuilder, STBlocks.VIRID_WALL_HANGING_SIGN.get(), "Virid Hanging Sign");
        generate(translationBuilder, STBlocks.POTTED_ROOTWOOD_ROOTLET.get(), "Rootwood Rootlet");
        generate(translationBuilder, STBlocks.POTTED_YELLOW_AZALEA.get(), "Yellow Azalea");
        generate(translationBuilder, STBlocks.POTTED_WHITE_AZALEA.get(), "White Azalea");
        generate(translationBuilder, STBlocks.POTTED_CITRINE_ROSE.get(), "Citrine Rose");
        generate(translationBuilder, STBlocks.POTTED_GLIMMERING_ROSEBUD.get(), "Glimmering Rosebud");
        generate(translationBuilder, STBlocks.DNT.get(), "DNT");
        generate(translationBuilder, STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get(), "Smithing Template");
        generate(translationBuilder, STBlocks.STOCHASTOR.get(), "Redstone Stochastor");
        generate(translationBuilder, STItems.MUSIC_DISC_JELJAMSTRA.get(), "Music Disc");
        generate(translationBuilder, STItems.MUSIC_DISC_CHALCOGEN.get(), "Music Disc");
        generate(translationBuilder, STItems.MUSIC_DISC_KRYSTELLE.get(), "Music Disc");
        generate(translationBuilder, STItems.AMBIENCE_DISC_ENDLESS_CITRINE.get(), "Ambience Disc");
        generate(translationBuilder, STItems.AMBIENCE_DISC_REDSUN.get(), "Ambience Disc");
        generate(translationBuilder, STItems.AMBIENCE_DISC_SCARLET_ASPHYXIATION.get(), "Ambience Disc");
        generate(translationBuilder, "enchantment.subterrous.battering", "Battering");
        generate(translationBuilder, "enchantment.subterrous.battering.desc", "Increases damage from shield-bash attacks");
        generate(translationBuilder, "enchantment.subterrous.concussive", "Concussive");
        generate(translationBuilder, "enchantment.subterrous.concussive.desc", "Shield-bash attacks inflict Weakness and Slowness");
        generate(translationBuilder, "tooltip.subterrous.tool_cladding", "Tool Cladding");
        generate(translationBuilder, "item.subterrous.citrine_spectacles.charge", "Charge: %s / %s");
        generate(translationBuilder, "item.subterrous.smithing_template.tool_cladding.applies_to", "Tools");
        generate(translationBuilder, "item.subterrous.smithing_template.tool_cladding.base_slot_description", "Add a tool");
        generate(translationBuilder, "item.subterrous.smithing_template.tool_cladding.additions_slot_description", "Add gem or crystal");
        generate(translationBuilder, "item.subterrous.smithing_template.tool_cladding.ingredients", "Gems & Crystals");
        generate(translationBuilder, "item.subterrous.music_disc_jeljamstra.desc", "Artyrian - Jeljamstra");
        generate(translationBuilder, "item.subterrous.music_disc_chalcogen.desc", "Artyrian - Chalcogen");
        generate(translationBuilder, "item.subterrous.music_disc_krystelle.desc", "Artyrian - Krystelle");
        generate(translationBuilder, "item.subterrous.ambience_disc_endless_citrine.desc", "Hecco - Endless Citrine");
        generate(translationBuilder, "item.subterrous.ambience_disc_redsun.desc", "Hecco (ft. Artyrian) - Redsun");
        generate(translationBuilder, "item.subterrous.ambience_disc_scarlet_asphyxiation.desc", "Artyrian (ft. Hecco) - Scarlet Asphyxiation");
        generate(translationBuilder, "music.endless_citrine", "Hecco - Endless Citrine");
        generate(translationBuilder, "music.scarlet_asphyxiation", "Artyrian (ft. Hecco) - Scarlet Asphyxiation");
        generate(translationBuilder, "music.redsun", "Hecco (ft. Artyrian) - Redsun");
        generate(translationBuilder, "cladding_material.minecraft.amethyst", "Amethyst Material");
        generate(translationBuilder, "cladding_material.minecraft.echo_shard", "Echo Material");
        generate(translationBuilder, "cladding_material.minecraft.redstone", "Redstone Material");
        generate(translationBuilder, "cladding_material.subterrous.citrine", "Citrine Material");
        generate(translationBuilder, "cladding_material.minecraft.emerald", "Emerald Material");
        generate(translationBuilder, "cladding_material.minecraft.lapis", "Lapis Material");
        generate(translationBuilder, "cladding_material.minecraft.flint", "Flint Material");
        generate(translationBuilder, "cladding_material.minecraft.quartz", "Quartz Material");
        generate(translationBuilder, "tooltip.subterrous.ledger.shift_click_to_cancel", "Shift-click to cancel");
        generate(translationBuilder, "tooltip.subterrous.transponder_compass.stack_on_other_to_link", "Stack on other Transponder Compass to link");
        generate(translationBuilder, "tooltip.subterrous.transponder_compass.linked", "Linked");
        generate(translationBuilder, "tooltip.subterrous.transponder_compass.linked_to", "Linked to:");
        generate(translationBuilder, "tooltip.subterrous.ledger.select_item", "Click to add to selection");
        generate(translationBuilder, "tooltip.subterrous.ledger.querying", "Querying:");
        generate(translationBuilder, "tooltip.subterrous.ledger.no_containers_linked", "No linked containers were found");
        generate(translationBuilder, "tooltip.subterrous.ledger.link_containers_suggestion", "Place matching Inventory Nodes on containers to query them");
        generate(translationBuilder, "tooltip.subterrous.ledger.refresh", "Re-query containers");
        generate(translationBuilder, "tooltip.subterrous.ledger.query", "Highlight selected item locations");
        generate(translationBuilder, "tooltip.subterrous.stopwatch.ticks", "%1$s ticks");
        generate(translationBuilder, "tooltip.subterrous.stopwatch.seconds", "%1$s seconds");
        generate(translationBuilder, "tooltip.subterrous.stopwatch.ticking", "Ticking...");
        generate(translationBuilder, "tip.subterrous.ledger.no_items_found", "There's nothing here...");
        generate(translationBuilder, "tip.subterrous.ledger.no_nodes_found_nearby", "No valid Inventory Nodes found nearby...");
        generate(translationBuilder, "attribute.subterrous.buoyancy_modifier", "Buoyancy");
        generate(translationBuilder, "subterrous.item.modifiers.hoisted", "When hoisted:");
        generate(translationBuilder, "attribute.subterrous.sprint_speed", "Sprint Speed");
        generate(translationBuilder, "attribute.subterrous.hardness_negation", "Hardness Negation");
        generate(translationBuilder, "attribute.subterrous.health_negation", "Max Health as Damage");
        generate(translationBuilder, "biome.subterrous.redstone_caves", "Redstone Caves");
        generate(translationBuilder, "biome.subterrous.rootwood_thicket", "Rootwood Thicket");


        generate(translationBuilder, "variant.minecraft.axolotl.minecraft.5", "Dark");
        generate(translationBuilder, "variant.minecraft.axolotl.minecraft.6", "Light");
        generate(translationBuilder, "variant.minecraft.axolotl.minecraft.7", "Lime");
        generate(translationBuilder, "variant.minecraft.axolotl.minecraft.8", "Copper");
        generate(translationBuilder, "variant.minecraft.axolotl.minecraft.9", "Axanthic");
        generate(translationBuilder, "variant.minecraft.axolotl.minecraft.10", "Melanoid");

        generate(translationBuilder, "painting.subterrous.subterrarium.title", "Subterrarium");
        generate(translationBuilder, "painting.subterrous.subterrarium.author", "_F4N");
        generate(translationBuilder, "painting.subterrous.subrooms.title", "Subrooms");
        generate(translationBuilder, "painting.subterrous.subrooms.author", "kemiu");
        generate(translationBuilder, "painting.subterrous.tungsten_cube.title", "Tungsten Cube");
        generate(translationBuilder, "painting.subterrous.tungsten_cube.author", "kemiu");
        generate(translationBuilder, "painting.subterrous.redstone_vision.title", "Redstone Vision");
        generate(translationBuilder, "painting.subterrous.redstone_vision.author", "hyperforg");
        generate(translationBuilder, "painting.subterrous.dreamy_bug.title", "Dreamy Bug");
        generate(translationBuilder, "painting.subterrous.dreamy_bug.author", "Pinkeru");

        generateBlocksandItems(translationBuilder);

        generate(translationBuilder, "death.attack.redrift", "%1$s succumbed to Redrift");
        generate(translationBuilder, "death.attack.redrift.player", "%1$s succumbed to Redrift while fighting %2$s");
        generate(translationBuilder, "death.attack.throwing_pick", "%1$s was mined by %2$s");
        generate(translationBuilder, "death.attack.redstone_bore", "%1$s was bored");
        generate(translationBuilder, "death.attack.redstone_bore.player", "%1$s got bored trying to escape %2$s");
        generate(translationBuilder, "death.attack.erythmite_shear", "%1$s had their antennae cut off");
        generate(translationBuilder, "death.attack.erythmite_shear.player", "%1$s had their antennae cut off by %2$s");
        generate(translationBuilder, "death.attack.bulwark_bash", "%1$s was bashed in by %2$s");
        //addDamage(translationBuilder, STDamageTypes.REDRIFT, "%1$s succumbed to Redrift", "%1$s succumbed to Redrift while fighting %2$s");

        generateAdvancement(translationBuilder, "root", "Subterrous", "The caves are calling!");
        generateAdvancement(translationBuilder, "enter_redstone_caves", "Redstone Fever", "Enter the Redstone Caves");
        generateAdvancement(translationBuilder, "enter_rootwood_thicket", "The Downside Up", "Enter a Rootwood Thicket");
        generateAdvancement(translationBuilder, "obtain_root_fruit", "Apple in the Earth", "Pick a Root Fruit from a Rootwood tree underground");
        generateAdvancement(translationBuilder, "eat_golden_root_fruit", "Yearning for the Mines", "Consume a Golden Root Fruit and reap its benefits");
        generateAdvancement(translationBuilder, "obtain_note_channel", "Fruity Channels", "Obtain a Note Channel, which can play longer notes when stacked");
        generateAdvancement(translationBuilder, "play_long_note", "Legato", "Play a note from a Note Channel that lasts more than a second");
        generateAdvancement(translationBuilder, "clad_tool", "Cladded Out", "Clad a tool at a Smithing Table to add special visual effects");
        generateAdvancement(translationBuilder, "clad_tools_with_all_materials", "Plentiful Permutations", "Use every material possible to clad your set of tools");
        generateAdvancement(translationBuilder, "throw_throwing_pick_above", "Raise the Roof", "Mine a block that's above you and out of reach with a Throwing Pick");
        generateAdvancement(translationBuilder, "throw_throwing_pick_far", "Pro Miner Skills", "Mine a block with a Throwing Pick that's over 20m away");
        generateAdvancement(translationBuilder, "throw_throwing_pick_at_entity_which_then_mines_a_block", "One Pick, One Bird, One Stone", "Kill a mob using a Throwing Pick, only for it to bounce off and mine a block as well");
        generateAdvancement(translationBuilder, "obtain_redrift_bottle", "The Fog is Coming.", "Bottle up the carcinogenic mist that is spewed from a Miasmer");
        generateAdvancement(translationBuilder, "obtain_miasmer_head", "Off With Their Head!", "Relieve a Miasmer of their head by mining it off with a pickaxe");
        generateAdvancement(translationBuilder, "summon_miasmer", "Recapitated", "Resummon a Miasmer with 2 Redstone Crystal Blocks and their head");
        generateAdvancement(translationBuilder, "avoid_sparkslime_attack", "No, Viscous", "Hit a Sparkslime mid-leap attack to stop it from exploding");
        generateAdvancement(translationBuilder, "obtain_redstone_bore", "Stealin' Our Jobs, Them Machines!", "Obtain a Redstone Bore, which will explode blocks in it's direction when charged with Sparkgel");
        generateAdvancement(translationBuilder, "obtain_billowing_potion", "Fire Burn and Cauldron Billow", "Brew Redrift into a Splash Potion to make a Billowing Potion");
        generateAdvancement(translationBuilder, "obtain_raw_wolfram", "Heavyrock", "Mine Raw Wolfram from ore");
        generateAdvancement(translationBuilder, "mine_obsidian_with_wolfram_pickaxe", "Unstoppable Force", "Negate the hardness of a block of Obsidian by mining it with a Wolfram Pickaxe");
        generateAdvancement(translationBuilder, "wolfram_armor", "Have You Been Lifting?", "Craft a full set of (quite heavy) Wolfram armor");
        generateAdvancement(translationBuilder, "obtain_bulwark", "Immovable Object", "Craft a Bulwark from Wolfram");
        generateAdvancement(translationBuilder, "bash_bulwark", "The Monster Bash", "While a Bulwark is hoisted, attack to bash 3 mobs in front of you");
        generateAdvancement(translationBuilder, "obtain_geode_crystals", "Quartz-likes", "Obtain a shard of both Amethyst and Citrine from geodes");
        generateAdvancement(translationBuilder, "obtain_citrine_spectacles", "Sun Glasses", "Craft a pair of Citrine Spectacles to see more clearly in the dark");
        generateAdvancement(translationBuilder, "obtain_ametrine", "Gem Fusion", "Obtain a Block of Ametrine from a rare ametrine geode");
        generateAdvancement(translationBuilder, "open_ledger", "Taking Inventory", "Query the contents of a container using a Ledger and Inventory Node");
        generateAdvancement(translationBuilder, "open_ledger_with_many_nodes", "Tame the Chest Monster", "Query over 16 containers from the same Ledger");
        generateAdvancement(translationBuilder, "breed_erythmites", "There's Bugs In My Redstone!", "Breed two Erythmites with Redstone");
        generateAdvancement(translationBuilder, "place_erythmite_eggs_on_redstone", "Home Away from Home", "Pick up and place Eythmite Eggs in a new suitable habitat near a Redstone Heart");
        generateAdvancement(translationBuilder, "obtain_antenna", "TV Time!", "Obtain an Antenna from shearing an Erythmite, or some other way...");
        generateAdvancement(translationBuilder, "correctly_place_redstone_nodes", "Look Mom, No Wires!", "Correctly place two Redstone Nodes in line facing each other to send a wireless signal between them");
        generateAdvancement(translationBuilder, "obtain_glimmering_rosebud", "Diamond in the Lush", "Forage a Glimmering Rosebud from a Lush Cave");
        generateAdvancement(translationBuilder, "obtain_citrine_rose", "Flowers Blooms", "Cultivate a Citrine Rose by planting a Glimmering Rosebud on a Budding Citrine block");
        generateAdvancement(translationBuilder, "use_citrine_rose", "Garden Warfare", "Charge a Citrine Rose with sunlight and watch it set nearby undead ablaze");
        generateAdvancement(translationBuilder, "enter_dwelling", "Cave Dweller", "Find a Cave Dwelling underground");

        List<String> usedPotions = new ArrayList<>();
        generate(translationBuilder, "item.subterrous.billowing_potion.prefix", "Billowing");

        generate(translationBuilder, "item.subterrous.billowing_potion.effect.awkward", "Awkward Billowing Potion"); usedPotions.add("awkward");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.mundane", "Mundane Billowing Potion"); usedPotions.add("mundane");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.thick", "Thick Billowing Potion"); usedPotions.add("thick");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.water", "Billowing Water Bottle"); usedPotions.add("water");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.turtle_master", "Billowing Potion of the Turtle Master"); usedPotions.add("turtle_master");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.long_turtle_master", "Billowing Potion of the Turtle Master"); usedPotions.add("long_turtle_master");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.strong_turtle_master", "Billowing Potion of the Turtle Master"); usedPotions.add("strong_turtle_master");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.wind_charged", "Billowing Potion of Wind Charging"); usedPotions.add("wind_charged");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.infested", "Billowing Potion of Infestation"); usedPotions.add("infested");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.bountifulfares.acidic", "Billowing Potion of Acidity");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.bountifulfares.long_acidic", "Billowing Potion of Acidity");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.bountifulfares.strong_acidic", "Billowing Potion of Acidity");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.bountifulfares.stupor", "Billowing Potion of Stupor");
        generate(translationBuilder, "item.subterrous.billowing_potion.effect.bountifulfares.long_stupor", "Billowing Potion of Stupor");

        for (ResourceLocation id : BuiltInRegistries.POTION.keySet()) {
            if (!usedPotions.contains(id.getPath())) {
                String trimmed = id.getPath().replace("long_", "");
                trimmed = trimmed.replace("strong_", "");
                String[] words = trimmed.split("[\\s|_]");
                StringBuilder capitalizeWord = new StringBuilder();

                for (String w : words) {
                    String first = w.substring(0, 1);
                    String afterFirst = w.substring(1);
                    capitalizeWord.append(first.toUpperCase()).append(afterFirst).append(" ");
                }

                String finalId = capitalizeWord.toString().trim();
                generate(translationBuilder, "item.subterrous.billowing_potion.effect." + id.getPath(), "Billowing Potion of " + finalId);
            }
        }


        generate(translationBuilder, "commands.cladding.failed.entity", "%s is not a valid entity for this command");
        generate(translationBuilder, "commands.cladding.failed.itemless", "%s is not holding any item");
        generate(translationBuilder, "commands.cladding.failed.incompatible", "%s cannot be clad");
        generate(translationBuilder, "commands.cladding.failed", "Nothing changed. Targets either have no item in their hands or the cladding could not be applied");
        generate(translationBuilder, "commands.cladding.success.single", "Applied %s cladding to %s's %s");
        generate(translationBuilder, "commands.cladding.success.multiple", "Applied %s cladding to %s entities");







        //CONFIG

        generate(translationBuilder, "subterrous.configuration.restart_warning", "Requires a game restart to apply changes");

        generate(translationBuilder, "subterrous.configuration.title", "Subterrous Configuration");
        generate(translationBuilder, "subterrous.configuration.common", "Gameplay");
        generate(translationBuilder, "subterrous.configuration.client", "Client");

        generate(translationBuilder, "subterrous.configuration.generation", "Generation");
        generate(translationBuilder, "subterrous.configuration.redstone", "Redstone");
        generate(translationBuilder, "subterrous.configuration.redstone_client", "Redstone (client)");
        generate(translationBuilder, "subterrous.configuration.ledgers_client", "Ledgers (client)");
        generate(translationBuilder, "subterrous.configuration.amethyst_and_citrine", "Amethyst & Citrine");
        generate(translationBuilder, "subterrous.configuration.lush_caves", "Lush Caves");
        generate(translationBuilder, "subterrous.configuration.throwing_picks", "Throwing Picks");
        generate(translationBuilder, "subterrous.configuration.bulwarks", "Bulwarks");
        generate(translationBuilder, "subterrous.configuration.misc", "Miscellaneous");
        generate(translationBuilder, "subterrous.configuration.citrine_spectacles", "Citrine Spectacles");
        generate(translationBuilder, "subterrous.configuration.citrine_roses", "Citrine Roses");
        generate(translationBuilder, "subterrous.configuration.amethyst_and_citrine_client", "Amethyst & Citrine (client)");
        generate(translationBuilder, "subterrous.configuration.lucent_glass_client", "Lucent Glass (client)");
        generate(translationBuilder, "subterrous.configuration.ambience_client", "Ambience (client)");
        generate(translationBuilder, "subterrous.configuration.cave_fog", "Cave Fog");

        generate(translationBuilder, "subterrous.configuration.remove_small_glow_lichen_growths", "Remove small Glow Lichen growths");
        generate(translationBuilder, "subterrous.configuration.colored_lichens_generate", "Colored Lichens generate");
        generate(translationBuilder, "subterrous.configuration.grus_replaces_deepslate_gravel", "Grus replaces Gravel in the Deepslate layer");
        generate(translationBuilder, "subterrous.configuration.dripstone_caves_arkose_strata_can_generate", "Arkose strata generates in Dripstone Caves");
        generate(translationBuilder, "subterrous.configuration.redstone_caves_can_generate", "Redstone Caves biome generates");
        generate(translationBuilder, "subterrous.configuration.redstone_heart_pulses", "Redstone Hearts can pulse blocks");
        generate(translationBuilder, "subterrous.configuration.redstone_heart_ambient_particles", "Redstone Hearts emit ambient particles");
        generate(translationBuilder, "subterrous.configuration.redstone_heart_ambience", "Redstone Hearts emit ambient sounds");
        generate(translationBuilder, "subterrous.configuration.redstone_crystal_pulse_particles", "Redstone Crystal blocks emit particles");
        generate(translationBuilder, "subterrous.configuration.revamped_redstone_component_particles", "Revamped redstone component particles");
        generate(translationBuilder, "subterrous.configuration.ledger_highlight_bounce_rate", "Ledger item highlight bounce rate (0 to disable)");
        generate(translationBuilder, "subterrous.configuration.ledger_highlight_color_flash_rate", "Ledger item highlight color flash rate (0 to disable)");
        generate(translationBuilder, "subterrous.configuration.ledger_highlight_color_opacity", "Ledger item highlight color opacity");
        generate(translationBuilder, "subterrous.configuration.ledger_highlight_color", "Ledger item highlight color");
        generate(translationBuilder, "subterrous.configuration.citrine_geodes_can_generate", "Citrine geodes generate");
        generate(translationBuilder, "subterrous.configuration.ametrine_geodes_can_generate", "Ametrine geodes generate");
        generate(translationBuilder, "subterrous.configuration.budding_ametrine_can_convert", "Budding Ametrine can convert nearby Amethyst and Citrine to Ametrine Blocks");
        generate(translationBuilder, "subterrous.configuration.ledger_node_query_radius", "Radius in which Ledgers can query Inventory Nodes");
        generate(translationBuilder, "subterrous.configuration.ledger_node_query_limit", "Limit of Inventory Nodes a Ledger can query");
        generate(translationBuilder, "subterrous.configuration.virid_wood_azalea_trees", "Azalea trees are made of Virid Logs");
        generate(translationBuilder, "subterrous.configuration.overhauled_lush_caves_vegetation", "Overhauled vegetation for the Lush Caves");
        generate(translationBuilder, "subterrous.configuration.white_yellow_azaleas_can_generate", "White and yellow Azalea foliage generates");
        generate(translationBuilder, "subterrous.configuration.azalea_lilies_can_generate", "Azalea Lilies generate");
        generate(translationBuilder, "subterrous.configuration.conferva_can_generate", "Conferva generates");
        generate(translationBuilder, "subterrous.configuration.azalea_collision_changes", "Azalea blocks can't collide from the bottom or sides");
        generate(translationBuilder, "subterrous.configuration.big_dripleaf_collision_changes", "Big Dripleaves can't collide from the bottom or sides");
        generate(translationBuilder, "subterrous.configuration.throwing_pick_throw_distance", "Throwing Pick throw distance");
        generate(translationBuilder, "subterrous.configuration.throwing_pick_break_chance", "Chance that Throwing Picks will break after mining (%)");
        generate(translationBuilder, "subterrous.configuration.throwing_pick_max_time_in_block", "Max time that a Throwing Pick will stay in a block (seconds)");
        generate(translationBuilder, "subterrous.configuration.throwing_pick_direct_pickup", "Throwing Picks can be picked up after landing");
        generate(translationBuilder, "subterrous.configuration.throwing_pick_cooldown_amount", "Throwing Pick use cooldown (ticks)");
        generate(translationBuilder, "subterrous.configuration.citrine_spectacles_max_charge", "Max sun charge");
        generate(translationBuilder, "subterrous.configuration.citrine_rose_radius", "Radius that undead will be set ablaze");
        generate(translationBuilder, "subterrous.configuration.citrine_rose_charge_depletion_chance", "Chance of depletion when setting mobs ablaze (%)");
        generate(translationBuilder, "subterrous.configuration.glimmering_rosebud_can_generate", "Glimmering Rosebuds generate");
        generate(translationBuilder, "subterrous.configuration.lucent_glass_glow_rendering", "Lucent Glass uses custom glow rendering");
        generate(translationBuilder, "subterrous.configuration.lucent_glass_glow_render_distance", "Lucent Glass glow render distance");
        generate(translationBuilder, "subterrous.configuration.redstone_node_range", "Redstone Node max signal range");
        generate(translationBuilder, "subterrous.configuration.transponder_compass_update_interval", "Transponder Compass location update interval (ticks)");
        generate(translationBuilder, "subterrous.configuration.transponder_compass_pet_radius", "Transponder Compass tracking radius for pets");
        generate(translationBuilder, "subterrous.configuration.transponder_compass_entity_outline", "Transponder Compass entity outline");
        generate(translationBuilder, "subterrous.configuration.redstone_dust_sounds", "Custom Redstone Dust block sounds");
        generate(translationBuilder, "subterrous.configuration.budding_amethyst_ambient_sounds", "Budding Amethyst emits ambient sounds");
        generate(translationBuilder, "subterrous.configuration.cave_fog_renders", "Cave fog renders");
        generate(translationBuilder, "subterrous.configuration.cave_fog_density", "Cave fog density");
        generate(translationBuilder, "subterrous.configuration.lush_caves_fog", "Custom Lush Caves biome fog");
        generate(translationBuilder, "subterrous.configuration.dripstone_caves_fog", "Custom Dripstone Caves biome fog");
        generate(translationBuilder, "subterrous.configuration.deep_dark_fog", "Custom Deep Dark biome fog");
        generate(translationBuilder, "subterrous.configuration.spectator_cave_fog", "Cave fog renders when inside blocks in spectator mode");
        generate(translationBuilder, "subterrous.configuration.depth_water_color_fade", "Water color fades to gray with depth");
        generate(translationBuilder, "subterrous.configuration.bulwark_deploy_time", "Time taken to hoist (in ticks)");
        generate(translationBuilder, "subterrous.configuration.bulwark_bash_cooldown", "Bash attack cooldown (in ticks)");
        generate(translationBuilder, "subterrous.configuration.bulwark_bash_base_damage", "Bash attack base damage");
        generate(translationBuilder, "subterrous.configuration.battering_damage_per_level", "Battering enchantment damage per-level");
        generate(translationBuilder, "subterrous.configuration.stopwatch_time_display_mode", "Stopwatch time display mode");
        generate(translationBuilder, "subterrous.configuration.more_water_lava_stone_generation", "Water-lava generation of Tuff, Granite, Diorite, Deepslate, and Gabbro");

        generate(translationBuilder, "subterrous.configuration.rootwood_thicket_can_generate", "Rootwood Thicket biomes generate");

    }

    private void addDamage(TranslationBuilder build, ResourceKey<DamageType> type, String deathMsg, String killMsg) {
        build.add(type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey(), deathMsg);
        build.add("death.attack." + type.location().toLanguageKey() + ".player", killMsg);
    }

    private void generateAdvancement(TranslationBuilder builder, String id, String name, String desc) {
        generate(builder, "advancement." + Subterrous.MOD_ID + "." + id, name);
        generate(builder, "advancement." + Subterrous.MOD_ID + "." + id + ".description", desc);
    }
}
