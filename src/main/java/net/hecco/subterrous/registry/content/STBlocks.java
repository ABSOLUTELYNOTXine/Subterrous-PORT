package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.SubterrousForge;
import net.hecco.subterrous.definition.block.RootFruitBlock;
import net.hecco.subterrous.definition.block.RootwoodRootletBlock;
import net.hecco.subterrous.definition.block.IsidiaBlock;
import net.hecco.subterrous.definition.block.ConfervaBlock;
import net.hecco.subterrous.definition.block.SetaeBlock;
import net.hecco.subterrous.definition.block.TallSetaeBlock;
import net.hecco.subterrous.definition.block.AzaleaLiliesBlock;
import net.hecco.subterrous.definition.block.AzaleaVariantBlock;
import net.hecco.subterrous.definition.block.CitrineBlock;
import net.hecco.subterrous.definition.block.AmetrineBlock;
import net.hecco.subterrous.definition.block.BuddingCitrineBlock;
import net.hecco.subterrous.definition.block.BuddingAmetrineBlock;
import net.hecco.subterrous.definition.block.CitrineClusterBlock;
import net.hecco.subterrous.definition.block.CitrineRoseCropBlock;
import net.hecco.subterrous.definition.block.CitrineRoseBlock;
import net.hecco.subterrous.definition.block.PottedCitrineRoseBlock;
import net.hecco.subterrous.definition.block.CrystalTorchBlock;
import net.hecco.subterrous.definition.block.CrystalWallTorchBlock;
import net.hecco.subterrous.definition.block.GlassBulbBlock;
import net.hecco.subterrous.definition.block.LucentGlassBlock;
import net.hecco.subterrous.definition.block.LucentGlassPaneBlock;
import net.hecco.subterrous.definition.block.CalibratedDaylightDetectorBlock;
import net.hecco.subterrous.definition.block.RedstoneCrustBlock;
import net.hecco.subterrous.definition.block.RedstoneBudsBlock;
import net.hecco.subterrous.definition.block.RedstoneClusterBlock;
import net.hecco.subterrous.registry.Mineables;
import net.hecco.subterrous.registry.MinMiningToolTier;
import net.hecco.subterrous.registry.STBlockFamilyCreator;
import net.hecco.subterrous.registry.STGenerationRegistries;
import net.hecco.subterrous.registry.STRegistries;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SandBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.GlowLichenBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class STBlocks {
    public static final ArrayList<Supplier<Block>> PICKAXE_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> AXE_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> SHOVEL_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> HOE_MINEABLE = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> NEEDS_STONE_TOOL = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> NEEDS_IRON_TOOL = new ArrayList<>();
    public static final ArrayList<Supplier<Block>> NEEDS_DIAMOND_TOOL = new ArrayList<>();
    private static final Map<DyeColor, STBlockFamilyCreator> DYED_MARLSTONE = new HashMap<>();
    public static final Map<DyeColor, Supplier<Block>> GLASS_BULBS = new LinkedHashMap<>();

    public static final Supplier<Block> CONFERVA = STRegistries.registerBlockNoItem(
            "conferva",
            () -> new ConfervaBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .noCollission()
                    .instabreak()
                    .noOcclusion()
                    .replaceable()
                    .pushReaction(PushReaction.DESTROY)
                    .sound(SoundType.SMALL_DRIPLEAF))
    );
    public static final Supplier<Block> MOSS_SETAE = registerBlock(
            "moss_setae",
            () -> new SetaeBlock(BlockBehaviour.Properties.copy(Blocks.GRASS).sound(SoundType.WET_GRASS))
    );
    public static final Supplier<Block> TALL_MOSS_SETAE = registerBlock(
            "tall_moss_setae",
            () -> new TallSetaeBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS).sound(SoundType.WET_GRASS))
    );

    public static final Supplier<Block> PINK_AZALEA_LILIES = STRegistries.registerBlockNoItem(
            "pink_azalea_lilies",
            () -> new AzaleaLiliesBlock(BlockBehaviour.Properties.copy(Blocks.PINK_PETALS))
    );
    public static final Supplier<Block> WHITE_AZALEA_LILIES = STRegistries.registerBlockNoItem(
            "white_azalea_lilies",
            () -> new AzaleaLiliesBlock(BlockBehaviour.Properties.copy(Blocks.PINK_PETALS))
    );
    public static final Supplier<Block> YELLOW_AZALEA_LILIES = STRegistries.registerBlockNoItem(
            "yellow_azalea_lilies",
            () -> new AzaleaLiliesBlock(BlockBehaviour.Properties.copy(Blocks.PINK_PETALS))
    );

    public static final Supplier<Block> YELLOW_AZALEA_LEAVES = registerBlock(
            "yellow_azalea_leaves", Mineables.HOE,
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.FLOWERING_AZALEA_LEAVES))
    );
    public static final Supplier<Block> YELLOW_AZALEA = registerBlock(
            "yellow_azalea", Mineables.NONE,
            () -> new AzaleaVariantBlock(STGenerationRegistries.YELLOW_AZALEA_GROWER,
                    BlockBehaviour.Properties.copy(Blocks.FLOWERING_AZALEA))
    );
    public static final Supplier<Block> POTTED_YELLOW_AZALEA = STRegistries.registerBlockNoItem(
            "potted_yellow_azalea",
            () -> new FlowerPotBlock(YELLOW_AZALEA.get(), BlockBehaviour.Properties.copy(Blocks.POTTED_AZALEA))
    );

    public static final Supplier<Block> WHITE_AZALEA_LEAVES = registerBlock(
            "white_azalea_leaves", Mineables.HOE,
            () -> new LeavesBlock(BlockBehaviour.Properties.copy(Blocks.FLOWERING_AZALEA_LEAVES))
    );
    public static final Supplier<Block> WHITE_AZALEA = registerBlock(
            "white_azalea", Mineables.NONE,
            () -> new AzaleaVariantBlock(STGenerationRegistries.WHITE_AZALEA_GROWER,
                    BlockBehaviour.Properties.copy(Blocks.FLOWERING_AZALEA))
    );
    public static final Supplier<Block> POTTED_WHITE_AZALEA = STRegistries.registerBlockNoItem(
            "potted_white_azalea",
            () -> new FlowerPotBlock(WHITE_AZALEA.get(), BlockBehaviour.Properties.copy(Blocks.POTTED_AZALEA))
    );

    public static final Supplier<Block> LUCENT_GLASS = registerBlock(
            "lucent_glass",
            () -> new LucentGlassBlock(BlockBehaviour.Properties.copy(Blocks.GLASS)
                    .sound(STSounds.LUCENT_GLASS.get()).lightLevel(state -> 8))
    );
    public static final Supplier<Block> LUCENT_GLASS_PANE = registerBlock(
            "lucent_glass_pane",
            () -> new LucentGlassPaneBlock(BlockBehaviour.Properties.copy(Blocks.GLASS_PANE)
                    .sound(STSounds.LUCENT_GLASS.get()).lightLevel(state -> 8))
    );

    public static final Supplier<Block> CALIBRATED_DAYLIGHT_DETECTOR = registerBlock(
            "calibrated_daylight_detector", Mineables.AXE,
            () -> new CalibratedDaylightDetectorBlock(BlockBehaviour.Properties.copy(Blocks.DAYLIGHT_DETECTOR))
    );

    public static final Supplier<Block> CITRINE_BLOCK = registerBlock(
            "citrine_block", Mineables.PICKAXE,
            () -> new CitrineBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)
                    .mapColor(MapColor.GOLD).strength(1.5F).sound(STSounds.CITRINE.get()))
    );
    public static final Supplier<Block> BUDDING_CITRINE = registerBlock(
            "budding_citrine", Mineables.PICKAXE,
            () -> new BuddingCitrineBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)
                    .mapColor(MapColor.GOLD).strength(1.5F).sound(STSounds.CITRINE.get()).randomTicks())
    );
    public static final Supplier<Block> SMALL_CITRINE_BUD = registerBlock(
            "small_citrine_bud", Mineables.PICKAXE,
            () -> new CitrineClusterBlock(3.0F, 4.0F,
                    BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD)
                            .lightLevel(state -> 2).sound(STSounds.CITRINE.get()))
    );
    public static final Supplier<Block> MEDIUM_CITRINE_BUD = registerBlock(
            "medium_citrine_bud", Mineables.PICKAXE,
            () -> new CitrineClusterBlock(4.0F, 3.0F,
                    BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD)
                            .lightLevel(state -> 3).sound(STSounds.CITRINE.get()))
    );
    public static final Supplier<Block> LARGE_CITRINE_BUD = registerBlock(
            "large_citrine_bud", Mineables.PICKAXE,
            () -> new CitrineClusterBlock(5.0F, 3.0F,
                    BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD)
                            .lightLevel(state -> 5).sound(STSounds.CITRINE.get()))
    );
    public static final Supplier<Block> CITRINE_CLUSTER = registerBlock(
            "citrine_cluster", Mineables.PICKAXE,
            () -> new CitrineClusterBlock(7.0F, 3.0F,
                    BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER)
                            .lightLevel(state -> 7).sound(STSounds.CITRINE.get()))
    );
    public static final Supplier<Block> AMETRINE_BLOCK = registerBlock(
            "ametrine_block", Mineables.PICKAXE,
            () -> new AmetrineBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)
                    .mapColor(MapColor.COLOR_PURPLE).strength(1.5F).sound(SoundType.AMETHYST))
    );
    public static final Supplier<Block> BUDDING_AMETRINE = registerBlock(
            "budding_ametrine", Mineables.PICKAXE,
            () -> new BuddingAmetrineBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)
                    .mapColor(MapColor.COLOR_PURPLE).strength(1.5F).sound(SoundType.AMETHYST).randomTicks())
    );
    public static final Supplier<Block> CHISELED_AMETHYST = registerBlock(
            "chiseled_amethyst", Mineables.PICKAXE,
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK))
    );
    public static final Supplier<Block> CHISELED_CITRINE = registerBlock(
            "chiseled_citrine", Mineables.PICKAXE,
            () -> new CitrineBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)
                    .mapColor(MapColor.GOLD).strength(1.5F).sound(STSounds.CITRINE.get()))
    );
    public static final Supplier<Block> CHISELED_AMETRINE = registerBlock(
            "chiseled_ametrine", Mineables.PICKAXE,
            () -> new AmetrineBlock(BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK)
                    .mapColor(MapColor.COLOR_PURPLE).strength(1.5F).sound(SoundType.AMETHYST))
    );

    public static final Supplier<Block> GLIMMERING_ROSEBUD = registerBlock(
            "glimmering_rosebud", Mineables.NONE,
            () -> new CitrineRoseCropBlock(BlockBehaviour.Properties.copy(STBlocks.CITRINE_CLUSTER.get())
                    .sound(SoundType.AZALEA).randomTicks().noCollission().instabreak())
    );
    public static final Supplier<Block> POTTED_GLIMMERING_ROSEBUD = STRegistries.registerBlockNoItem(
            "potted_glimmering_rosebud",
            () -> new FlowerPotBlock(GLIMMERING_ROSEBUD.get(), BlockBehaviour.Properties.copy(Blocks.POTTED_POPPY))
    );
    public static final Supplier<Block> CITRINE_ROSE = registerBlock(
            "citrine_rose", Mineables.NONE,
            () -> new CitrineRoseBlock(BlockBehaviour.Properties.copy(STBlocks.CITRINE_CLUSTER.get())
                    .sound(STSounds.CITRINE_ROSE.get()).noCollission().randomTicks()
                    .lightLevel(state -> state.getValue(CitrineRoseBlock.CHARGES)))
    );
    public static final Supplier<Block> POTTED_CITRINE_ROSE = STRegistries.registerBlockNoItem(
            "potted_citrine_rose",
            () -> new PottedCitrineRoseBlock(CITRINE_ROSE.get(),
                    BlockBehaviour.Properties.copy(Blocks.FLOWER_POT)
                            .randomTicks()
                            .lightLevel(state -> state.getValue(PottedCitrineRoseBlock.CHARGES)))
    );

    // CRYSTAL TORCHES
    public static final Supplier<Block> AMETHYST_TORCH = STRegistries.registerBlockNoItem(
            "amethyst_torch",
            () -> new CrystalTorchBlock(STParticles.AMETHYST_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> AMETHYST_WALL_TORCH = STRegistries.registerBlockNoItem(
            "amethyst_wall_torch",
            () -> new CrystalWallTorchBlock(STParticles.AMETHYST_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.WALL_TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> CITRINE_TORCH = STRegistries.registerBlockNoItem(
            "citrine_torch",
            () -> new CrystalTorchBlock(STParticles.CITRINE_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 13))
    );
    public static final Supplier<Block> CITRINE_WALL_TORCH = STRegistries.registerBlockNoItem(
            "citrine_wall_torch",
            () -> new CrystalWallTorchBlock(STParticles.CITRINE_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.WALL_TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 13))
    );
    public static final Supplier<Block> QUARTZ_TORCH = STRegistries.registerBlockNoItem(
            "quartz_torch",
            () -> new CrystalTorchBlock(STParticles.QUARTZ_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> QUARTZ_WALL_TORCH = STRegistries.registerBlockNoItem(
            "quartz_wall_torch",
            () -> new CrystalWallTorchBlock(STParticles.QUARTZ_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.WALL_TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> EMERALD_TORCH = STRegistries.registerBlockNoItem(
            "emerald_torch",
            () -> new CrystalTorchBlock(STParticles.EMERALD_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> EMERALD_WALL_TORCH = STRegistries.registerBlockNoItem(
            "emerald_wall_torch",
            () -> new CrystalWallTorchBlock(STParticles.EMERALD_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.WALL_TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> DIAMOND_TORCH = STRegistries.registerBlockNoItem(
            "diamond_torch",
            () -> new CrystalTorchBlock(STParticles.DIAMOND_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> DIAMOND_WALL_TORCH = STRegistries.registerBlockNoItem(
            "diamond_wall_torch",
            () -> new CrystalWallTorchBlock(STParticles.DIAMOND_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.WALL_TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> LAPIS_TORCH = STRegistries.registerBlockNoItem(
            "lapis_torch",
            () -> new CrystalTorchBlock(STParticles.LAPIS_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );
    public static final Supplier<Block> LAPIS_WALL_TORCH = STRegistries.registerBlockNoItem(
            "lapis_wall_torch",
            () -> new CrystalWallTorchBlock(STParticles.LAPIS_GLEAM,
                    BlockBehaviour.Properties.copy(Blocks.WALL_TORCH)
                            .sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12))
    );

    public static final Supplier<Block> GLOW_ISIDIA = registerBlock(
            "glow_isidia",
            () -> new IsidiaBlock(BlockBehaviour.Properties.copy(Blocks.GLOW_LICHEN).lightLevel(state -> 7))
    );
    public static final Supplier<Block> OCHRE_LICHEN = registerBlock(
            "ochre_lichen",
            () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_YELLOW)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> OCHRE_ISIDIA = registerBlock(
            "ochre_isidia",
            () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_YELLOW)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> RUFOUS_LICHEN = registerBlock(
            "rufous_lichen",
            () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> RUFOUS_ISIDIA = registerBlock(
            "rufous_isidia",
            () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_RED)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> VERDANT_LICHEN = registerBlock(
            "verdant_lichen",
            () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_GREEN)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> VERDANT_ISIDIA = registerBlock(
            "verdant_isidia",
            () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_GREEN)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> BICE_LICHEN = registerBlock(
            "bice_lichen",
            () -> new GlowLichenBlock(BlockBehaviour.Properties.of().mapColor(MapColor.CLAY)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );
    public static final Supplier<Block> BICE_ISIDIA = registerBlock(
            "bice_isidia",
            () -> new IsidiaBlock(BlockBehaviour.Properties.of().mapColor(MapColor.CLAY)
                    .replaceable().noCollission().strength(0.2F).sound(SoundType.GLOW_LICHEN)
                    .pushReaction(PushReaction.DESTROY))
    );

    public static final Supplier<Block> ROOT_FRUIT = STRegistries.registerBlockNoItem("root_fruit",
            () -> new RootFruitBlock(BlockBehaviour.Properties.of().sound(SoundType.AZALEA)
                    .noCollission().noOcclusion().pushReaction(PushReaction.DESTROY).randomTicks()));

    public static final Supplier<Block> ROOTWOOD_ROOTLET = STRegistries.registerBlockNoItem(
            "rootwood_rootlet",
            () -> new RootwoodRootletBlock(
                    STGenerationRegistries.ROOTWOOD_GROWER,
                    STGenerationRegistries.UPSIDE_DOWN_ROOTWOOD_GROWER,
                    BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).randomTicks()
                            .noCollission().instabreak().sound(SoundType.GRASS).pushReaction(PushReaction.DESTROY)
            )
    );
    public static final Supplier<Block> POTTED_ROOTWOOD_ROOTLET = STRegistries.registerBlockNoItem(
            "potted_rootwood_rootlet",
            () -> new FlowerPotBlock(ROOTWOOD_ROOTLET.get(), BlockBehaviour.Properties.copy(Blocks.FLOWER_POT))
    );

    public static final Supplier<Block> MARL = registerBlock("marl", Mineables.SHOVEL,
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.CLAY).strength(0.8F)));
    public static final Supplier<Block> GRUS = registerBlock("grus", Mineables.SHOVEL,
            () -> new SandBlock(-9542316,
                    BlockBehaviour.Properties.copy(Blocks.GRAVEL).mapColor(MapColor.TERRACOTTA_BROWN)));

    public static final Supplier<Block> WOLFRAM_ORE = registerBlock("wolfram_ore", Mineables.PICKAXE, MinMiningToolTier.IRON,
            () -> new DropExperienceBlock(
                    BlockBehaviour.Properties.copy(Blocks.IRON_ORE).strength(3.0F, 3.0F),
                    UniformInt.of(3, 7)
            ));
    public static final Supplier<Block> DEEPSLATE_WOLFRAM_ORE = registerBlock("deepslate_wolfram_ore", Mineables.PICKAXE, MinMiningToolTier.IRON,
            () -> new DropExperienceBlock(
                    BlockBehaviour.Properties.copy(Blocks.DEEPSLATE_IRON_ORE).strength(4.5F, 3.0F),
                    UniformInt.of(3, 7)
            ));
    public static final Supplier<Block> REDSTONE_CRUST = registerBlock(
            "redstone_crust", Mineables.PICKAXE,
            () -> new RedstoneCrustBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED).sound(STSounds.REDSTONE_CRYSTAL.get())
                    .strength(1.5F, 6.0F).requiresCorrectToolForDrops())
    );
    public static final Supplier<Block> DEEPSLATE_REDSTONE_CRUST = registerBlock(
            "deepslate_redstone_crust", Mineables.PICKAXE,
            () -> new RedstoneCrustBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED).sound(STSounds.REDSTONE_CRYSTAL.get())
                    .strength(3.0F, 6.0F).requiresCorrectToolForDrops())
    );
    public static final Supplier<Block> REDSTONE_BUDS = registerBlock(
            "redstone_buds", Mineables.PICKAXE,
            () -> new RedstoneBudsBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.NONE).offsetType(BlockBehaviour.OffsetType.XZ)
                    .sound(STSounds.REDSTONE_CRYSTAL.get()).noOcclusion().noCollission()
                    .strength(0.6F, 1.0F))
    );
    public static final Supplier<Block> REDSTONE_CLUSTER = registerBlock(
            "redstone_cluster", Mineables.PICKAXE,
            () -> new RedstoneClusterBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED).sound(STSounds.REDSTONE_CRYSTAL.get())
                    .noOcclusion().noCollission().strength(0.8F, 1.0F).lightLevel(state -> 3))
    );

    public static final Supplier<Block> RAW_WOLFRAM_BLOCK = registerBlock("raw_wolfram_block", Mineables.PICKAXE, MinMiningToolTier.IRON,
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.RAW_IRON_BLOCK)
                    .mapColor(MapColor.GLOW_LICHEN).strength(7.0F, 200.0F).pushReaction(PushReaction.BLOCK)));
    public static final Supplier<Block> WOLFRAM_BLOCK = registerBlock("wolfram_block", Mineables.PICKAXE, MinMiningToolTier.IRON,
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.IRON_BLOCK)
                    .sound(STSounds.WOLFRAM.get()).mapColor(MapColor.GLOW_LICHEN)
                    .strength(7.0F, 200.0F).pushReaction(PushReaction.BLOCK)));

    public static final Supplier<Block> ANDESITE_PILLAR = registerBlock("andesite_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.POLISHED_ANDESITE)));
    public static final Supplier<Block> DIORITE_PILLAR = registerBlock("diorite_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.POLISHED_DIORITE)));
    public static final Supplier<Block> GRANITE_PILLAR = registerBlock("granite_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.POLISHED_GRANITE)));
    public static final Supplier<Block> DACITE_PILLAR = registerBlock("dacite_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.copy(Blocks.ANDESITE)
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)));

    public static final Supplier<Block> ROOTWOOD_DOOR = registerBlock("rootwood_door",
            () -> new DoorBlock(BlockBehaviour.Properties.copy(Blocks.OAK_DOOR)
                    .sound(STSounds.ROOTWOOD.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY),
                    STBlockItemRegistries.BlockSetTypes.ROOTWOOD));

    public static final STBlockFamilyCreator ROOTWOOD = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "rootwood",
            () -> BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).strength(2.0F, 5.0F)
                    .sound(STSounds.ROOTWOOD.get()).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY))
            .planks().stairs().slab().logs(true, false, false, true, true)
            .addExistingBlock("rootwood_door", ROOTWOOD_DOOR, Mineables.AXE, MinMiningToolTier.NONE, family -> java.util.List.of())
            .trapdoor(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, true)
            .fence(true).fenceGate(STBlockItemRegistries.WoodTypes.ROOTWOOD)
            .button(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, true, false, 15)
            .pressurePlate(STBlockItemRegistries.BlockSetTypes.ROOTWOOD, true, false);

    public static final STBlockFamilyCreator VIRID = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "virid",
            () -> BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).mapColor(DyeColor.LIME.getMapColor()).sound(SoundType.CHERRY_WOOD))
            .planks().stairs().slab().logs(true, false, true, false, true)
            .door(STBlockItemRegistries.BlockSetTypes.VIRID, true)
            .trapdoor(STBlockItemRegistries.BlockSetTypes.VIRID, true)
            .fence(true).fenceGate(STBlockItemRegistries.WoodTypes.VIRID)
            .button(STBlockItemRegistries.BlockSetTypes.VIRID, true, false, 15)
            .pressurePlate(STBlockItemRegistries.BlockSetTypes.VIRID, true, false);

    public static final STBlockFamilyCreator GRANITE_EXTENSION = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "granite",
            () -> BlockBehaviour.Properties.copy(Blocks.POLISHED_GRANITE))
            .addExistingBlock("granite_pillar", GRANITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, family -> java.util.List.of())
            .block("polished", "bricks", "granite", Mineables.PICKAXE, true)
            .updateAffixes("polished", "brick").stairs().slab().wall();

    public static final STBlockFamilyCreator ANDESITE_EXTENSION = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "andesite",
            () -> BlockBehaviour.Properties.copy(Blocks.POLISHED_ANDESITE))
            .addExistingBlock("andesite_pillar", ANDESITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, family -> java.util.List.of())
            .block("polished", "bricks", "andesite", Mineables.PICKAXE, true)
            .updateAffixes("polished", "brick").stairs().slab().wall();

    public static final STBlockFamilyCreator DIORITE_EXTENSION = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "diorite",
            () -> BlockBehaviour.Properties.copy(Blocks.POLISHED_DIORITE))
            .addExistingBlock("diorite_pillar", DIORITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, family -> java.util.List.of())
            .block("polished", "bricks", "diorite", Mineables.PICKAXE, true)
            .updateAffixes("polished", "brick").stairs().slab().wall();

    public static final STBlockFamilyCreator DACITE = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "dacite",
            () -> BlockBehaviour.Properties.copy(Blocks.ANDESITE).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY))
            .block("", "", "dacite", Mineables.PICKAXE, true).stairs().slab().wall()
            .block("polished", "", "dacite", Mineables.PICKAXE, true).stairs().slab()
            .addExistingBlock("dacite_pillar", DACITE_PILLAR, Mineables.PICKAXE, MinMiningToolTier.NONE, family -> java.util.List.of())
            .block("polished", "bricks", "dacite", Mineables.PICKAXE, true)
            .updateAffixes("polished", "brick").stairs().slab().wall();

    public static final STBlockFamilyCreator SHALE = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "shale",
            () -> BlockBehaviour.Properties.copy(Blocks.TUFF).strength(1.5F, 2.0F))
            .block("", "", "shale", Mineables.PICKAXE, false).stairs().slab().wall()
            .block("", "bricks", "shale", Mineables.PICKAXE, false)
            .updateAffixes("", "brick").stairs().slab().wall();

    public static final STBlockFamilyCreator ARKOSE = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "arkose",
            () -> BlockBehaviour.Properties.copy(Blocks.SANDSTONE).mapColor(MapColor.TERRACOTTA_GRAY).strength(1.0F))
            .block("", "", "arkose", Mineables.PICKAXE, false).stairs().slab().wall()
            .block("cut", "", "arkose", Mineables.PICKAXE, false).slab()
            .block("smooth", "", "arkose", Mineables.PICKAXE, false).stairs().slab().wall();

    public static final STBlockFamilyCreator GABBRO = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "gabbro",
            () -> BlockBehaviour.Properties.copy(Blocks.TUFF))
            .block("", "", "gabbro", Mineables.PICKAXE, true).stairs().slab().wall()
            .block("polished", "", "gabbro", Mineables.PICKAXE, true).stairs().slab().wall()
            .block("", "bricks", "gabbro", Mineables.PICKAXE, true)
            .updateAffixes("", "brick").stairs().slab().wall()
            .block("chiseled", "bricks", "gabbro", Mineables.PICKAXE, true)
            .block("", "tiles", "gabbro", Mineables.PICKAXE, true)
            .updateAffixes("", "tile").stairs().slab().wall();

    public static final STBlockFamilyCreator MARLSTONE = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "marlstone",
            () -> BlockBehaviour.Properties.copy(Blocks.CALCITE).sound(STSounds.MARLSTONE.get())
                    .mapColor(MapColor.COLOR_LIGHT_GRAY))
            .block("", "", "marlstone", Mineables.PICKAXE, true)
            .setRecipeGroup("marlstone_stairs").stairs()
            .setRecipeGroup("marlstone_slab").slab()
            .setRecipeGroup("marlstone_wall").wall().resetRecipeGroup()
            .block("", "bricks", "marlstone", Mineables.PICKAXE, true)
            .updateAffixes("", "brick")
            .setRecipeGroup("marlstone_brick_stairs").stairs()
            .setRecipeGroup("marlstone_brick_slab").slab()
            .setRecipeGroup("marlstone_brick_wall").wall().resetRecipeGroup();

    public static final STBlockFamilyCreator GRAY_BRICKS = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "gray",
            () -> BlockBehaviour.Properties.copy(Blocks.BRICKS).mapColor(MapColor.COLOR_LIGHT_GRAY))
            .block("", "bricks", "gray", Mineables.PICKAXE, true)
            .updateAffixes("", "brick").stairs().slab().wall();

    public static final STBlockFamilyCreator AMETHYST = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "amethyst",
            () -> BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK))
            .block("cut", "", "amethyst", Mineables.PICKAXE, true).stairs().slab();

    public static final STBlockFamilyCreator CITRINE = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "citrine",
            () -> BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK).mapColor(MapColor.GOLD)
                    .strength(1.5F).sound(STSounds.CITRINE.get()).requiresCorrectToolForDrops())
            .block("cut", "", "citrine", Mineables.PICKAXE, true).stairs().slab();

    public static final STBlockFamilyCreator AMETRINE = new STBlockFamilyCreator(SubterrousForge.MOD_ID, "ametrine",
            () -> BlockBehaviour.Properties.copy(Blocks.AMETHYST_BLOCK))
            .block("cut", "", "ametrine", Mineables.PICKAXE, true).stairs().slab();

    private STBlocks() {
    }

    public static <T extends Block> Supplier<T> registerBlock(String id, Supplier<T> block) {
        return STRegistries.registerBlock(id, block);
    }

    public static <T extends Block> Supplier<T> registerBlock(String id, Mineables mineable, Supplier<T> block) {
        Supplier<T> registered = STRegistries.registerBlock(id, block);
        addMineable(registered, mineable);
        return registered;
    }

    public static <T extends Block> Supplier<T> registerBlock(
            String id, Mineables mineable, MinMiningToolTier minimumTier, Supplier<T> block) {
        Supplier<T> registered = STRegistries.registerBlock(id, block);
        addMineable(registered, mineable);
        addMinimumTier(registered, minimumTier);
        return registered;
    }

    private static void addMineable(Supplier<? extends Block> block, Mineables mineable) {
        switch (mineable) {
            case PICKAXE -> PICKAXE_MINEABLE.add(block::get);
            case AXE -> AXE_MINEABLE.add(block::get);
            case SHOVEL -> SHOVEL_MINEABLE.add(block::get);
            case HOE -> HOE_MINEABLE.add(block::get);
            case NONE -> { }
        }
    }

    private static void addMinimumTier(Supplier<? extends Block> block, MinMiningToolTier tier) {
        switch (tier) {
            case STONE -> NEEDS_STONE_TOOL.add(block::get);
            case IRON -> NEEDS_IRON_TOOL.add(block::get);
            case DIAMOND -> NEEDS_DIAMOND_TOOL.add(block::get);
            case NONE -> { }
        }
    }

    private static void registerColoredGlassBulbs() {
        GLASS_BULBS.put(null, registerBlock(
                "glass_bulb",
                Mineables.PICKAXE,
                () -> new GlassBulbBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN)
                        .mapColor(MapColor.NONE)
                        .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 12 : 0))
        ));
        for (DyeColor color : DyeColor.values()) {
            GLASS_BULBS.put(color, registerBlock(
                    color.getName() + "_glass_bulb",
                    Mineables.PICKAXE,
                    () -> new GlassBulbBlock(BlockBehaviour.Properties.copy(Blocks.LANTERN)
                            .mapColor(MapColor.NONE)
                            .lightLevel(state -> state.getValue(BlockStateProperties.LIT) ? 12 : 0))
            ));
        }
    }

    public static void register() {
        registerColoredGlassBulbs();
        for (DyeColor color : DyeColor.values()) {
            DYED_MARLSTONE.put(color, new STBlockFamilyCreator(SubterrousForge.MOD_ID,
                    color.getName() + "_marlstone",
                    () -> BlockBehaviour.Properties.copy(Blocks.CALCITE)
                            .sound(STSounds.MARLSTONE.get()).mapColor(color.getMapColor()))
                    .block("", "", color.getName() + "_marlstone", Mineables.PICKAXE, true)
                    .stairs().slab().wall()
                    .block("", "bricks", color.getName() + "_marlstone", Mineables.PICKAXE, true)
                    .updateAffixes("", "brick").stairs().slab().wall());
        }
    }
}
