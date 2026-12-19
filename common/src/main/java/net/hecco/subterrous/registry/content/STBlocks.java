package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.lib.blockFamilyCreator.BlockFamilyCreator;
import net.hecco.nexuslib.lib.blockFamilyCreator.MinMiningToolTier;
import net.hecco.nexuslib.lib.blockFamilyCreator.Mineables;
import net.hecco.nexuslib.lib.publicBlocks.PublicDoorBlock;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.*;
import net.hecco.subterrous.definition.block.RodBlock;
import net.hecco.subterrous.definition.client.sound.note_channel.NoteChannelEffect;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.minecraft.util.ColorRGBA;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.*;
import java.util.function.Supplier;

public class STBlocks {
    public static final ArrayList<Supplier<Block>> PICKAXE_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> AXE_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> SHOVEL_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> HOE_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> NEEDS_STONE_TOOL = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> NEEDS_IRON_TOOL = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> NEEDS_DIAMOND_TOOL = new ArrayList<>();

    //VEGETATION
    public static final Supplier<Block> GLOW_ISIDIA = registerBlock("glow_isidia", () -> new IsidiaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLOW_LICHEN).lightLevel((state) -> 7)));
    public static final Supplier<Block> OCHRE_LICHEN = registerBlock("ochre_lichen", () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_YELLOW).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> OCHRE_ISIDIA = registerBlock("ochre_isidia", () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_YELLOW).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> RUFOUS_LICHEN = registerBlock("rufous_lichen", () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> RUFOUS_ISIDIA = registerBlock("rufous_isidia", () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> VERDANT_LICHEN = registerBlock("verdant_lichen", () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_GREEN).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> VERDANT_ISIDIA = registerBlock("verdant_isidia", () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_GREEN).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> BICE_LICHEN = registerBlock("bice_lichen", () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.CLAY).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> BICE_ISIDIA = registerBlock("bice_isidia", () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.CLAY).replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> PINK_AZALEA_LILIES = registerBlockNoItem("pink_azalea_lilies", () -> new AzaleaLiliesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_PETALS)));
    public static final Supplier<Block> WHITE_AZALEA_LILIES = registerBlockNoItem("white_azalea_lilies", () -> new AzaleaLiliesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_PETALS)));
    public static final Supplier<Block> YELLOW_AZALEA_LILIES = registerBlockNoItem("yellow_azalea_lilies", () -> new AzaleaLiliesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.PINK_PETALS)));
    public static final Supplier<Block> CONFERVA = registerBlockNoItem("conferva", Mineables.HOE, () -> new ConfervaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GREEN).noCollission().instabreak().noOcclusion().replaceable().pushReaction(PushReaction.DESTROY).sound(SoundType.SMALL_DRIPLEAF)));
    public static final Supplier<Block> YELLOW_AZALEA_LEAVES = registerBlock("yellow_azalea_leaves", Mineables.HOE, () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES)));
    public static final Supplier<Block> YELLOW_AZALEA = registerBlock("yellow_azalea", Mineables.NONE, () -> new AzaleaVariantBlock(STGenerationRegistries.SaplingGenerators.YELLOW_AZALEA, BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA)));
    public static final Supplier<Block> POTTED_YELLOW_AZALEA = registerBlockNoItem("potted_yellow_azalea", Mineables.NONE, () -> new FlowerPotBlock(STBlocks.YELLOW_AZALEA.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_AZALEA)));
    public static final Supplier<Block> WHITE_AZALEA_LEAVES = registerBlock("white_azalea_leaves", Mineables.HOE, () -> new LeavesBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA_LEAVES)));
    public static final Supplier<Block> WHITE_AZALEA = registerBlock("white_azalea", Mineables.NONE, () -> new AzaleaVariantBlock(STGenerationRegistries.SaplingGenerators.WHITE_AZALEA, BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWERING_AZALEA)));
    public static final Supplier<Block> POTTED_WHITE_AZALEA = registerBlockNoItem("potted_white_azalea", Mineables.NONE, () -> new FlowerPotBlock(STBlocks.WHITE_AZALEA.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_AZALEA)));
    public static final Supplier<Block> MOSS_SETAE = registerBlock("moss_setae", Mineables.NONE, () -> new SetaeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SHORT_GRASS).sound(SoundType.WET_GRASS)));
    public static final Supplier<Block> TALL_MOSS_SETAE = registerBlock("tall_moss_setae", Mineables.NONE, () -> new TallSetaeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_GRASS).sound(SoundType.WET_GRASS)));

    //ROOTWOOD
    public static final Supplier<Block> ROOT_FRUIT = registerBlockNoItem("root_fruit", () -> new RootFruitBlock(BlockBehaviour.Properties.of().sound(SoundType.AZALEA).noCollission().noOcclusion().pushReaction(PushReaction.DESTROY).randomTicks()));
    public static final Supplier<Block> ROOTWOOD_ROOTLET = registerBlockNoItem("rootwood_rootlet", () -> new RootwoodRootletBlock(STGenerationRegistries.SaplingGenerators.ROOTWOOD, STGenerationRegistries.SaplingGenerators.UPSIDE_DOWN_ROOTWOOD, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).randomTicks().noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)));
    public static final Supplier<Block> POTTED_ROOTWOOD_ROOTLET = registerBlockNoItem("potted_rootwood_rootlet", () -> new FlowerPotBlock(ROOTWOOD_ROOTLET.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT)));

    public static final Supplier<Block> ROOTWOOD_SIGN = registerBlockNoItem("rootwood_sign", () -> new StandingSignBlock(STBlockItemRegistries.WoodTypes.ROOTWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> ROOTWOOD_WALL_SIGN = registerBlockNoItem("rootwood_wall_sign", () -> new WallSignBlock(STBlockItemRegistries.WoodTypes.ROOTWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).dropsLike(ROOTWOOD_SIGN.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> ROOTWOOD_HANGING_SIGN = registerBlockNoItem("rootwood_hanging_sign", () -> new CeilingHangingSignBlock(STBlockItemRegistries.WoodTypes.ROOTWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> ROOTWOOD_WALL_HANGING_SIGN = registerBlockNoItem("rootwood_wall_hanging_sign", () -> new WallHangingSignBlock(STBlockItemRegistries.WoodTypes.ROOTWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).dropsLike(ROOTWOOD_HANGING_SIGN.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));

    public static final Supplier<Block> VIRID_SIGN = registerBlockNoItem("virid_sign", () -> new StandingSignBlock(STBlockItemRegistries.WoodTypes.VIRID, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_SIGN).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> VIRID_WALL_SIGN = registerBlockNoItem("virid_wall_sign", () -> new WallSignBlock(STBlockItemRegistries.WoodTypes.VIRID, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_SIGN).dropsLike(VIRID_SIGN.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> VIRID_HANGING_SIGN = registerBlockNoItem("virid_hanging_sign", () -> new CeilingHangingSignBlock(STBlockItemRegistries.WoodTypes.VIRID, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_HANGING_SIGN).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));
    public static final Supplier<Block> VIRID_WALL_HANGING_SIGN = registerBlockNoItem("virid_wall_hanging_sign", () -> new WallHangingSignBlock(STBlockItemRegistries.WoodTypes.VIRID, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_WALL_HANGING_SIGN).dropsLike(VIRID_HANGING_SIGN.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));


    //NOTE CHANNELS
    public static final Supplier<Block> NOTE_CHANNEL_BASE = registerBlockNoItem("note_channel_base", Mineables.AXE, () -> new NoteChannelBaseBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.NOTE_BLOCK).pushReaction(PushReaction.BLOCK)));
    public static final Supplier<Block> NOTE_CHANNEL = registerBlock("note_channel", Mineables.AXE, () -> new NoteChannelBlock(NoteChannelEffect.NONE, BlockBehaviour.Properties.ofFullCopy(Blocks.NOTE_BLOCK).pushReaction(PushReaction.BLOCK)));
//    public static final Supplier<Block> VIBRATO_NOTE_CHANNEL = registerBlockNoItem("vibrato_note_channel", Mineables.AXE, () -> new NoteChannelBlock(NoteChannelEffect.VIBRATO, BlockBehaviour.Properties.ofFullCopy(Blocks.NOTE_BLOCK).pushReaction(PushReaction.BLOCK)));
//    public static final Supplier<Block> PITCH_SHIFT_UP_NOTE_CHANNEL = registerBlockNoItem("pitch_shift_up_note_channel", Mineables.AXE, () -> new NoteChannelBlock(NoteChannelEffect.PITCH_SHIFT_UP, BlockBehaviour.Properties.ofFullCopy(Blocks.NOTE_BLOCK).pushReaction(PushReaction.BLOCK)));
//    public static final Supplier<Block> PITCH_SHIFT_DOWN_NOTE_CHANNEL = registerBlockNoItem("pitch_shift_down_note_channel", Mineables.AXE, () -> new NoteChannelBlock(NoteChannelEffect.PITCH_SHIFT_DOWN, BlockBehaviour.Properties.ofFullCopy(Blocks.NOTE_BLOCK).pushReaction(PushReaction.BLOCK)));

    //AMETHYST & CITRINE
    public static final Supplier<Block> CITRINE_BLOCK = registerBlock("citrine_block", Mineables.PICKAXE, () -> new CitrineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(1.5f).sound(STSounds.CITRINE.get()).requiresCorrectToolForDrops().noOcclusion()));
    public static final Supplier<Block> BUDDING_CITRINE = registerBlock("budding_citrine", Mineables.PICKAXE, () -> new BuddingCitrineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(1.5f).sound(STSounds.CITRINE.get()).requiresCorrectToolForDrops().randomTicks()));
    public static final Supplier<Block> SMALL_CITRINE_BUD = registerBlock("small_citrine_bud", Mineables.PICKAXE, () -> new CitrineClusterBlock(3.0F, 4.0F, BlockBehaviour.Properties.ofFullCopy(Blocks.SMALL_AMETHYST_BUD).lightLevel((p_152632_) -> 2).sound(STSounds.CITRINE.get())));
    public static final Supplier<Block> MEDIUM_CITRINE_BUD = registerBlock("medium_citrine_bud", Mineables.PICKAXE, () -> new CitrineClusterBlock(4.0F, 3.0F, BlockBehaviour.Properties.ofFullCopy(Blocks.MEDIUM_AMETHYST_BUD).lightLevel((p_152632_) -> 3).sound(STSounds.CITRINE.get())));
    public static final Supplier<Block> LARGE_CITRINE_BUD = registerBlock("large_citrine_bud", Mineables.PICKAXE, () -> new CitrineClusterBlock(5.0F, 3.0F, BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD).lightLevel((p_152632_) -> 5).sound(STSounds.CITRINE.get())));
    public static final Supplier<Block> CITRINE_CLUSTER = registerBlock("citrine_cluster", Mineables.PICKAXE, () -> new CitrineClusterBlock(7.0F, 3.0F, BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_CLUSTER).lightLevel((p_152632_) -> 7).sound(STSounds.CITRINE.get())));
    public static final Supplier<Block> GLIMMERING_ROSEBUD = registerBlock("glimmering_rosebud", Mineables.NONE, () -> new CitrineRoseCropBlock(BlockBehaviour.Properties.ofFullCopy(STBlocks.CITRINE_CLUSTER.get()).sound(SoundType.AZALEA).randomTicks().noCollission().instabreak()));
    public static final Supplier<Block> POTTED_GLIMMERING_ROSEBUD = registerBlockNoItem("potted_glimmering_rosebud", Mineables.NONE, () -> new FlowerPotBlock(GLIMMERING_ROSEBUD.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.POTTED_POPPY)));
    public static final Supplier<Block> CITRINE_ROSE = registerBlock("citrine_rose", Mineables.NONE, () -> new CitrineRoseBlock(BlockBehaviour.Properties.ofFullCopy(STBlocks.CITRINE_CLUSTER.get()).sound(STSounds.CITRINE_ROSE.get()).noCollission().randomTicks().lightLevel(s -> s.getValue(CitrineRoseBlock.CHARGES))));
    public static final Supplier<Block> POTTED_CITRINE_ROSE = registerBlockNoItem("potted_citrine_rose", () -> new PottedCitrineRoseBlock(STBlocks.CITRINE_ROSE.get(), BlockBehaviour.Properties.ofFullCopy(Blocks.FLOWER_POT).lightLevel(s -> s.getValue(CitrineRoseBlock.CHARGES))));
    public static final Supplier<Block> LUCENT_GLASS = registerBlock("lucent_glass", () -> new LucentGlassBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).sound(STSounds.LUCENT_GLASS.get()).lightLevel(state -> 8)));
    public static final Supplier<Block> LUCENT_GLASS_PANE = registerBlock("lucent_glass_pane", () -> new LucentGlassPaneBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS_PANE).sound(STSounds.LUCENT_GLASS.get()).lightLevel(state -> 8)));
    public static final Supplier<Block> CALIBRATED_DAYLIGHT_DETECTOR = registerBlock("calibrated_daylight_detector", Mineables.AXE, () -> new CalibratedDaylightDetectorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.DAYLIGHT_DETECTOR)));

    public static final Supplier<Block> CHISELED_AMETHYST = registerBlock("chiseled_amethyst", Mineables.PICKAXE, () -> new AmethystBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK)));
    public static final Supplier<Block> CHISELED_CITRINE = registerBlock("chiseled_citrine", Mineables.PICKAXE, () -> new CitrineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(1.5f).sound(STSounds.CITRINE.get()).requiresCorrectToolForDrops()));
    public static final Supplier<Block> CHISELED_AMETRINE = registerBlock("chiseled_ametrine", Mineables.PICKAXE, () -> new AmetrineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1.5f).sound(SoundType.AMETHYST).requiresCorrectToolForDrops()));

    public static final Supplier<Block> AMETRINE_BLOCK = registerBlock("ametrine_block", Mineables.PICKAXE, () -> new AmetrineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1.5f).sound(SoundType.AMETHYST).requiresCorrectToolForDrops()));
    public static final Supplier<Block> BUDDING_AMETRINE = registerBlock("budding_ametrine", Mineables.PICKAXE, () -> new BuddingAmetrineBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).strength(1.5f).sound(SoundType.AMETHYST).requiresCorrectToolForDrops().randomTicks()));

    public static final Supplier<Block> AMETHYST_TORCH = registerBlockNoItem("amethyst_torch", Mineables.NONE, () -> new CrystalTorchBlock(STParticles.AMETHYST_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> AMETHYST_WALL_TORCH = registerBlockNoItem("amethyst_wall_torch", Mineables.NONE, () -> new CrystalWallTorchBlock(STParticles.AMETHYST_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(AMETHYST_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> CITRINE_TORCH = registerBlockNoItem("citrine_torch", Mineables.NONE, () -> new CrystalTorchBlock(STParticles.CITRINE_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 13)));
    public static final Supplier<Block> CITRINE_WALL_TORCH = registerBlockNoItem("citrine_wall_torch", Mineables.NONE, () -> new CrystalWallTorchBlock(STParticles.CITRINE_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(CITRINE_TORCH.get()).lightLevel(state -> 13)));
    public static final Supplier<Block> QUARTZ_TORCH = registerBlockNoItem("quartz_torch", Mineables.NONE, () -> new CrystalTorchBlock(STParticles.QUARTZ_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> QUARTZ_WALL_TORCH = registerBlockNoItem("quartz_wall_torch", Mineables.NONE, () -> new CrystalWallTorchBlock(STParticles.QUARTZ_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(QUARTZ_TORCH.get()).lightLevel(state -> 12)));

    public static final Supplier<Block> EMERALD_TORCH = registerBlockNoItem("emerald_torch", Mineables.NONE, () -> new CrystalTorchBlock(STParticles.EMERALD_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> EMERALD_WALL_TORCH = registerBlockNoItem("emerald_wall_torch", Mineables.NONE, () -> new CrystalWallTorchBlock(STParticles.EMERALD_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(EMERALD_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> DIAMOND_TORCH = registerBlockNoItem("diamond_torch", Mineables.NONE, () -> new CrystalTorchBlock(STParticles.DIAMOND_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> DIAMOND_WALL_TORCH = registerBlockNoItem("diamond_wall_torch", Mineables.NONE, () -> new CrystalWallTorchBlock(STParticles.DIAMOND_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(DIAMOND_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> LAPIS_TORCH = registerBlockNoItem("lapis_torch", Mineables.NONE, () -> new CrystalTorchBlock(STParticles.LAPIS_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
    public static final Supplier<Block> LAPIS_WALL_TORCH = registerBlockNoItem("lapis_wall_torch", Mineables.NONE, () -> new CrystalWallTorchBlock(STParticles.LAPIS_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(LAPIS_TORCH.get()).lightLevel(state -> 12)));

    //REDSTONE
    public static final Supplier<Block> REDSTONE_CRUST = registerBlock("redstone_crust", Mineables.PICKAXE, () -> new RedstoneCrustBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).sound(STSounds.REDSTONE_CRYSTAL.get()).instrument(NoteBlockInstrument.BASEDRUM).strength(1.5F, 6.0F).requiresCorrectToolForDrops()));
    public static final Supplier<Block> DEEPSLATE_REDSTONE_CRUST = registerBlock("deepslate_redstone_crust", Mineables.PICKAXE, () -> new RedstoneCrustBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).sound(STSounds.REDSTONE_CRYSTAL.get()).instrument(NoteBlockInstrument.BASEDRUM).strength(3.0F, 6.0F).requiresCorrectToolForDrops()));
    public static final Supplier<Block> REDSTONE_BUDS = registerBlock("redstone_buds", Mineables.PICKAXE, () -> new RedstoneBudsBlock(BlockBehaviour.Properties.of().mapColor(MapColor.NONE).offsetType(BlockBehaviour.OffsetType.XZ).sound(STSounds.REDSTONE_CRYSTAL.get()).noOcclusion().noCollission().strength(0.6F, 1.0F)));
    public static final Supplier<Block> REDSTONE_CLUSTER = registerBlock("redstone_cluster", Mineables.PICKAXE, () -> new RedstoneClusterBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).sound(STSounds.REDSTONE_CRYSTAL.get()).noOcclusion().noCollission().strength(0.8F, 1.0F).lightLevel((state) -> 3)));
    public static final Supplier<Block> REDSTONE_CRYSTAL_BLOCK = registerBlock("redstone_crystal_block", Mineables.PICKAXE, () -> new RedstoneCrystalBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().sound(STSounds.REDSTONE_CRYSTAL.get()).strength(1.4F).lightLevel((state) -> state.getValue(RedstoneCrystalBlock.PULSE_POWER) == 0 ? 0 : 10)));
    public static final Supplier<Block> REDSTONE_HEART = registerBlock("redstone_heart", Mineables.PICKAXE, () -> new RedstoneHeartBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().sound(STSounds.REDSTONE_HEART.get()).strength(2.8F).lightLevel((state) -> 10)));
    public static final Supplier<Block> CALIBRATED_REDSTONE_HEART = registerBlock("calibrated_redstone_heart", Mineables.PICKAXE, () -> new CalibratedRedstoneHeartBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).isRedstoneConductor((blockState, blockGetter, blockPos) -> false).sound(STSounds.REDSTONE_HEART.get()).strength(1.2F).lightLevel((state) -> 6)));
    public static final Supplier<Block> REDSTONE_NODE = registerBlock("redstone_node", Mineables.PICKAXE, () -> new RedstoneNodeBlock(BlockBehaviour.Properties.of().noOcclusion().strength(0.5F).sound(SoundType.METAL)));
    public static final Map<DyeColor, Supplier<Block>> INVENTORY_NODES = new HashMap<>();

    private static void registerInventoryNodes() {
        for (DyeColor color : Arrays.stream(DyeColor.values()).limit(16).toList()) {
            INVENTORY_NODES.put(color, registerBlock(color.getName() + "_inventory_node", Mineables.AXE, () -> new InventoryNodeBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LEVER).sound(STSounds.LIGHT_WOOD.get()).lightLevel(state -> state.getValue(BlockStateProperties.POWERED) ? 8 : 0), color.getName())));
        }
    }

    public static final Supplier<Block> LEDGER_LECTERN = registerBlockNoItem("ledger_lectern", Mineables.AXE, () -> new LedgerLecternBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LECTERN).dropsLike(Blocks.LECTERN)));
    public static final Supplier<Block> MIASMER_HEAD = registerBlock("miasmer_head", Mineables.PICKAXE, MinMiningToolTier.NONE, () -> new MiasmerHeadBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_RED).requiresCorrectToolForDrops().sound(STSounds.REDSTONE_CRYSTAL.get()).strength(2.0F)), new Item.Properties().rarity(Rarity.UNCOMMON));
    //.instrument(STNoteBlockInstruments.MIASMER)

    public static final Supplier<Block> SPARKGEL_BLOCK = registerBlock("sparkgel_block", Mineables.NONE, () -> new SparkgelBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SLIME_BLOCK).sound(STSounds.SPARKGEL.get()).mapColor(MapColor.COLOR_RED)));
    public static final Supplier<Block> REDSTONE_BORE = registerBlock("redstone_bore", Mineables.PICKAXE, () -> new RedstoneBoreBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(5.0F, 200.0F).noOcclusion().sound(STSounds.REDSTONE_BORE.get()).mapColor(MapColor.GLOW_LICHEN)));
    public static final Supplier<Block> DNT = registerBlock("dnt", Mineables.NONE, () -> new DntBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TNT).sound(SoundType.STONE).instabreak().ignitedByLava().isRedstoneConductor((a, b, c) -> false)));
    public static final Supplier<Block> REDSTONE_LANTERN = registerBlock("redstone_lantern", Mineables.PICKAXE, () -> new RedstoneLanternBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).lightLevel((state) -> Math.round(state.getValue(RedstoneLanternBlock.POWER) * 0.5f))));
    public static final Supplier<Block> STOCHASTOR = registerBlock("stochastor", Mineables.NONE, () -> new StochastorBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.REPEATER)));
    public static final Supplier<Block> ERYTHMITE_EGGS = registerBlock("erythmite_eggs", Mineables.NONE, () -> new ErythmiteEggsBlock(BlockBehaviour.Properties.of().mapColor(MapColor.NONE).sound(SoundType.FROGSPAWN).instabreak().noOcclusion().noCollission().strength(0.6F, 1.0F).randomTicks().lightLevel((s) -> s.getValue(ErythmiteEggsBlock.AGE) * 2)));

    //ILLUNAR
//    public static final Supplier<Block> ILLUMYCELIUM = registerBlock("illumycelium", Mineables.PICKAXE, () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).sound(SoundType.STONE).strength(1.5F, 6.0F).requiresCorrectToolForDrops()));
//    public static final Supplier<Block> DEEPSLATE_ILLUMYCELIUM = registerBlock("deepslate_illumycelium", Mineables.PICKAXE, () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).sound(SoundType.DEEPSLATE).strength(3.0F, 6.0F).requiresCorrectToolForDrops()));

    //WOLFRAM
    public static final Supplier<Block> WOLFRAM_ORE = registerBlock("wolfram_ore", Mineables.PICKAXE, MinMiningToolTier.IRON, () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).strength(3.0F, 3.0F)), new Item.Properties());
    public static final Supplier<Block> DEEPSLATE_WOLFRAM_ORE = registerBlock("deepslate_wolfram_ore", Mineables.PICKAXE, MinMiningToolTier.IRON, () -> new DropExperienceBlock(UniformInt.of(3, 7), BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_IRON_ORE).strength(4.5F, 3.0F)), new Item.Properties());
    public static final Supplier<Block> RAW_WOLFRAM_BLOCK = registerBlock("raw_wolfram_block", Mineables.PICKAXE, MinMiningToolTier.IRON, () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK).mapColor(MapColor.GLOW_LICHEN).strength(7.0F, 200.0F).pushReaction(PushReaction.BLOCK)), new Item.Properties());
    public static final Supplier<Block> WOLFRAM_BLOCK = registerBlock("wolfram_block", Mineables.PICKAXE, MinMiningToolTier.IRON, () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).sound(STSounds.WOLFRAM.get()).mapColor(MapColor.GLOW_LICHEN).strength(7.0F, 200.0F).pushReaction(PushReaction.BLOCK)), new Item.Properties());
    public static final Supplier<Block> WOLFRAM_ROD = registerBlockNoItem("wolfram_rod", Mineables.PICKAXE, MinMiningToolTier.NONE, () -> new RodBlock(BlockBehaviour.Properties.ofFullCopy(WOLFRAM_BLOCK.get()).strength(3F, 200.0F).sound(STSounds.WOLFRAM_ROD.get()).noOcclusion()));
//    public static final Supplier<Block> WOLFRAM_ANVIL = registerBlock("wolfram_anvil", Mineables.PICKAXE, MinMiningToolTier.IRON, () -> new WolframAnvilBlock(BlockBehaviour.Properties.ofFullCopy(WOLFRAM_BLOCK.get()).sound(SoundType.ANVIL).pushReaction(PushReaction.BLOCK)), new Item.Properties());

    //MISC
    public static final Supplier<Block> MARL = registerBlock("marl", Mineables.SHOVEL, () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY).strength(0.8f)));
    public static final Supplier<Block> GRUS = registerBlock("grus", Mineables.SHOVEL, () -> new ColoredFallingBlock(new ColorRGBA(-9542316), BlockBehaviour.Properties.ofFullCopy(Blocks.GRAVEL).mapColor(MapColor.TERRACOTTA_BROWN)));

    public static final Map<DyeColor, Supplier<Block>> GLASS_BULBS = new HashMap<>();

    private static void registerColoredGlassBulbs() {
        GLASS_BULBS.put(null, registerBlock("glass_bulb", Mineables.PICKAXE, () -> new GlassBulbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).mapColor(MapColor.NONE).lightLevel((state) -> state.getValue(BlockStateProperties.LIT) ? 12 : 0))));
        for (DyeColor color : DyeColor.values()) {
            GLASS_BULBS.put(color, registerBlock(color.getName() + "_glass_bulb", Mineables.PICKAXE, () -> new GlassBulbBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN).mapColor(MapColor.NONE).lightLevel((state) -> state.getValue(BlockStateProperties.LIT) ? 12 : 0))));
        }
    }

    public static final Supplier<Block> ANDESITE_PILLAR = registerBlock("andesite_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE)));
    public static final Supplier<Block> DIORITE_PILLAR = registerBlock("diorite_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE)));
    public static final Supplier<Block> GRANITE_PILLAR = registerBlock("granite_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE)));
    public static final Supplier<Block> DACITE_PILLAR = registerBlock("dacite_pillar", () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));

    public static final Supplier<Block> ROOTWOOD_DOOR = registerBlock("rootwood_door", () -> new PublicDoorBlock(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_DOOR).sound(STSounds.ROOTWOOD.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));

    public static final BlockFamilyCreator ROOTWOOD = new BlockFamilyCreator(Subterrous.MOD_ID, "rootwood", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).strength(2.0f, 5.0f).sound(STSounds.ROOTWOOD.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY))
            .planks()
            .stairs().slab()
            .logs(true, false, false, true, true)
            .addExistingBlock("rootwood_door", ROOTWOOD_DOOR, Mineables.AXE, MinMiningToolTier.NONE, (family) -> List.of())
            .trapdoor(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, true)
            .fence(true).fenceGate(STBlockItemRegistries.WoodTypes.ROOTWOOD)
            .button(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, true, false, 15)
            .pressurePlate(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, true, false);

    public static final BlockFamilyCreator VIRID = new BlockFamilyCreator(Subterrous.MOD_ID, "virid", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).mapColor(DyeColor.LIME).sound(SoundType.CHERRY_WOOD))
            .planks()
            .stairs().slab()
            .logs(true, false, true, false, true)
            .door(STBlockItemRegistries.BlockSetTypes.VIRID, true).trapdoor(STBlockItemRegistries.BlockSetTypes.VIRID, true)
            .fence(true).fenceGate(STBlockItemRegistries.WoodTypes.VIRID)
            .button(STBlockItemRegistries.BlockSetTypes.VIRID, true, false, 15)
            .pressurePlate(STBlockItemRegistries.BlockSetTypes.VIRID, true, false);

//    public static final Supplier<Block> ARCHIVY_STEM = registerBlock("archivy_stem", Mineables.AXE, () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(MapColor.COLOR_LIGHT_GREEN)));
//    public static final Supplier<Block> ARCHIVY_CORDON = registerBlock("archivy_cordon", Mineables.AXE, () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(MapColor.COLOR_LIGHT_GREEN)));
//    public static final Supplier<Block> ARCHIVY_TENDRIL = registerBlock("archivy_tendril", Mineables.AXE, () -> new ArchivyTendrilBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LOG).mapColor(MapColor.COLOR_LIGHT_GREEN)));


    //STONES
    public static final BlockFamilyCreator GRANITE_EXTENSION = new BlockFamilyCreator(Subterrous.MOD_ID, "granite", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_GRANITE))
            .addExistingBlock("granite_pillar", GRANITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, (family) -> List.of())
            .block("polished", "bricks", "granite", Mineables.PICKAXE, true).updateAffixes("polished", "brick").stairs().slab().wall();
    public static final BlockFamilyCreator ANDESITE_EXTENSION = new BlockFamilyCreator(Subterrous.MOD_ID, "andesite", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_ANDESITE))
            .addExistingBlock("andesite_pillar", ANDESITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, (family) -> List.of())
            .block("polished", "bricks", "andesite", Mineables.PICKAXE, true).updateAffixes("polished", "brick").stairs().slab().wall()
            ;
    public static final BlockFamilyCreator DIORITE_EXTENSION = new BlockFamilyCreator(Subterrous.MOD_ID, "diorite", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DIORITE))
            .addExistingBlock("diorite_pillar", DIORITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, (family) -> List.of())
            .block("polished", "bricks", "diorite", Mineables.PICKAXE, true).updateAffixes("polished", "brick").stairs().slab().wall();
    public static final BlockFamilyCreator DACITE = new BlockFamilyCreator(Subterrous.MOD_ID, "dacite", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY))
            .block("", "", "dacite", Mineables.PICKAXE, true).stairs().slab().wall()
            .block("polished", "", "dacite", Mineables.PICKAXE, true).stairs().slab()
            .addExistingBlock("dacite_pillar", DACITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, (family) -> List.of())
            .block("polished", "bricks", "dacite", Mineables.PICKAXE, true).updateAffixes("polished", "brick").stairs().slab().wall();
    public static final BlockFamilyCreator SHALE = new BlockFamilyCreator(Subterrous.MOD_ID, "shale", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).strength(1.5f, 2f))
            .block("", "", "shale", Mineables.PICKAXE, false).stairs().slab().wall()
            .block("", "bricks", "shale", Mineables.PICKAXE, false).updateAffixes("", "brick").stairs().slab().wall();

    public static final BlockFamilyCreator ARKOSE = new BlockFamilyCreator(Subterrous.MOD_ID, "arkose", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SANDSTONE).mapColor(MapColor.TERRACOTTA_GRAY).strength(1.0f))
            .block("", "", "arkose", Mineables.PICKAXE, false).stairs().slab().wall()
            .block("cut", "", "arkose", Mineables.PICKAXE, false).slab()
            .block("smooth", "", "arkose", Mineables.PICKAXE, false).stairs().slab().wall();

    public static final BlockFamilyCreator GABBRO = new BlockFamilyCreator(Subterrous.MOD_ID, "gabbro", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF))
            .block("", "", "gabbro", Mineables.PICKAXE, true).stairs().slab().wall()
            .block("polished", "", "gabbro", Mineables.PICKAXE, true).stairs().slab().wall()
            .block("", "bricks", "gabbro", Mineables.PICKAXE, true).updateAffixes("", "brick").stairs().slab().wall().block("chiseled", "bricks", "gabbro", Mineables.PICKAXE, true)
            .block("", "tiles", "gabbro", Mineables.PICKAXE, true).updateAffixes("", "tile").stairs().slab().wall()
            ;

    public static final BlockFamilyCreator MARLSTONE = new BlockFamilyCreator(Subterrous.MOD_ID, "marlstone", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE).sound(STSounds.MARLSTONE.get()).mapColor(MapColor.COLOR_LIGHT_GRAY))
            .block("", "", "marlstone", Mineables.PICKAXE, true).setRecipeGroup("marlstone_stairs").stairs().setRecipeGroup("marlstone_slab").slab().setRecipeGroup("marlstone_wall").wall().resetRecipeGroup()
            .resetRecipeGroup().block("", "bricks", "marlstone", Mineables.PICKAXE, true).updateAffixes("", "brick").setRecipeGroup("marlstone_brick_stairs").stairs().setRecipeGroup("marlstone_brick_slab").slab().setRecipeGroup("marlstone_brick_wall").wall().resetRecipeGroup();
    public static final BlockFamilyCreator GRAY_BRICKS = new BlockFamilyCreator(Subterrous.MOD_ID, "gray", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(MapColor.COLOR_LIGHT_GRAY))
            .block("", "bricks", "gray", Mineables.PICKAXE, true).updateAffixes("", "brick").stairs().slab().wall();

    public static final BlockFamilyCreator AMETHYST = new BlockFamilyCreator(Subterrous.MOD_ID, "amethyst", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK))
            .block("cut", "", "amethyst", Mineables.PICKAXE, true).stairs().slab();

    public static final BlockFamilyCreator CITRINE = new BlockFamilyCreator(Subterrous.MOD_ID, "citrine", () -> BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(1.5f).sound(STSounds.CITRINE.get()).requiresCorrectToolForDrops())
            .block("cut", "", "citrine", Mineables.PICKAXE, true).stairs().slab();

    public static final BlockFamilyCreator AMETRINE = new BlockFamilyCreator(Subterrous.MOD_ID, "ametrine", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK))
            .block("cut", "", "ametrine", Mineables.PICKAXE, true).stairs().slab();

    public static final Map<DyeColor, BlockFamilyCreator> DYED_MARLSTONE = new HashMap<>();
    public static final Map<DyeColor, Supplier<Block>> GLAZED_MARLSTONE = new HashMap<>();

    private static void registerDyedMarlstone() {
        for (DyeColor color : DyeColor.values()) {
            DYED_MARLSTONE.put(color, new BlockFamilyCreator(Subterrous.MOD_ID, color.getName() + "_marlstone", () -> BlockBehaviour.Properties.ofFullCopy(Blocks.CALCITE).sound(STSounds.MARLSTONE.get()).mapColor(color))
                    .block("", "", color.getName() + "_marlstone", Mineables.PICKAXE, true).setRecipeGroup("marlstone_stairs").stairs().setRecipeGroup("marlstone_slab").slab().setRecipeGroup("marlstone_wall").wall().resetRecipeGroup()
                    .resetRecipeGroup().block("", "bricks", color.getName() + "_marlstone", Mineables.PICKAXE, true).updateAffixes("", "brick").setRecipeGroup("marlstone_brick_stairs").stairs().setRecipeGroup("marlstone_brick_slab").slab().setRecipeGroup("marlstone_brick_wall").wall().resetRecipeGroup()
            );
            GLAZED_MARLSTONE.put(color, registerBlock(color.getName() + "_glazed_marlstone", Mineables.PICKAXE, () -> new GlazedTerracottaBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).sound(STSounds.MARLSTONE.get()).mapColor(color).pushReaction(PushReaction.PUSH_ONLY))));
        }
    }

    public static <T extends Block> Supplier<T> registerBlock(String id, Supplier<T> block) {
        return NLServices.REGISTRY.registerBlock(Subterrous.MOD_ID, id, block);
    }

    public static <T extends Block> Supplier<T> registerBlock(String id, Mineables mineable, Supplier<T> block) {
        var registeredBlock = NLServices.REGISTRY.registerBlock(Subterrous.MOD_ID, id, block);
        switch (mineable) {
            case PICKAXE -> PICKAXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case AXE -> AXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case SHOVEL -> SHOVEL_MINEABLE.add((Supplier<Block>) registeredBlock);
            case HOE -> HOE_MINEABLE.add((Supplier<Block>) registeredBlock);
        }
        return registeredBlock;
    }

    public static <T extends Block> Supplier<T> registerBlock(String id, Mineables mineable, MinMiningToolTier minMiningToolTier, Supplier<T> block, Item.Properties itemProperties) {
        var registeredBlock = NLServices.REGISTRY.registerBlock(Subterrous.MOD_ID, id, block, itemProperties);
        switch (mineable) {
            case PICKAXE -> PICKAXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case AXE -> AXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case SHOVEL -> SHOVEL_MINEABLE.add((Supplier<Block>) registeredBlock);
            case HOE -> HOE_MINEABLE.add((Supplier<Block>) registeredBlock);
        }

        switch (minMiningToolTier) {
            case STONE -> NEEDS_STONE_TOOL.add((Supplier<Block>) registeredBlock);
            case IRON -> NEEDS_IRON_TOOL.add((Supplier<Block>) registeredBlock);
            case DIAMOND -> NEEDS_DIAMOND_TOOL.add((Supplier<Block>) registeredBlock);
        }
        return registeredBlock;
    }

    public static <T extends Block> Supplier<T> registerBlockNoItem(String id, Supplier<T> block) {
        return NLServices.REGISTRY.registerBlockNoItem(Subterrous.MOD_ID, id, block);
    }

    public static <T extends Block> Supplier<T> registerBlockNoItem(String id, Mineables mineable, MinMiningToolTier minMiningToolTier, Supplier<T> block) {
        var registeredBlock = NLServices.REGISTRY.registerBlockNoItem(Subterrous.MOD_ID, id, block);
        switch (mineable) {
            case PICKAXE -> PICKAXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case AXE -> AXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case SHOVEL -> SHOVEL_MINEABLE.add((Supplier<Block>) registeredBlock);
            case HOE -> HOE_MINEABLE.add((Supplier<Block>) registeredBlock);
        }

        switch (minMiningToolTier) {
            case STONE -> NEEDS_STONE_TOOL.add((Supplier<Block>) registeredBlock);
            case IRON -> NEEDS_IRON_TOOL.add((Supplier<Block>) registeredBlock);
            case DIAMOND -> NEEDS_DIAMOND_TOOL.add((Supplier<Block>) registeredBlock);
        }
        return registeredBlock;
    }

    public static <T extends Block> Supplier<T> registerBlockNoItem(String id, Mineables mineable, Supplier<T> block) {
        var registeredBlock = NLServices.REGISTRY.registerBlockNoItem(Subterrous.MOD_ID, id, block);
        switch (mineable) {
            case PICKAXE -> PICKAXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case AXE -> AXE_MINEABLE.add((Supplier<Block>) registeredBlock);
            case SHOVEL -> SHOVEL_MINEABLE.add((Supplier<Block>) registeredBlock);
            case HOE -> HOE_MINEABLE.add((Supplier<Block>) registeredBlock);
        }
        return registeredBlock;
    }

    public static void register() {
        registerColoredGlassBulbs();
        registerDyedMarlstone();
        registerInventoryNodes();
    }
}
