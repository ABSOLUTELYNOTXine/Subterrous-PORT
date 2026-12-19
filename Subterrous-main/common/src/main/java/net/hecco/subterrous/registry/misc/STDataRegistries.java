package net.hecco.subterrous.registry.misc;

import net.hecco.nexuslib.lib.loader_agnostic.commandRegistry.NLCommandRegistry;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.command.CladdingCommand;
import net.hecco.subterrous.definition.command.GiveCladdingsDebugCommand;
import net.hecco.subterrous.definition.command.argument.CladdingArgument;
import net.hecco.subterrous.definition.trigger.*;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootTable;

import java.util.function.Supplier;

public class STDataRegistries {

    public static void register() {
        CriteriaTriggers.register();
        if (NLServices.PLATFORM.isDevelopmentEnvironment()) {
            Commands.register();
        }
    }

    public static class CriteriaTriggers {
        public static final Supplier<PlayNoteChannelTrigger> PLAY_NOTE_CHANNEL = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "play_note_channel", PlayNoteChannelTrigger::new);
        public static final Supplier<ThrowingPickTrigger> THROWING_PICK = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "throwing_pick", ThrowingPickTrigger::new);
        public static final Supplier<AvoidSparkslimeAttackTrigger> AVOID_SPARKSLIME_ATTACK = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "avoid_sparkslime_attack", AvoidSparkslimeAttackTrigger::new);
        public static final Supplier<NegateHardnessTrigger> NEGATES_HARDNESS = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "negates_hardness", NegateHardnessTrigger::new);
        public static final Supplier<LedgerTrigger> LEDGER = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "ledger", LedgerTrigger::new);
        public static final Supplier<UseCitrineRoseTrigger> USE_CITRINE_ROSE = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "use_citrine_rose", UseCitrineRoseTrigger::new);
        public static final Supplier<DecapitateMiasmerTrigger> DECAPITATE_MIASMER = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "decapitate_miasmer", DecapitateMiasmerTrigger::new);
        public static final Supplier<BulwarkBashTrigger> BULWARK_BASH = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "bulwark_bash", BulwarkBashTrigger::new);
        public static final Supplier<PlaceRedstoneNodesTrigger> PLACE_REDSTONE_NODES = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "place_redstone_nodes", PlaceRedstoneNodesTrigger::new);
        public static final Supplier<RelocateErythmiteEggsTrigger> RELOCATE_ERYTHMITE_EGGS = NLServices.REGISTRY.registerCriterionTriggerType(Subterrous.MOD_ID, "relocate_erythmite_eggs", RelocateErythmiteEggsTrigger::new);

        public static void register() {

        }
    }

    public static class LootKeys {
        //MISC
        public static final ResourceKey<LootTable> ABANDONED_ROOTWOOD_MINESHAFT = create("chests/abandonded_rootwood_mineshaft");

        //DWELLING
        public static final ResourceKey<LootTable> ROOTWOOD_DWELLING_CHEST = create("chests/rootwood_dwelling_chest");
        public static final ResourceKey<LootTable> ROOTWOOD_DWELLING_DECORATED_POT = create("chests/rootwood_dwelling_decorated_pot");
        public static final ResourceKey<LootTable> ROOTWOOD_DWELLING_SUSPICIOUS_GRAVEL = create("chests/rootwood_dwelling_suspicious_gravel");

        public static final ResourceKey<LootTable> ERYTHMITE_SHEARING = create("gameplay/erythmite_shearing");

        private static ResourceKey<LootTable> create(String id) {
            return ResourceKey.create(Registries.LOOT_TABLE, Subterrous.id(id));
        }
    }

    public static class DamageTypes {
        public static final ResourceKey<DamageType> THROWING_PICK = ResourceKey.create(Registries.DAMAGE_TYPE, Subterrous.id("throwing_pick"));
        public static final ResourceKey<DamageType> REDRIFT = ResourceKey.create(Registries.DAMAGE_TYPE, Subterrous.id("redrift"));
        public static final ResourceKey<DamageType> REDSTONE_BORE = ResourceKey.create(Registries.DAMAGE_TYPE, Subterrous.id("redstone_bore"));
        public static final ResourceKey<DamageType> ERYTHMITE_SHEAR = ResourceKey.create(Registries.DAMAGE_TYPE, Subterrous.id("erythmite_shear"));
        public static final ResourceKey<DamageType> BULWARK_BASH = ResourceKey.create(Registries.DAMAGE_TYPE, Subterrous.id("bulwark_bash"));

        public static void register() {

        }
    }

    public static class Enchantments {
        public static final ResourceKey<Enchantment> BATTERING = ResourceKey.create(Registries.ENCHANTMENT, Subterrous.id("battering"));
        public static final ResourceKey<Enchantment> CONCUSSIVE = ResourceKey.create(Registries.ENCHANTMENT, Subterrous.id("concussive"));
    }

    public static class Commands {
        public static void register() {
            NLCommandRegistry.add(((commandSourceStackCommandDispatcher, commandBuildContext) -> {
                CladdingCommand.register(commandSourceStackCommandDispatcher);
                GiveCladdingsDebugCommand.register(commandSourceStackCommandDispatcher);
            }));
            NLServices.REGISTRY.registerCommandArgumentType(Subterrous.MOD_ID, "cladding", CladdingArgument.class, SingletonArgumentInfo.contextFree(CladdingArgument::new));
        }
    }
}
