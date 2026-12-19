package net.hecco.subterrous.definition.compat.util;

import net.hecco.nexuslib.lib.blockFamilyCreator.BlockFamilyCreator;
import net.hecco.nexuslib.lib.blockFamilyCreator.MinMiningToolTier;
import net.hecco.nexuslib.lib.blockFamilyCreator.Mineables;
import net.hecco.nexuslib.lib.compat.CompatManager;
import net.hecco.nexuslib.lib.compat.ModIntegration;
import net.hecco.nexuslib.platform.NLServices;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class CompatBlockFamilyCreator extends BlockFamilyCreator {

    private final CompatManager compatManager;
    private final ModIntegration integration;
    private final String modId;

    public CompatBlockFamilyCreator(String modId, String name, Supplier<BlockBehaviour.Properties> defaultProperties, CompatManager compatManager, ModIntegration integration) {
        super(modId, name, defaultProperties);
        this.compatManager = compatManager;
        this.integration = integration;
        this.modId = modId;
    }

    @Override
    public Supplier<Block> registerBlock(String name, Supplier<Block> block) {
        Supplier<Block> registeredBlock = registerContent(ResourceLocation.fromNamespaceAndPath(this.modId, name), NLServices.REGISTRY.registerBlockNoItem(this.modId, name, block));
        registerContent(ResourceLocation.fromNamespaceAndPath(this.modId, name), NLServices.REGISTRY.registerItem(this.modId, name, () -> new BlockItem(registeredBlock.get(), new Item.Properties())));
        BLOCKS.put(name, registeredBlock);
        BLOCK_TO_BLOCK_FAMILY.put(registeredBlock, this);
        this.blockFamilyBlocks.put(name, registeredBlock);
        switch (this.mineables) {
            case PICKAXE -> this.PICKAXE_MINEABLE.add(registeredBlock);
            case AXE -> this.AXE_MINEABLE.add(registeredBlock);
            case SHOVEL -> this.SHOVEL_MINEABLE.add(registeredBlock);
            case HOE -> this.HOE_MINEABLE.add(registeredBlock);
        }

        switch (this.minMiningToolTier) {
            case STONE -> this.NEEDS_STONE_TOOL.add(registeredBlock);
            case IRON -> this.NEEDS_IRON_TOOL.add(registeredBlock);
            case DIAMOND -> this.NEEDS_DIAMOND_TOOL.add(registeredBlock);
        }

        if (registeredBlock != this.currentBlock) {
            this.VARIANT_TO_BASE_BLOCK.put(registeredBlock, this.currentBlock);
        }

        this.BLOCK_TO_RECIPE_GROUP.put(registeredBlock, this.currentRecipeGroup);
        return registeredBlock;
    }

    @Override
    public Supplier<Block> registerBlock(String name, Mineables mineables, MinMiningToolTier minMiningToolTier, Supplier<Block> block) {
        Supplier<Block> registeredBlock = registerContent(ResourceLocation.fromNamespaceAndPath(this.modId, name), NLServices.REGISTRY.registerBlockNoItem(this.modId, name, block));
        registerContent(ResourceLocation.fromNamespaceAndPath(this.modId, name), NLServices.REGISTRY.registerItem(this.modId, name, () -> new BlockItem(registeredBlock.get(), new Item.Properties())));
        BLOCKS.put(name, registeredBlock);
        BLOCK_TO_BLOCK_FAMILY.put(registeredBlock, this);
        this.blockFamilyBlocks.put(name, registeredBlock);
        switch (mineables) {
            case PICKAXE -> this.PICKAXE_MINEABLE.add(registeredBlock);
            case AXE -> this.AXE_MINEABLE.add(registeredBlock);
            case SHOVEL -> this.SHOVEL_MINEABLE.add(registeredBlock);
            case HOE -> this.HOE_MINEABLE.add(registeredBlock);
        }

        switch (minMiningToolTier) {
            case STONE -> this.NEEDS_STONE_TOOL.add(registeredBlock);
            case IRON -> this.NEEDS_IRON_TOOL.add(registeredBlock);
            case DIAMOND -> this.NEEDS_DIAMOND_TOOL.add(registeredBlock);
        }

        this.BLOCK_TO_RECIPE_GROUP.put(registeredBlock, this.currentRecipeGroup);
        return registeredBlock;
    }

    private Supplier<Block> registerContent(ResourceLocation location, Supplier<?> content) {
        compatManager.CONTENT_ID_TO_INTEGRATION.put(location, integration);
        compatManager.CONTENT_TO_INTEGRATION.put(content, integration);
        return (Supplier<Block>) content;
    }

    public void generateRecipes(RecipeOutput exporter) {
        for (Supplier<Block> block : this.STAIRS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block.get(), 4).pattern("#  ").pattern("## ").pattern("###").define('#', (ItemLike)((Supplier<?>) BlockFamilyCreator.BLOCK_TO_BLOCK_FAMILY.get(block).VARIANT_TO_BASE_BLOCK.get(block)).get()).unlockedBy("has_base", has(block.get())).group(BlockFamilyCreator.BLOCK_TO_BLOCK_FAMILY.get(block).BLOCK_TO_RECIPE_GROUP.get(block)).save(exporter);
        }
        for (Supplier<Block> block : this.SLABS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block.get(), 6).pattern("###").define('#', (ItemLike)((Supplier<?>) BlockFamilyCreator.BLOCK_TO_BLOCK_FAMILY.get(block).VARIANT_TO_BASE_BLOCK.get(block)).get()).unlockedBy("has_base", has(block.get())).group(BlockFamilyCreator.BLOCK_TO_BLOCK_FAMILY.get(block).BLOCK_TO_RECIPE_GROUP.get(block)).save(exporter);
        }
        for (Supplier<Block> block : this.WALLS) {
            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block.get(), 6).pattern("###").pattern("###").define('#', (ItemLike)((Supplier<?>) BlockFamilyCreator.BLOCK_TO_BLOCK_FAMILY.get(block).VARIANT_TO_BASE_BLOCK.get(block)).get()).unlockedBy("has_base", has(block.get())).group(BlockFamilyCreator.BLOCK_TO_BLOCK_FAMILY.get(block).BLOCK_TO_RECIPE_GROUP.get(block)).save(exporter);
        }
    }

    private static Criterion<InventoryChangeTrigger.TriggerInstance> has(ItemLike id) {
        return CriteriaTriggers.INVENTORY_CHANGED.createCriterion(new InventoryChangeTrigger.TriggerInstance(Optional.empty(), InventoryChangeTrigger.TriggerInstance.Slots.ANY, List.of(ItemPredicate.Builder.item().of(id).build())));
    }
}
