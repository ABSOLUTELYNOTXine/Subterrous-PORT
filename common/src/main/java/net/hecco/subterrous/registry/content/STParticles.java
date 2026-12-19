package net.hecco.subterrous.registry.content;

import com.mojang.serialization.MapCodec;
import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.Subterrous;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.function.Function;
import java.util.function.Supplier;

public class STParticles {
    public static final Supplier<SimpleParticleType> REDSTONE_SPARK = registerParticle("redstone_spark");
    public static final Supplier<SimpleParticleType> REDSTONE_GLEAM = registerParticle("redstone_gleam");
    public static final Supplier<SimpleParticleType> TINTED_REDSTONE_GLEAM = registerParticle("tinted_redstone_gleam");
    public static final Supplier<SimpleParticleType> SCULK_REDSTONE_GLEAM = registerParticle("sculk_redstone_gleam");
    public static final Supplier<SimpleParticleType> REDSTONE_AIR = registerParticle("redstone_air");
    public static final Supplier<SimpleParticleType> REDSTONE_PULSE = registerParticle("redstone_pulse");
    public static final Supplier<SimpleParticleType> REDRIFT_FLECKS = registerParticle("redrift_flecks");
    public static final Supplier<SimpleParticleType> REDRIFT_CLOUD = registerParticle("redrift_cloud");
    public static final Supplier<ParticleType<ColorParticleOption>> BILLOWING_EFFECT = registerParticle("billowing_effect", ColorParticleOption::codec, ColorParticleOption::streamCodec);
    public static final Supplier<SimpleParticleType> SPARK_EXPLOSION = registerParticle("spark_explosion");
    public static final Supplier<SimpleParticleType> SPARK_EXPLOSION_EMITTER = registerParticle("spark_explosion_emitter");
    public static final Supplier<SimpleParticleType> AMETHYST_CLADDING_EFFECT = registerParticle("amethyst_cladding_effect");
    public static final Supplier<SimpleParticleType> CITRINE_CLADDING_EFFECT = registerParticle("citrine_cladding_effect");
    public static final Supplier<SimpleParticleType> EMERALD_CLADDING_EFFECT = registerParticle("emerald_cladding_effect");
    public static final Supplier<SimpleParticleType> QUARTZ_CLADDING_EFFECT = registerParticle("quartz_cladding_effect");
    public static final Supplier<SimpleParticleType> LAPIS_CLADDING_EFFECT = registerParticle("lapis_cladding_effect");
    public static final Supplier<SimpleParticleType> DIAMOND_GLEAM = registerParticle("diamond_gleam");
    public static final Supplier<SimpleParticleType> LAPIS_GLEAM = registerParticle("lapis_gleam");
    public static final Supplier<SimpleParticleType> EMERALD_GLEAM = registerParticle("emerald_gleam");
    public static final Supplier<SimpleParticleType> AMETHYST_GLEAM = registerParticle("amethyst_gleam");
    public static final Supplier<SimpleParticleType> CITRINE_GLEAM = registerParticle("citrine_gleam");
    public static final Supplier<SimpleParticleType> QUARTZ_GLEAM = registerParticle("quartz_gleam");
    public static final Supplier<SimpleParticleType> CITRINE_ROSE_BLOOM = registerParticle("citrine_rose_bloom");
    public static final Supplier<SimpleParticleType> CITRINE_GLOW = registerParticle("citrine_glow");
    public static final Supplier<SimpleParticleType> CITRINE_GLIMMER = registerParticle("citrine_glimmer");

    private static Supplier<SimpleParticleType> registerParticle(String id) {
        return NLServices.REGISTRY.registerParticleType(Subterrous.MOD_ID, id);
    }

    private static <T extends ParticleOptions> Supplier<ParticleType<T>> registerParticle(String id, Function<ParticleType<T>, MapCodec<T>> codec, Function<ParticleType<T>, StreamCodec<? super RegistryFriendlyByteBuf, T>> streamCodec) {
        return NLServices.REGISTRY.registerParticleType(Subterrous.MOD_ID, id, codec, streamCodec);
    }

    public static void register() {

    }
}
