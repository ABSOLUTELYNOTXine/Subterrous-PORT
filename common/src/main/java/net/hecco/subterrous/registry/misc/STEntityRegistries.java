package net.hecco.subterrous.registry.misc;

import com.mojang.serialization.MapCodec;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.definition.entity.predicate.ErythmitePredicate;
import net.hecco.subterrous.definition.predicate.SparkslimePredicate;
import net.hecco.subterrous.registry.content.STEntities;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.monster.Monster;

import java.util.function.Supplier;

public class STEntityRegistries {

    public static void register() {
        EntityPredicates.register();
        DefaultAttributes.registerDefaultAttributes();
    }

    public static class MobCategories  {
        public static final String ERYTHMITE_ST = "ERYTHMITE_ST";
    }

    public static class DefaultAttributes {
        public static void registerDefaultAttributes() {
            NLServices.REGISTRY.registerDefaultAttributes(STEntities.ERYTHMITE, Erythmite::createMobAttributes);
            NLServices.REGISTRY.registerDefaultAttributes(STEntities.SPARKSLIME, Monster::createMonsterAttributes);
            NLServices.REGISTRY.registerDefaultAttributes(STEntities.MIASMER, Miasmer::createMobAttributes);
        }
    }

    public static class EntityPredicates {
        public static final Supplier<MapCodec<SparkslimePredicate>> SPARKSLIME = register("sparkslime", () -> SparkslimePredicate.CODEC);
        public static final Supplier<MapCodec<ErythmitePredicate>> ERYTHMITE = register("erythmite", () -> ErythmitePredicate.CODEC);

        private static <C extends EntitySubPredicate, T extends MapCodec<C>> Supplier<T> register(String name, Supplier<T> feature) {
            return NLServices.REGISTRY.register(Subterrous.MOD_ID, name, (Registry<T>) BuiltInRegistries.ENTITY_SUB_PREDICATE_TYPE, feature);
        }

        public static void register() {
        }
    }
}
