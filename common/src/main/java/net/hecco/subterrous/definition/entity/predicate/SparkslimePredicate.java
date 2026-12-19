package net.hecco.subterrous.definition.predicate;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.definition.entity.sparkslime.Sparkslime;
import net.hecco.subterrous.registry.misc.STEntityRegistries;
import net.minecraft.advancements.critereon.EntitySubPredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public record SparkslimePredicate(MinMaxBounds.Ints size) implements EntitySubPredicate
{
    public static final MapCodec<SparkslimePredicate> CODEC = RecordCodecBuilder.mapCodec((instance) -> {
        return instance.group(MinMaxBounds.Ints.CODEC.optionalFieldOf("size", MinMaxBounds.Ints.ANY).forGetter(SparkslimePredicate::size)).apply(instance, SparkslimePredicate::new);
    });

    public SparkslimePredicate(MinMaxBounds.Ints size) {
        this.size = size;
    }

    public static SparkslimePredicate sized(MinMaxBounds.Ints size) {
        return new SparkslimePredicate(size);
    }

    public boolean matches(Entity entity, ServerLevel level, @Nullable Vec3 position) {
        if (entity instanceof Sparkslime slime) return this.size.matches(slime.getSize());
        else return false;
    }

    public MapCodec<SparkslimePredicate> codec() { return STEntityRegistries.EntityPredicates.SPARKSLIME.get(); }

    public MinMaxBounds.Ints size() {
        return this.size;
    }
}