package net.hecco.subterrous.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.Subterrous;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class STBiomeModifiers {
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIERS = DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Subterrous.MOD_ID);

    public static Supplier<MapCodec<AddFeaturesByTemperatureBiomeModifier>> ADD_FEATURES_BY_TEMPERATURE = BIOME_MODIFIERS.register("add_features_by_temperature", () ->
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(AddFeaturesByTemperatureBiomeModifier::biomes),
                    Codec.FLOAT.fieldOf("min_temperature").forGetter(AddFeaturesByTemperatureBiomeModifier::minTemp),
                    Codec.FLOAT.fieldOf("max_temperature").forGetter(AddFeaturesByTemperatureBiomeModifier::maxTemp),
                    PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(AddFeaturesByTemperatureBiomeModifier::features),
                    GenerationStep.Decoration.CODEC.fieldOf("step").forGetter(AddFeaturesByTemperatureBiomeModifier::step)
                ).apply(instance, AddFeaturesByTemperatureBiomeModifier::new)
            ));

    public static Supplier<MapCodec<AddFeaturesByConfigBiomeModifier>> ADD_FEATURES_BY_CONFIG = BIOME_MODIFIERS.register("add_features_by_config", () ->
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                            Biome.LIST_CODEC.fieldOf("biomes").forGetter(AddFeaturesByConfigBiomeModifier::biomes),
                            Codec.STRING.fieldOf("config_value").forGetter(AddFeaturesByConfigBiomeModifier::config),
                            PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(AddFeaturesByConfigBiomeModifier::features),
                            GenerationStep.Decoration.CODEC.fieldOf("step").forGetter(AddFeaturesByConfigBiomeModifier::step)
                    ).apply(instance, AddFeaturesByConfigBiomeModifier::new)
            ));

    public static Supplier<MapCodec<AddFeaturesByConfigTemperatureBiomeModifier>> ADD_FEATURES_BY_TEMPERATURE_CONFIG = BIOME_MODIFIERS.register("add_features_by_temperature_configurable", () ->
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                            Biome.LIST_CODEC.fieldOf("biomes").forGetter(AddFeaturesByConfigTemperatureBiomeModifier::biomes),
                            Codec.STRING.fieldOf("config_value").forGetter(AddFeaturesByConfigTemperatureBiomeModifier::config),
                            Codec.FLOAT.fieldOf("min_temperature").forGetter(AddFeaturesByConfigTemperatureBiomeModifier::minTemp),
                            Codec.FLOAT.fieldOf("max_temperature").forGetter(AddFeaturesByConfigTemperatureBiomeModifier::maxTemp),
                            PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(AddFeaturesByConfigTemperatureBiomeModifier::features),
                            GenerationStep.Decoration.CODEC.fieldOf("step").forGetter(AddFeaturesByConfigTemperatureBiomeModifier::step)
                    ).apply(instance, AddFeaturesByConfigTemperatureBiomeModifier::new)
            ));

}
