package net.hecco.subterrous.definition.entity.predicate;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.registry.misc.STEntityRegistries;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public record ErythmitePredicate(boolean hasEars) implements EntitySubPredicate {
    public static final MapCodec<ErythmitePredicate> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("has_ears", Boolean.valueOf(false)).forGetter(ErythmitePredicate::hasEars)).apply(instance, ErythmitePredicate::new)
    );

    public static final ErythmitePredicate HAS_NO_EARS = new ErythmitePredicate(false);

    public ErythmitePredicate(boolean hasEars) {
        this.hasEars = hasEars;
    }

    @Override
    public MapCodec<ErythmitePredicate> codec() {
        return STEntityRegistries.EntityPredicates.ERYTHMITE.get();
    }

    @Override
    public boolean matches(Entity entity, ServerLevel level, Vec3 position) {
        return entity instanceof Erythmite erythmite && erythmite.hasAntennae() == this.hasEars;
    }
}