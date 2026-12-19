package net.hecco.subterrous.registry.content;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.definition.entity.bulwark.BulwarkEntity;
import net.hecco.subterrous.definition.entity.dnt.minecart.AbstractDNTMinecart;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.large_area_effect.RedriftCloud;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.definition.entity.dnt.DntEntity;
import net.hecco.subterrous.definition.entity.sparkgel_arrow.SparkgelArrow;
import net.hecco.subterrous.definition.entity.sparkslime.Sparkslime;
import net.hecco.subterrous.definition.entity.throwing_pick.ThrowingPick;
import net.hecco.subterrous.registry.misc.STEntityRegistries;
import net.hecco.subterrous.registry.misc.STGenerationRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;

import javax.lang.model.type.PrimitiveType;
import java.util.function.Supplier;

public class STEntities {

    public static final Supplier<EntityType<Erythmite>> ERYTHMITE = register("erythmite", () -> EntityType.Builder.of(Erythmite::new, MobCategory.valueOf(STEntityRegistries.MobCategories.ERYTHMITE_ST))
            .clientTrackingRange(8).sized(0.9F, 0.4F).build("erythmite"));

    public static final Supplier<EntityType<Sparkslime>> SPARKSLIME = register("sparkslime", () -> EntityType.Builder.of(Sparkslime::new, MobCategory.MONSTER)
            .clientTrackingRange(8).sized(0.9F, 0.5F).build("sparkslime"));

    public static final Supplier<EntityType<Miasmer>> MIASMER = register("miasmer", () -> EntityType.Builder.of(Miasmer::new, MobCategory.MONSTER)
            .clientTrackingRange(8).sized(1.0F, 3.0F).build("miasmer"));

//    public static final Supplier<EntityType<CitrineGolem>> CITRINE_GOLEM = register("citrine_golem", () -> EntityType.Builder.of(CitrineGolem::new, MobCategory.MISC)
//            .clientTrackingRange(8).sized(0.4F, 0.8F).build("citrine_golem"));

    public static final Supplier<EntityType<LargeAreaEffectCloud>> LARGE_EFFECT_CLOUD = register("large_effect_cloud", () -> EntityType.Builder.of(LargeAreaEffectCloud::new, MobCategory.MISC)
            .fireImmune().sized(6.0F, 4.5f).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build("large_effect_cloud"));

    public static final Supplier<EntityType<RedriftCloud>> REDRIFT_CLOUD = register("redrift_cloud", () -> EntityType.Builder.of(RedriftCloud::new, MobCategory.MISC)
            .fireImmune().sized(6.0F, 4.5f).clientTrackingRange(10).updateInterval(Integer.MAX_VALUE).build("redrift_cloud"));

    public static final Supplier<EntityType<ThrowingPick>> THROWING_PICK = register("throwing_pick", () -> EntityType.Builder.<ThrowingPick>of((ThrowingPick::new), MobCategory.MISC)
            .clientTrackingRange(4).updateInterval(10).sized(0.75F, 0.75F).build("throwing_pick"));

    public static final Supplier<EntityType<BulwarkEntity>> BULWARK = register("bulwark", () -> EntityType.Builder.of(BulwarkEntity::new, MobCategory.MISC)
            .clientTrackingRange(4).updateInterval(1).sized(0.6F, 1.8F).noSave().noSummon().build("bulwark"));

    public static final Supplier<EntityType<SparkgelArrow>> SPARKGEL_ARROW = register("sparkgel_arrow", () -> EntityType.Builder.<SparkgelArrow>of(SparkgelArrow::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20).build("sparkgel_arrow"));

    public static final Supplier<EntityType<DntEntity>> DNT = register("dnt", () -> EntityType.Builder.<DntEntity>of(DntEntity::new, MobCategory.MISC)
            .fireImmune().sized(0.98F, 0.98F).eyeHeight(0.15F).clientTrackingRange(10).updateInterval(10).build("dnt"));

    public static final Supplier<EntityType<AbstractDNTMinecart>> DNT_MINECART = register("dnt_minecart", () -> EntityType.Builder.<AbstractDNTMinecart>of(STEntities::tryGetDNTClass, MobCategory.MISC)
            .sized(0.98F, 0.7F).passengerAttachments(0.1875F).clientTrackingRange(8).build("dnt_minecart"));

    public static <T extends AbstractDNTMinecart> T tryGetDNTClass(EntityType<AbstractDNTMinecart> type, Level level) {
        try {
            return ReflectionUtils.createReflection("net.hecco.subterrous.entity.DNTMinecart", new Class<?>[]{EntityType.class, Level.class}, type, level);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

//    public static final Supplier<EntityType<WolframBolt>> WOLFRAM_BOLT = register("wolfram_bolt", () -> EntityType.Builder.<WolframBolt>of(WolframBolt::new, MobCategory.MISC)
//            .sized(0.75F, 0.75F).clientTrackingRange(4).updateInterval(20).build("wolfram_bolt"));

    private static <E extends Entity> Supplier<EntityType<E>> register(String id, Supplier<EntityType<E>> registry) {
        return NLServices.REGISTRY.registerEntityType(Subterrous.MOD_ID, id, registry);
    }

    public static void register() {
    }
}
