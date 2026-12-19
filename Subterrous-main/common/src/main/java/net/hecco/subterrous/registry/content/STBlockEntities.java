package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.nexuslib.platform.services.NLRegistryHelper;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.block.entity.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

import static net.hecco.subterrous.registry.content.STBlocks.*;

public class STBlockEntities {
    public static final Supplier<BlockEntityType<NoteChannelBlockEntity>> NOTE_CHANNEL = registerBlockEntity("note_channel", NoteChannelBlockEntity::new, STBlocks.NOTE_CHANNEL_BASE);
    public static final Supplier<BlockEntityType<MiasmerHeadBlockEntity>> MIASMER_HEAD = registerBlockEntity("miasmer_head", MiasmerHeadBlockEntity::new, STBlocks.MIASMER_HEAD);
    public static final Supplier<BlockEntityType<LedgerLecternBlockEntity>> LEDGER_LECTERN = registerBlockEntity("ledger_lectern", LedgerLecternBlockEntity::new, STBlocks.LEDGER_LECTERN);
    public static final Supplier<BlockEntityType<RedstoneHeartBlockEntity>> REDSTONE_HEART = registerBlockEntity("redstone_heart", RedstoneHeartBlockEntity::new, STBlocks.REDSTONE_HEART);
    public static final Supplier<BlockEntityType<CalibratedRedstoneHeartBlockEntity>> CALIBRATED_REDSTONE_HEART = registerBlockEntity("calibrated_redstone_heart", CalibratedRedstoneHeartBlockEntity::new, STBlocks.CALIBRATED_REDSTONE_HEART);
    public static final Supplier<BlockEntityType<CalibratedDaylightDetectorBlockEntity>> CALIBRATED_DAYLIGHT_DETECTOR = registerBlockEntity("calibrated_daylight_detector", CalibratedDaylightDetectorBlockEntity::new, STBlocks.CALIBRATED_DAYLIGHT_DETECTOR);
    public static final Supplier<BlockEntityType<StochastorBlockEntity>> STOCHASTOR = registerBlockEntity("stochastor", StochastorBlockEntity::new, STBlocks.STOCHASTOR);
    public static final Supplier<BlockEntityType<CitrineRoseBlockEntity>> CITRINE_ROSE = registerBlockEntity("citrine_rose", CitrineRoseBlockEntity::new, STBlocks.CITRINE_ROSE, STBlocks.POTTED_CITRINE_ROSE);
    public static final Supplier<BlockEntityType<LucentGlassBlockEntity>> LUCENT_GLASS = registerBlockEntity("lucent_glass", LucentGlassBlockEntity::new, STBlocks.LUCENT_GLASS, STBlocks.LUCENT_GLASS_PANE);

    @SafeVarargs
    private static <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(String id, NLRegistryHelper.BlockEntitySupplier<T> blockEntitySupplier, Supplier<Block>... blocks) {
        return NLServices.REGISTRY.registerBlockEntityType(Subterrous.MOD_ID, id, () -> NLServices.REGISTRY.createBlockEntity(blockEntitySupplier, blocks));
    }

    public static void register() {}
}
