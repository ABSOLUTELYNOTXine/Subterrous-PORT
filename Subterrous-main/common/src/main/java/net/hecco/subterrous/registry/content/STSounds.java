package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.level.block.SoundType;

import java.util.function.Supplier;

public class STSounds {

    public static final Supplier<SoundEvent> WOLFRAM_PLACE = registerSoundEvent("wolfram_place");
    public static final Supplier<SoundEvent> WOLFRAM_BREAK = registerSoundEvent("wolfram_break");
    public static final Supplier<SoundEvent> WOLFRAM_HIT = registerSoundEvent("wolfram_hit");
    public static final Supplier<SoundEvent> WOLFRAM_STEP = registerSoundEvent("wolfram_step");
    public static final Supplier<SoundEvent> WOLFRAM_FALL = registerSoundEvent("wolfram_fall");
    public static final Supplier<SoundEvent> WOLFRAM_PIPE_HIT = registerSoundEvent("wolfram_pipe_hit");
    public static final Supplier<SoundEvent> WOLFRAM_PIPE_FALL = registerSoundEvent("wolfram_pipe_fall");
    public static final Holder<SoundEvent> ARMOR_EQUIP_WOLFRAM = registerSoundReference("wolfram_equip");

    public static final Supplier<SoundEvent> REDSTONE_BORE_PLACE = registerSoundEvent("redstone_bore_place");
    public static final Supplier<SoundEvent> REDSTONE_BORE_BREAK = registerSoundEvent("redstone_bore_break");

    public static final Supplier<SoundEvent> LIGHT_WOOD_PLACE = registerSoundEvent("light_wood_place");
    public static final Supplier<SoundEvent> LIGHT_WOOD_BREAK = registerSoundEvent("light_wood_break");
    public static final Supplier<SoundEvent> LIGHT_WOOD_HIT = registerSoundEvent("light_wood_hit");
    public static final Supplier<SoundEvent> LIGHT_WOOD_STEP = registerSoundEvent("light_wood_step");
    public static final Supplier<SoundEvent> LIGHT_WOOD_FALL = registerSoundEvent("light_wood_fall");

    public static final Supplier<SoundEvent> ROOTWOOD_PLACE = registerSoundEvent("rootwood_place");
    public static final Supplier<SoundEvent> ROOTWOOD_BREAK = registerSoundEvent("rootwood_break");
    public static final Supplier<SoundEvent> ROOTWOOD_HIT = registerSoundEvent("rootwood_hit");
    public static final Supplier<SoundEvent> ROOTWOOD_STEP = registerSoundEvent("rootwood_step");
    public static final Supplier<SoundEvent> ROOTWOOD_FALL = registerSoundEvent("rootwood_fall");

    public static final Supplier<SoundEvent> MARLSTONE_PLACE = registerSoundEvent("marlstone_place");
    public static final Supplier<SoundEvent> MARLSTONE_BREAK = registerSoundEvent("marlstone_break");
    public static final Supplier<SoundEvent> MARLSTONE_HIT = registerSoundEvent("marlstone_hit");
    public static final Supplier<SoundEvent> MARLSTONE_STEP = registerSoundEvent("marlstone_step");
    public static final Supplier<SoundEvent> MARLSTONE_FALL = registerSoundEvent("marlstone_fall");

    public static final Supplier<SoundEvent> REDSTONE_CRYSTAL_PLACE = registerSoundEvent("redstone_crystal_place");
    public static final Supplier<SoundEvent> REDSTONE_CRYSTAL_BREAK = registerSoundEvent("redstone_crystal_break");
    public static final Supplier<SoundEvent> REDSTONE_CRYSTAL_HIT = registerSoundEvent("redstone_crystal_hit");
    public static final Supplier<SoundEvent> REDSTONE_CRYSTAL_STEP = registerSoundEvent("redstone_crystal_step");
    public static final Supplier<SoundEvent> REDSTONE_CRYSTAL_FALL = registerSoundEvent("redstone_crystal_fall");

    public static final Supplier<SoundEvent> LUCENT_GLASS_PLACE = registerSoundEvent("lucent_glass_place");
    public static final Supplier<SoundEvent> LUCENT_GLASS_BREAK = registerSoundEvent("lucent_glass_break");
    public static final Supplier<SoundEvent> LUCENT_GLASS_HIT = registerSoundEvent("lucent_glass_hit");
    public static final Supplier<SoundEvent> LUCENT_GLASS_STEP = registerSoundEvent("lucent_glass_step");
    public static final Supplier<SoundEvent> LUCENT_GLASS_FALL = registerSoundEvent("lucent_glass_fall");

    public static final Supplier<SoundEvent> SPARKGEL_PLACE = registerSoundEvent("sparkgel_place");
    public static final Supplier<SoundEvent> SPARKGEL_BREAK = registerSoundEvent("sparkgel_break");
    public static final Supplier<SoundEvent> SPARKGEL_HIT = registerSoundEvent("sparkgel_hit");
    public static final Supplier<SoundEvent> SPARKGEL_STEP = registerSoundEvent("sparkgel_step");
    public static final Supplier<SoundEvent> SPARKGEL_FALL = registerSoundEvent("sparkgel_fall");

    public static final Supplier<SoundEvent> REDSTONE_DUST_PLACE = registerSoundEvent("redstone_dust_place");
    public static final Supplier<SoundEvent> REDSTONE_DUST_BREAK = registerSoundEvent("redstone_dust_break");
    public static final Supplier<SoundEvent> REDSTONE_DUST_HIT = registerSoundEvent("redstone_dust_hit");
    public static final Supplier<SoundEvent> REDSTONE_DUST_STEP = registerSoundEvent("redstone_dust_step");
    public static final Supplier<SoundEvent> REDSTONE_DUST_FALL = registerSoundEvent("redstone_dust_fall");

    public static final Supplier<SoundEvent> GEM_TORCH_PLACE = registerSoundEvent("gem_torch_place");
    public static final Supplier<SoundEvent> GEM_TORCH_BREAK = registerSoundEvent("gem_torch_break");
    public static final Supplier<SoundEvent> GEM_TORCH_HIT = registerSoundEvent("gem_torch_hit");
    public static final Supplier<SoundEvent> GEM_TORCH_STEP = registerSoundEvent("gem_torch_step");
    public static final Supplier<SoundEvent> GEM_TORCH_FALL = registerSoundEvent("gem_torch_fall");

    public static final Supplier<SoundEvent> GLASS_BULB_ACTIVATE = registerSoundEvent("glass_bulb_activate");
    public static final Supplier<SoundEvent> GLASS_BULB_AMBIENT = registerSoundEvent("glass_bulb_ambient");

    public static final Supplier<SoundEvent> THROWING_PICK_THROW = registerSoundEvent("throwing_pick_throw");
    public static final Supplier<SoundEvent> THROWING_PICK_HIT = registerSoundEvent("throwing_pick_hit");
    public static final Supplier<SoundEvent> THROWING_PICK_BREAK = registerSoundEvent("throwing_pick_break");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_HARP = registerSoundEvent("note_channel_harp");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_HARP_START = registerSoundEvent("note_channel_harp_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_BIT = registerSoundEvent("note_channel_bit");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_BIT_START = registerSoundEvent("note_channel_bit_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_BASS = registerSoundEvent("note_channel_bass");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_BASS_START = registerSoundEvent("note_channel_bass_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_PLING = registerSoundEvent("note_channel_pling");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_PLING_START = registerSoundEvent("note_channel_pling_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_BELL = registerSoundEvent("note_channel_bell");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_BELL_START = registerSoundEvent("note_channel_bell_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_DIDGERIDOO = registerSoundEvent("note_channel_didgeridoo");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_DIDGERIDOO_START = registerSoundEvent("note_channel_didgeridoo_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_FLUTE = registerSoundEvent("note_channel_flute");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_FLUTE_START = registerSoundEvent("note_channel_flute_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_CHIME = registerSoundEvent("note_channel_icechime");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_CHIME_START = registerSoundEvent("note_channel_icechime_start");

    public static final Supplier<SoundEvent> NOTE_CHANNEL_ELECTRIC_GUITAR = registerSoundEvent("note_channel_electric_guitar");
    public static final Supplier<SoundEvent> NOTE_CHANNEL_ELECTRIC_GUITAR_START = registerSoundEvent("note_channel_electric_guitar_start");

    public static final Supplier<SoundEvent> REDSTONE_BORE_CHARGE = registerSoundEvent("redstone_bore_charge");
    public static final Supplier<SoundEvent> REDSTONE_BORE_FAIL = registerSoundEvent("redstone_bore_fail");
    public static final Supplier<SoundEvent> REDSTONE_BORE_SUCCEED = registerSoundEvent("redstone_bore_succeed");

    public static final Supplier<SoundEvent> ERYTHMITE_AMBIENT = registerSoundEvent("erythmite_ambient");
    public static final Supplier<SoundEvent> ERYTHMITE_HURT = registerSoundEvent("erythmite_hurt");
    public static final Supplier<SoundEvent> ERYTHMITE_STEP = registerSoundEvent("erythmite_step");

    public static final Supplier<SoundEvent> ERYTHMITE_SHEAR = registerSoundEvent("erythmite_shear"); //

    public static final Supplier<SoundEvent> ERYTHMITE_LAY_EGGS = registerSoundEvent("erythmite_lay_eggs"); //
    public static final Supplier<SoundEvent> ERYTHMITE_EGGS_GROW = registerSoundEvent("erythmite_eggs_grow"); //
    public static final Supplier<SoundEvent> ERYTHMITE_EGGS_HATCH = registerSoundEvent("erythmite_eggs_hatch"); //

    public static final Supplier<SoundEvent> SPARKSLIME_DEATH = registerSoundEvent("sparkslime_death");
    public static final Supplier<SoundEvent> SPARKSLIME_DEATH_SMALL = registerSoundEvent("sparkslime_death_small");
    public static final Supplier<SoundEvent> SPARKSLIME_HURT = registerSoundEvent("sparkslime_hurt");
    public static final Supplier<SoundEvent> SPARKSLIME_HURT_SMALL = registerSoundEvent("sparkslime_hurt_small");
    public static final Supplier<SoundEvent> SPARKSLIME_JUMP = registerSoundEvent("sparkslime_jump");
    public static final Supplier<SoundEvent> SPARKSLIME_JUMP_SMALL = registerSoundEvent("sparkslime_jump_small");
    public static final Supplier<SoundEvent> SPARKSLIME_SQUISH = registerSoundEvent("sparkslime_squish");
    public static final Supplier<SoundEvent> SPARKSLIME_SQUISH_SMALL = registerSoundEvent("sparkslime_squish_small");
    public static final Supplier<SoundEvent> SPARKSLIME_ATTACK = registerSoundEvent("sparkslime_attack");
    public static final Supplier<SoundEvent> SPARKSLIME_LEAP = registerSoundEvent("sparkslime_leap");

    public static final Supplier<SoundEvent> SPARKGEL_EXPLOSION = registerSoundEvent("sparkgel_explosion"); //

    public static final Supplier<SoundEvent> MIASMER_RELEASE_REDRIFT = registerSoundEvent("miasmer_release_redrift");
    public static final Supplier<SoundEvent> MIASMER_HEAD_RELEASE_REDRIFT = registerSoundEvent("miasmer_head_release_redrift");
    public static final Supplier<SoundEvent> DNT_RELEASE_REDRIFT = registerSoundEvent("dnt_release_redrift");
    public static final Supplier<SoundEvent> MIASMER_AMBIENT = registerSoundEvent("miasmer_ambient");
    public static final Supplier<SoundEvent> MIASMER_HURT = registerSoundEvent("miasmer_hurt"); //
    public static final Supplier<SoundEvent> MIASMER_DEATH = registerSoundEvent("miasmer_death"); //
    public static final Supplier<SoundEvent> REDRIFTED = registerSoundEvent("redrifted");

    public static final Supplier<SoundEvent> REDRIFT_BOTTLE_THROW = registerSoundEvent("redrift_bottle_throw"); //
    public static final Supplier<SoundEvent> BOTTLE_FILL_REDRIFT = registerSoundEvent("bottle_fill_redrift"); //

    public static final Supplier<SoundEvent> DNT_PRIMED = registerSoundEvent("dnt_primed"); //

    public static final Supplier<SoundEvent> STOCHASTOR_CLICK = registerSoundEvent("stochastor_click"); //

    public static final Supplier<SoundEvent> STOPWATCH_START = registerSoundEvent("stopwatch_start");
    public static final Supplier<SoundEvent> STOPWATCH_STOP = registerSoundEvent("stopwatch_stop");
    public static final Supplier<SoundEvent> STOPWATCH_RESET = registerSoundEvent("stopwatch_reset");
    public static final Supplier<SoundEvent> STOPWATCH_TICK = registerSoundEvent("stopwatch_tick");

    public static final Supplier<SoundEvent> REDSTONE_HEART_AMBIENT = registerSoundEvent("redstone_heart_ambient");
    public static final Supplier<SoundEvent> REDSTONE_HEART_PULSE = registerSoundEvent("redstone_heart_pulse");
    public static final Supplier<SoundEvent> REDSTONE_HEART_PULSE_SMALL = registerSoundEvent("redstone_heart_pulse_small");
    public static final Supplier<SoundEvent> REDSTONE_ARC = registerSoundEvent("redstone_arc");

    public static final Supplier<SoundEvent> INVENTORY_NODE_PING = registerSoundEvent("inventory_node_ping");

    public static final Supplier<SoundEvent> LEDGER_PAGE_TURN = registerSoundEvent("ledger_page_turn");
    public static final Supplier<SoundEvent> LEDGER_BUTTON = registerSoundEvent("ledger_button");
    public static final Supplier<SoundEvent> LEDGER_USE = registerSoundEvent("ledger_use");

    public static final Supplier<SoundEvent> TRANSPONDER_COMPASS_LINK = registerSoundEvent("transponder_compass_link"); //
    public static final Supplier<SoundEvent> TRANSPONDER_COMPASS_UNLINK = registerSoundEvent("transponder_compass_unlink"); //
    public static final Supplier<SoundEvent> TRANSPONDER_COMPASS_EQUIP = registerSoundEvent("transponder_compass_equip"); //
    public static final Supplier<SoundEvent> TRANSPONDER_COMPASS_UNEQUIP = registerSoundEvent("transponder_compass_unequip"); //

    public static final Supplier<SoundEvent> SPAM = registerSoundEvent("spam");

    public static final Supplier<SoundEvent> MUSIC_REDSTONE_CAVES = registerSoundEvent("music_redstone_caves");

    public static final Supplier<SoundEvent> JELJAMSTRA = registerSoundEvent("disc_jeljamstra");
    public static final Supplier<SoundEvent> CHALCOGEN = registerSoundEvent("disc_chalcogen");
    public static final Supplier<SoundEvent> KRYSTELLE = registerSoundEvent("disc_krystelle");
    public static final ResourceKey<JukeboxSong> JELJAMSTRA_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, Subterrous.id("jeljamstra"));
    public static final ResourceKey<JukeboxSong> CHALCOGEN_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, Subterrous.id("chalcogen"));
    public static final ResourceKey<JukeboxSong> KRYSTELLE_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, Subterrous.id("krystelle"));

    public static final Supplier<SoundEvent> ENDLESS_CITRINE = registerSoundEvent("ambience_disc_endless_citrine");
    public static final ResourceKey<JukeboxSong> AMBIENCE_ENDLESS_CITRINE_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, Subterrous.id("ambience/endless_citrine"));

    public static final Supplier<SoundEvent> REDSUN = registerSoundEvent("ambience_disc_redsun");
    public static final ResourceKey<JukeboxSong> AMBIENCE_REDSUN_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, Subterrous.id("ambience/redsun"));

    public static final Supplier<SoundEvent> SCARLET_ASPHYXIATION = registerSoundEvent("ambience_disc_scarlet_asphyxiation");
    public static final ResourceKey<JukeboxSong> AMBIENCE_SCARLET_ASPHYXIATION_KEY = ResourceKey.create(Registries.JUKEBOX_SONG, Subterrous.id("ambience/scarlet_asphyxiation"));

    public static final Supplier<SoundEvent> CITRINE_PLACE = registerSoundEvent("citrine_place");
    public static final Supplier<SoundEvent> CITRINE_BREAK = registerSoundEvent("citrine_break");
    public static final Supplier<SoundEvent> CITRINE_HIT = registerSoundEvent("citrine_hit");
    public static final Supplier<SoundEvent> CITRINE_STEP = registerSoundEvent("citrine_step");
    public static final Supplier<SoundEvent> CITRINE_FALL = registerSoundEvent("citrine_fall");

    public static final Supplier<SoundEvent> AMETHYST_TWINKLE = registerSoundEvent("amethyst_twinkle");

    public static final Supplier<SoundEvent> CITRINE_ROSE_PLACE = registerSoundEvent("citrine_rose_place");
    public static final Supplier<SoundEvent> CITRINE_ROSE_BREAK = registerSoundEvent("citrine_rose_break");
    public static final Supplier<SoundEvent> CITRINE_ROSE_IGNITE = registerSoundEvent("citrine_rose_ignite");

    public static final Supplier<SoundEvent> BULWARK_EQUIP = registerSoundEvent("bulwark_equip"); //
    public static final Supplier<SoundEvent> BULWARK_PULL_UP = registerSoundEvent("bulwark_pull_up"); //
    public static final Supplier<SoundEvent> BULWARK_HOIST = registerSoundEvent("bulwark_hoist"); //
    public static final Supplier<SoundEvent> BULWARK_BASH_READIES = registerSoundEvent("bulwark_bash_readies"); //
    public static final Supplier<SoundEvent> BULWARK_BASH = registerSoundEvent("bulwark_bash");

    //public static final Holder<SoundEvent> NOTE_BLOCK_MIASMER = registerSoundReference("note_block_miasmer");

    private static Holder<SoundEvent> registerSoundReference(String id) {
        return NLServices.REGISTRY.registerForHolder(Subterrous.MOD_ID, id, BuiltInRegistries.SOUND_EVENT, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, id)));
    }

    private static Supplier<SoundEvent> registerSoundEvent(String id) {
        return NLServices.REGISTRY.register(Subterrous.MOD_ID, id, BuiltInRegistries.SOUND_EVENT, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, id)));
    }

    public static final Supplier<SoundType> REDSTONE_DUST = () -> new SoundType(1f, 1f,  REDSTONE_DUST_BREAK.get(),  REDSTONE_DUST_STEP.get(),  REDSTONE_DUST_PLACE.get(),  REDSTONE_DUST_HIT.get(),  REDSTONE_DUST_FALL.get());
    public static final Supplier<SoundType> WOLFRAM = () -> new SoundType(1f, 1f,  WOLFRAM_BREAK.get(),  WOLFRAM_STEP.get(),  WOLFRAM_PLACE.get(),  WOLFRAM_HIT.get(),  WOLFRAM_FALL.get());
    public static final Supplier<SoundType> WOLFRAM_ROD = () -> new SoundType(1f, 1.5f,  WOLFRAM_BREAK.get(),  WOLFRAM_STEP.get(),  WOLFRAM_PLACE.get(),  WOLFRAM_HIT.get(),  WOLFRAM_FALL.get());
    public static final Supplier<SoundType> REDSTONE_BORE = () -> new SoundType(1f, 1f,  REDSTONE_BORE_BREAK.get(),  SoundEvents.DEEPSLATE_STEP,  REDSTONE_BORE_PLACE.get(),  SoundEvents.DEEPSLATE_HIT,  SoundEvents.DEEPSLATE_FALL);
    public static final Supplier<SoundType> LIGHT_WOOD = () -> new SoundType(1f, 1f,  LIGHT_WOOD_BREAK.get(),  LIGHT_WOOD_STEP.get(),  LIGHT_WOOD_PLACE.get(),  LIGHT_WOOD_HIT.get(),  LIGHT_WOOD_FALL.get());
    public static final Supplier<SoundType> CITRINE = () -> new SoundType(1f, 1f,  CITRINE_BREAK.get(),  CITRINE_STEP.get(),  CITRINE_PLACE.get(),  CITRINE_HIT.get(),  CITRINE_FALL.get());
    public static final Supplier<SoundType> LUCENT_GLASS = () -> new SoundType(1f, 1f,  LUCENT_GLASS_BREAK.get(),  LUCENT_GLASS_STEP.get(),  LUCENT_GLASS_PLACE.get(),  LUCENT_GLASS_HIT.get(),  LUCENT_GLASS_FALL.get());
    public static final Supplier<SoundType> CITRINE_ROSE = () -> new SoundType(1f, 1f,  CITRINE_ROSE_BREAK.get(), SoundEvents.AZALEA_STEP,  CITRINE_ROSE_PLACE.get(),  SoundEvents.AZALEA_HIT,  SoundEvents.AZALEA_FALL);
    public static final Supplier<SoundType> ROOTWOOD = () -> new SoundType(1f, 1f,  ROOTWOOD_BREAK.get(),  ROOTWOOD_STEP.get(),  ROOTWOOD_PLACE.get(),  ROOTWOOD_HIT.get(),  ROOTWOOD_FALL.get());
    public static final Supplier<SoundType> MARLSTONE = () -> new SoundType(1f, 1f,  MARLSTONE_BREAK.get(),  MARLSTONE_STEP.get(),  MARLSTONE_PLACE.get(),  MARLSTONE_HIT.get(),  MARLSTONE_FALL.get());
    public static final Supplier<SoundType> REDSTONE_CRYSTAL = () -> new SoundType(1f, 1f,  REDSTONE_CRYSTAL_BREAK.get(),  REDSTONE_CRYSTAL_STEP.get(),  REDSTONE_CRYSTAL_PLACE.get(),  REDSTONE_CRYSTAL_HIT.get(),  REDSTONE_CRYSTAL_FALL.get());
    public static final Supplier<SoundType> REDSTONE_HEART = () -> new SoundType(1f, 1f,  SoundEvents.GLASS_BREAK,  REDSTONE_CRYSTAL_STEP.get(),  REDSTONE_CRYSTAL_PLACE.get(),  REDSTONE_CRYSTAL_HIT.get(),  REDSTONE_CRYSTAL_FALL.get());
    public static final Supplier<SoundType> GEM_TORCH = () -> new SoundType(1f, 1f,  GEM_TORCH_BREAK.get(),  GEM_TORCH_STEP.get(),  GEM_TORCH_PLACE.get(),  GEM_TORCH_HIT.get(),  GEM_TORCH_FALL.get());
    public static final Supplier<SoundType> SPARKGEL = () -> new SoundType(0.75f, 1f,  SPARKGEL_BREAK.get(),  SPARKGEL_STEP.get(),  SPARKGEL_PLACE.get(),  SPARKGEL_HIT.get(),  SPARKGEL_FALL.get());

    public static void register() {
    }
}
