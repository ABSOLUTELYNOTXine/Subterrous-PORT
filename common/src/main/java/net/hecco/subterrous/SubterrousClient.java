package net.hecco.subterrous;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.component.TransponderTracker;
import net.hecco.subterrous.definition.item.TransponderCompassItem;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.integration.mods.BountifulFaresIntegration;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.integration.mods.DelicateDyesIntegration;
import net.hecco.subterrous.registry.misc.STClientRegistries;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.item.CompassItemPropertyFunction;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import oshi.util.tuples.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class SubterrousClient {
    public static final List<Pair<ItemColor, ItemLike>> itemColors = new ArrayList<>();

    public static void onInitializeClient() {

//        betaTestUUIDCheck();

        NLServices.client().setBlockRenderType(STBlocks.OCHRE_LICHEN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.OCHRE_ISIDIA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.RUFOUS_LICHEN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.RUFOUS_ISIDIA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.VERDANT_LICHEN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.VERDANT_ISIDIA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.BICE_LICHEN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.BICE_ISIDIA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.GLOW_ISIDIA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.ROOT_FRUIT.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.ROOTWOOD_ROOTLET.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.POTTED_ROOTWOOD_ROOTLET.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.SMALL_CITRINE_BUD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.MEDIUM_CITRINE_BUD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.LARGE_CITRINE_BUD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.CITRINE_CLUSTER.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.REDSTONE_BUDS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.REDSTONE_CLUSTER.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.REDSTONE_HEART.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.REDSTONE_LANTERN.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.SPARKGEL_BLOCK.get(), RenderType.translucent());
        NLServices.client().setBlockRenderType(STBlocks.REDSTONE_NODE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.PINK_AZALEA_LILIES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.YELLOW_AZALEA_LILIES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.WHITE_AZALEA_LILIES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.YELLOW_AZALEA_LEAVES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.WHITE_AZALEA_LEAVES.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.YELLOW_AZALEA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.WHITE_AZALEA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.POTTED_YELLOW_AZALEA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.POTTED_WHITE_AZALEA.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.CONFERVA.get(), RenderType.cutout());
//        NLServices.client().setBlockRenderType(STBlocks.ARCHIVY_TENDRIL.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.MOSS_SETAE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.TALL_MOSS_SETAE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.ERYTHMITE_EGGS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.AMETHYST_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.AMETHYST_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.CITRINE_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.CITRINE_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.QUARTZ_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.QUARTZ_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.EMERALD_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.EMERALD_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.DIAMOND_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.DIAMOND_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.LAPIS_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.LAPIS_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.GLIMMERING_ROSEBUD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.CITRINE_ROSE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.POTTED_GLIMMERING_ROSEBUD.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.POTTED_CITRINE_ROSE.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.LUCENT_GLASS.get(), RenderType.translucent());
        NLServices.client().setBlockRenderType(STBlocks.LUCENT_GLASS_PANE.get(), RenderType.translucent());
        NLServices.client().setBlockRenderType(STBlocks.STOCHASTOR.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(STBlocks.CITRINE_BLOCK.get(), RenderType.cutout());

        //COMPAT
        NLServices.client().setBlockRenderType(CavernsAndChasmsIntegration.SPINEL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(CavernsAndChasmsIntegration.SPINEL_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(CavernsAndChasmsIntegration.TURQUOISE_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(CavernsAndChasmsIntegration.TURQUOISE_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(CavernsAndChasmsIntegration.ZIRCONIA_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(CavernsAndChasmsIntegration.ZIRCONIA_WALL_TORCH.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BountifulFaresIntegration.ROOTWOOD_TRELLIS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BountifulFaresIntegration.ROOTWOOD_PICKETS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BountifulFaresIntegration.VIRID_TRELLIS.get(), RenderType.cutout());
        NLServices.client().setBlockRenderType(BountifulFaresIntegration.VIRID_PICKETS.get(), RenderType.cutout());

        STClientRegistries.ItemModels.register();

        for (Supplier<Block> block : STBlocks.GLASS_BULBS.values()) {
            NLServices.client().setBlockRenderType(block.get(), RenderType.translucent());
        }
        for (Supplier<Block> block : STBlocks.INVENTORY_NODES.values()) {
            NLServices.client().setBlockRenderType(block.get(), RenderType.cutout());
        }
        for (Supplier<Block> block : DelicateDyesIntegration.INVENTORY_NODES.values()) {
            NLServices.client().setBlockRenderType(block.get(), RenderType.cutout());
        }
        for (Supplier<Block> block : DelicateDyesIntegration.GLASS_BULBS.values()) {
            NLServices.client().setBlockRenderType(block.get(), RenderType.translucent());
        }

//        itemColors.add(new Pair<>(((p_329703_, p_329704_) -> p_329704_ > 0 ? -1 : FastColor.ARGB32.opaque(p_329703_.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).getColor())), STItems.AGGREGATING_POTION.get()));

        CompassItemPropertyFunction compassFunction = new CompassItemPropertyFunction((level, stack, entity) -> {
            TransponderTracker transponderTracker = stack.get(STComponents.TRANSPONDER_TRACKER.get());
            return transponderTracker != null ? transponderTracker.target().orElse(null) : null;
        });
        NLServices.client().registerItemModelPredicate(STItems.TRANSPONDER_COMPASS.get(), ResourceLocation.withDefaultNamespace("tracking"), (stack, clientLevel, livingEntity, i) -> {
            TransponderTracker transponderTracker = stack.get(STComponents.TRANSPONDER_TRACKER.get());
            return transponderTracker != null ? 1 : 0;
        });

        NLServices.client().registerItemModelPredicate(STItems.TRANSPONDER_COMPASS.get(), ResourceLocation.withDefaultNamespace("woke"), (stack, clientLevel, livingEntity, i) -> (TransponderCompassItem.isWoke(stack)) ? 1 : 0);
        NLServices.client().registerItemModelPredicate(STItems.TRANSPONDER_COMPASS.get(), ResourceLocation.withDefaultNamespace("angle"), compassFunction);

        for (Supplier<Item> item : STItems.LEDGERS.values()) {
            NLServices.client().registerItemModelPredicate(item.get(), ResourceLocation.withDefaultNamespace("powered"), (itemStack, clientWorld, livingEntity, seed) -> Boolean.TRUE.equals(itemStack.get(STComponents.PINGING.get())) ? 1.0F : 0.0F);
        }

        NLServices.client().registerItemModelPredicate(STItems.STOPWATCH.get(), ResourceLocation.withDefaultNamespace("state"), (itemStack, clientWorld, livingEntity, seed) -> {
            return itemStack.has(STComponents.START_TIME.get()) ? itemStack.has(STComponents.FINISH_TIME.get()) ? 1 : 0.5f : 0;
        });

        Sheets.SIGN_MATERIALS.put(STBlockItemRegistries.WoodTypes.ROOTWOOD,
                new Material(Sheets.SIGN_SHEET,
                        Subterrous.id("entity/signs/rootwood")));
        Sheets.SIGN_MATERIALS.put(STBlockItemRegistries.WoodTypes.VIRID,
                new Material(Sheets.SIGN_SHEET,
                        Subterrous.id("entity/signs/virid")));
        Sheets.HANGING_SIGN_MATERIALS.put(STBlockItemRegistries.WoodTypes.ROOTWOOD,
                new Material(Sheets.SIGN_SHEET,
                        Subterrous.id("entity/signs/hanging/rootwood")));
        Sheets.HANGING_SIGN_MATERIALS.put(STBlockItemRegistries.WoodTypes.VIRID,
                new Material(Sheets.SIGN_SHEET,
                        Subterrous.id("entity/signs/hanging/virid")));

    }
}
