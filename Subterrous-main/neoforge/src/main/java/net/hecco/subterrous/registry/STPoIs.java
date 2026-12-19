package net.hecco.subterrous.registry;

import com.google.common.collect.ImmutableSet;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.PottedCitrineRoseBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.integration.mods.DelicateDyesIntegration;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.item.DyeColor;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.Set;
import java.util.function.Supplier;

import static net.hecco.subterrous.definition.block.CitrineRoseBlock.CHARGES;

public class STPoIs {
    public static final DeferredRegister<PoiType> POIS = DeferredRegister.create(BuiltInRegistries.POINT_OF_INTEREST_TYPE, Subterrous.MOD_ID);

    public static Supplier<PoiType> INVENTORY_NODE = POIS.register("inventory_node", () -> new PoiType(
            Arrays.stream(DyeColor.values()).limit(16).flatMap(color -> STBlocks.INVENTORY_NODES.get(color).get().getStateDefinition().getPossibleStates().stream()).collect(ImmutableSet.toImmutableSet())
            , 1, 1));
    public static Supplier<PoiType> INVENTORY_NODE_DELICATE_DYES = POIS.register("inventory_node_delicate_dyes", () -> new PoiType(
            DelicateDyesIntegration.INVENTORY_NODES.values().stream().flatMap(block -> block.get().getStateDefinition().getPossibleStates().stream()).collect(ImmutableSet.toImmutableSet())
            , 1, 1));
    public static Supplier<PoiType> CITRINE_ROSE = POIS.register("citrine_rose", () -> new PoiType(
            Set.of(
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 1),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 2),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 3),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 4),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 5),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 6),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 7),
                    STBlocks.CITRINE_ROSE.get().defaultBlockState().setValue(CHARGES, 8),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 1),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 2),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 3),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 4),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 5),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 6),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 7),
                    STBlocks.POTTED_CITRINE_ROSE.get().defaultBlockState().setValue(PottedCitrineRoseBlock.CHARGES, 8)
            )
            , 1, 1));
}
