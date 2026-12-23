package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.SubterrousForge;
import net.hecco.subterrous.registry.STRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class STCreativeTabs {
    private static final CreativeModeTab SUBTERROUS = CreativeModeTab.builder()
            .title(Component.translatable("itemgroup.subterrous"))
            .icon(() -> new ItemStack(STItems.ROOT_FRUIT.get()))
            .displayItems((parameters, output) -> {
                output.accept(STItems.ROOT_FRUIT.get());
                output.accept(STItems.GOLDEN_ROOT_FRUIT.get());
                output.accept(STItems.CONFERVA.get());
                output.accept(STBlocks.MOSS_SETAE.get());
                output.accept(STBlocks.TALL_MOSS_SETAE.get());
                output.accept(STItems.PINK_AZALEA_LILIES.get());
                output.accept(STItems.WHITE_AZALEA_LILIES.get());
                output.accept(STItems.YELLOW_AZALEA_LILIES.get());
                output.accept(STBlocks.WHITE_AZALEA.get());
                output.accept(STBlocks.WHITE_AZALEA_LEAVES.get());
                output.accept(STBlocks.YELLOW_AZALEA.get());
                output.accept(STBlocks.YELLOW_AZALEA_LEAVES.get());

                output.accept(STBlocks.ROOTWOOD_DOOR.get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_log").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("stripped_rootwood_log").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("stripped_rootwood").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_planks").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_stairs").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_slab").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_fence").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_fence_gate").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_trapdoor").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_button").get());
                output.accept(STBlocks.ROOTWOOD.getBlock("rootwood_pressure_plate").get());

                output.accept(STBlocks.GLOW_ISIDIA.get());
                output.accept(STBlocks.OCHRE_LICHEN.get());
                output.accept(STBlocks.OCHRE_ISIDIA.get());
                output.accept(STBlocks.RUFOUS_LICHEN.get());
                output.accept(STBlocks.RUFOUS_ISIDIA.get());
                output.accept(STBlocks.VERDANT_LICHEN.get());
                output.accept(STBlocks.VERDANT_ISIDIA.get());
                output.accept(STBlocks.BICE_LICHEN.get());
                output.accept(STBlocks.BICE_ISIDIA.get());
                output.accept(STItems.CITRINE_SHARD.get());
                output.accept(STItems.AMETHYST_TORCH.get());
                output.accept(STItems.CITRINE_TORCH.get());
                output.accept(STItems.QUARTZ_TORCH.get());
                output.accept(STItems.EMERALD_TORCH.get());
                output.accept(STItems.DIAMOND_TORCH.get());
                output.accept(STItems.LAPIS_TORCH.get());
                STBlocks.GLASS_BULBS.values().forEach(bulb -> output.accept(bulb.get()));
                output.accept(STBlocks.LUCENT_GLASS.get());
                output.accept(STBlocks.LUCENT_GLASS_PANE.get());
                output.accept(STBlocks.CALIBRATED_DAYLIGHT_DETECTOR.get());
                output.accept(STItems.MARL_BALL.get());
                output.accept(STItems.GRAY_BRICK.get());
                output.accept(STItems.RAW_WOLFRAM.get());
                output.accept(STBlocks.RAW_WOLFRAM_BLOCK.get());
                output.accept(STItems.WOLFRAM_INGOT.get());
                output.accept(STItems.WOLFRAM_NUGGET.get());
                output.accept(STBlocks.WOLFRAM_BLOCK.get());
                output.accept(STBlocks.CITRINE_BLOCK.get());
                output.accept(STBlocks.CHISELED_AMETHYST.get());
                output.accept(STBlocks.BUDDING_CITRINE.get());
                output.accept(STBlocks.SMALL_CITRINE_BUD.get());
                output.accept(STBlocks.MEDIUM_CITRINE_BUD.get());
                output.accept(STBlocks.LARGE_CITRINE_BUD.get());
                output.accept(STBlocks.CITRINE_CLUSTER.get());
                output.accept(STBlocks.AMETRINE_BLOCK.get());
                output.accept(STBlocks.BUDDING_AMETRINE.get());
                output.accept(STBlocks.CHISELED_CITRINE.get());
                output.accept(STBlocks.CHISELED_AMETRINE.get());
                output.accept(STBlocks.GLIMMERING_ROSEBUD.get());
                output.accept(STBlocks.CITRINE_ROSE.get());
                output.accept(STBlocks.REDSTONE_CRUST.get());
                output.accept(STBlocks.DEEPSLATE_REDSTONE_CRUST.get());
                output.accept(STBlocks.REDSTONE_BUDS.get());
                output.accept(STBlocks.REDSTONE_CLUSTER.get());
            })
            .build();

    private STCreativeTabs() {
    }

    public static void register() {
        STRegistries.CREATIVE_TABS.register("subterrous", () -> SUBTERROUS);
    }
}
