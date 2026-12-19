package net.hecco.subterrous.registry.integration.mods;

import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.lib.publicBlocks.PublicStairBlock;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.CrystalTorchBlock;
import net.hecco.subterrous.definition.block.CrystalWallTorchBlock;
import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.definition.item.CladdingTemplateItem;
import net.hecco.subterrous.definition.item.compat.FancyStandingAndWallBlockItem;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import static net.hecco.subterrous.registry.integration.STCompat.CAVERNS_AND_CHASMS_MOD_ID;
import static net.hecco.subterrous.registry.integration.STCompat.DUNGEONS_DELIGHT_MOD_ID;

public class CavernsAndChasmsIntegration implements ModIntegration {

    @Override
    public CompatManager getCompatManager() {
        return Subterrous.COMPAT_MANAGER;
    }

    @Override
    public List<String> modIds() {
        return List.of(CAVERNS_AND_CHASMS_MOD_ID);
    }

    @Override
    public boolean shouldCreateDatapack() {
        return true;
    }

    @Override
    public @Nullable String getDatapackName() {
        return "C&C x Subterrous";
    }

    public static Supplier<Block> WOLFRAM_INGOT;
    public static Supplier<Block> GRAY_BRICK;

    public static Supplier<SimpleParticleType> SPINEL_GLEAM;
    public static Supplier<SimpleParticleType> TURQUOISE_GLEAM;
    public static Supplier<SimpleParticleType> ZIRCONIA_GLEAM;

    public static Supplier<Item> SPINEL_TORCH_ITEM;
    public static Supplier<Block> SPINEL_TORCH;
    public static Supplier<Block> SPINEL_WALL_TORCH;

    public static Supplier<Item> TURQUOISE_TORCH_ITEM;
    public static Supplier<Block> TURQUOISE_TORCH;
    public static Supplier<Block> TURQUOISE_WALL_TORCH;

    public static Supplier<Item> ZIRCONIA_TORCH_ITEM;
    public static Supplier<Block> ZIRCONIA_TORCH;
    public static Supplier<Block> ZIRCONIA_WALL_TORCH;


    public static Supplier<Block> WOLFRAM_BRICKS;
    public static Supplier<Block> WOLFRAM_BRICK_STAIRS;
    public static Supplier<Block> WOLFRAM_BRICK_SLAB;
    public static Supplier<Block> WOLFRAM_BRICK_WALL;
    public static Supplier<Block> CHISELED_WOLFRAM_BRICKS;

    private static Supplier<SimpleParticleType> registerParticle(String id) {
        return NLServices.REGISTRY.registerParticleType(CAVERNS_AND_CHASMS_MOD_ID, id);
    }

    @Override
    public void registerContent() {
        if (NLServices.PLATFORM.isModLoaded(CAVERNS_AND_CHASMS_MOD_ID)) {
            CladdingTemplateItem.compatResourceEmptySlots.add(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, "item/empty_slot_spinel"));
            CladdingTemplateItem.compatResourceEmptySlots.add(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, "item/empty_slot_turquoise"));
        }

        WOLFRAM_INGOT = registerBlockNoItem("wolfram_ingot", () -> ReflectionUtils.reflectBlock(
                "com.teamabnormals.caverns_and_chasms.common.block.IngotBlock",
                () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())),
                new Class<?>[] {
                        Supplier.class,
                        BlockBehaviour.Properties.class
                },
                STItems.WOLFRAM_INGOT, BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())));

        GRAY_BRICK = registerBlockNoItem("gray_brick", () -> ReflectionUtils.reflectBlock(
                "com.teamabnormals.caverns_and_chasms.common.block.IngotBlock",
                () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(MapColor.COLOR_LIGHT_GRAY)),
                new Class<?>[] {
                        Supplier.class,
                        BlockBehaviour.Properties.class
                },
                STItems.GRAY_BRICK, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).mapColor(MapColor.COLOR_LIGHT_GRAY)));


        SPINEL_GLEAM = registerParticle("spinel_gleam");
        TURQUOISE_GLEAM = registerParticle("turquoise_gleam");
        ZIRCONIA_GLEAM = registerParticle("zirconia_gleam");

        if (NLServices.PLATFORM.isDatagen()) {
            NLServices.REGISTRY.registerItem(CAVERNS_AND_CHASMS_MOD_ID, "spinel", () -> new Item(new Item.Properties()));
            NLServices.REGISTRY.registerItem(CAVERNS_AND_CHASMS_MOD_ID, "turquoise", () -> new Item(new Item.Properties()));
            NLServices.REGISTRY.registerItem(CAVERNS_AND_CHASMS_MOD_ID, "zirconia", () -> new Item(new Item.Properties()));
        }

        SPINEL_TORCH = registerBlockNoItem("spinel_torch", () -> new CrystalTorchBlock(SPINEL_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
        SPINEL_WALL_TORCH = registerBlockNoItem("spinel_wall_torch", () -> new CrystalWallTorchBlock(SPINEL_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(SPINEL_TORCH.get()).lightLevel(state -> 12)));
        SPINEL_TORCH_ITEM = registerItem("spinel_torch", () -> new StandingAndWallBlockItem(SPINEL_TORCH.get(), SPINEL_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));

        TURQUOISE_TORCH = registerBlockNoItem("turquoise_torch", () -> new CrystalTorchBlock(TURQUOISE_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
        TURQUOISE_WALL_TORCH = registerBlockNoItem("turquoise_wall_torch", () -> new CrystalWallTorchBlock(TURQUOISE_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(TURQUOISE_TORCH.get()).lightLevel(state -> 12)));
        TURQUOISE_TORCH_ITEM = registerItem("turquoise_torch", () -> new FancyStandingAndWallBlockItem(TURQUOISE_TORCH.get(), TURQUOISE_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));

        ZIRCONIA_TORCH = registerBlockNoItem("zirconia_torch", () -> new CrystalTorchBlock(ZIRCONIA_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH).sound(STSounds.GEM_TORCH.get()).lightLevel(state -> 12)));
        ZIRCONIA_WALL_TORCH = registerBlockNoItem("zirconia_wall_torch", () -> new CrystalWallTorchBlock(ZIRCONIA_GLEAM, BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH).sound(STSounds.GEM_TORCH.get()).dropsLike(ZIRCONIA_TORCH.get()).lightLevel(state -> 12)));
        ZIRCONIA_TORCH_ITEM = registerItem("zirconia_torch", () -> new StandingAndWallBlockItem(ZIRCONIA_TORCH.get(), ZIRCONIA_WALL_TORCH.get(), new Item.Properties(), Direction.DOWN));

        WOLFRAM_BRICKS = registerBlock("wolfram_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())));
        WOLFRAM_BRICK_STAIRS = registerBlock("wolfram_brick_stairs", () -> new PublicStairBlock(WOLFRAM_BRICKS.get().defaultBlockState(), BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())));
        WOLFRAM_BRICK_SLAB = registerBlock("wolfram_brick_slab", () -> new SlabBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())));
        WOLFRAM_BRICK_WALL = registerBlock("wolfram_brick_wall", () -> new WallBlock(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())));
        CHISELED_WOLFRAM_BRICKS = registerBlock("chiseled_wolfram_bricks", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.GLOW_LICHEN).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(3.0F, 6.0F).sound(STSounds.WOLFRAM.get())));
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlockNoItem(String id, Supplier<Block> supplier) {
        return (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(CAVERNS_AND_CHASMS_MOD_ID, id, supplier));
    }

    @SuppressWarnings("unchecked")
    private Supplier<Block> registerBlock(String id, Supplier<Block> supplier) {
        Supplier<Block> block = (Supplier<Block>) registerContent(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, id), NLServices.REGISTRY.registerBlockNoItem(CAVERNS_AND_CHASMS_MOD_ID, id, supplier));
        registerContent(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, id), NLServices.REGISTRY.registerItem(CAVERNS_AND_CHASMS_MOD_ID, id, () -> new BlockItem(block.get(), new Item.Properties())));
        return block;
    }

    @SuppressWarnings("unchecked")
    private Supplier<Item> registerItem(String id, Supplier<Item> supplier) {
        return (Supplier<Item>) registerContent(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, id), NLServices.REGISTRY.registerItem(CAVERNS_AND_CHASMS_MOD_ID, id, supplier));
    }

    private Item item(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(CAVERNS_AND_CHASMS_MOD_ID, id));
    }

    private Criterion<InventoryChangeTrigger.TriggerInstance> has(Item item) {
        return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of(ItemPredicate.Builder.item().of(item).build())));
    }

    @Override
    public void recipeGeneration(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, SPINEL_TORCH.get(), 4)
                .pattern(" T ")
                .pattern("TCT")
                .pattern(" T ")
                .define('C', item("spinel"))
                .define('T', Items.TORCH)
                .unlockedBy("has_spinel", has(item("spinel")))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, TURQUOISE_TORCH.get(), 4)
                .pattern(" T ")
                .pattern("TCT")
                .pattern(" T ")
                .define('C', item("turquoise"))
                .define('T', Items.TORCH)
                .unlockedBy("has_turquoise", has(item("turquoise")))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ZIRCONIA_TORCH.get(), 4)
                .pattern(" T ")
                .pattern("TCT")
                .pattern(" T ")
                .define('C', item("zirconia"))
                .define('T', Items.TORCH)
                .unlockedBy("has_zirconia", has(item("zirconia")))
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, WOLFRAM_BRICKS.get(), 4)
                .pattern("DW")
                .pattern("WD")
                .define('W', STItems.WOLFRAM_INGOT.get())
                .define('D', Items.DEEPSLATE)
                .unlockedBy("has_wolfram", has(STItems.WOLFRAM_INGOT.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, WOLFRAM_BRICK_STAIRS.get(), 4).define('#', WOLFRAM_BRICKS.get()).pattern("#  ").pattern("## ").pattern("###").unlockedBy("has_wolfram", has(WOLFRAM_BRICKS.get().asItem())).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, WOLFRAM_BRICK_SLAB.get(), 6).define('#', WOLFRAM_BRICKS.get()).pattern("###").unlockedBy("has_wolfram", has(WOLFRAM_BRICKS.get().asItem())).save(output);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, WOLFRAM_BRICK_WALL.get(), 6).define('#', WOLFRAM_BRICKS.get()).pattern("###").pattern("###").unlockedBy("has_wolfram", has(WOLFRAM_BRICKS.get().asItem())).save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, CHISELED_WOLFRAM_BRICKS.get(), 1)
                .pattern("W")
                .pattern("W")
                .define('W', WOLFRAM_BRICK_SLAB.get())
                .unlockedBy("has_wolfram", has(WOLFRAM_BRICKS.get().asItem()))
                .save(output);

//        if (Objects.equals(NLServices.PLATFORM.getPlatformName(), "Fabric")) {
//            net.hecco.nexuslib.datagen.StonecutterRecipeTreeGenerator stonecutterRecipeTreeGenerator = new net.hecco.nexuslib.datagen.StonecutterRecipeTreeGenerator();
//            stonecutterRecipeTreeGenerator.putRecipe(WOLFRAM_BRICK_STAIRS.get(), WOLFRAM_BRICKS.get());
//            stonecutterRecipeTreeGenerator.putRecipe(WOLFRAM_BRICK_SLAB.get(), WOLFRAM_BRICKS.get(), 2);
//            stonecutterRecipeTreeGenerator.putRecipe(WOLFRAM_BRICK_WALL.get(), WOLFRAM_BRICKS.get());
//            stonecutterRecipeTreeGenerator.putRecipe(CHISELED_WOLFRAM_BRICKS.get(), WOLFRAM_BRICKS.get());
//
//            stonecutterRecipeTreeGenerator.generateRecipes(output);
//        }
    }
}
