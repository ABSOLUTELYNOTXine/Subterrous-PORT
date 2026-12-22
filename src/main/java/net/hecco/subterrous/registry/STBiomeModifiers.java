package net.hecco.subterrous.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.SubterrousForge;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class STBiomeModifiers {
    private static final DeferredRegister<Codec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, SubterrousForge.MOD_ID);

    public static final RegistryObject<Codec<? extends BiomeModifier>> ADD_FEATURES_BY_CONFIG =
            BIOME_MODIFIER_SERIALIZERS.register("add_features_by_config", () ->
                    RecordCodecBuilder.<AddFeaturesByConfigBiomeModifier>mapCodec(instance -> instance.group(
                            Biome.LIST_CODEC.fieldOf("biomes")
                                    .forGetter(AddFeaturesByConfigBiomeModifier::biomes),
                            Codec.STRING.fieldOf("config_value")
                                    .forGetter(AddFeaturesByConfigBiomeModifier::configValue),
                            PlacedFeature.LIST_CODEC.fieldOf("features")
                                    .forGetter(AddFeaturesByConfigBiomeModifier::features),
                            GenerationStep.Decoration.CODEC.fieldOf("step")
                                    .forGetter(AddFeaturesByConfigBiomeModifier::step)
                    ).apply(instance, AddFeaturesByConfigBiomeModifier::new)).codec()
            );

    public static final RegistryObject<Codec<? extends BiomeModifier>> ADD_FEATURES_BY_TEMPERATURE_CONFIGURABLE =
            BIOME_MODIFIER_SERIALIZERS.register("add_features_by_temperature_configurable", () ->
                    RecordCodecBuilder.<AddFeaturesByTemperatureConfigBiomeModifier>mapCodec(instance -> instance.group(
                            Biome.LIST_CODEC.fieldOf("biomes")
                                    .forGetter(AddFeaturesByTemperatureConfigBiomeModifier::biomes),
                            Codec.STRING.fieldOf("config_value")
                                    .forGetter(AddFeaturesByTemperatureConfigBiomeModifier::configValue),
                            Codec.FLOAT.fieldOf("min_temperature")
                                    .forGetter(AddFeaturesByTemperatureConfigBiomeModifier::minTemperature),
                            Codec.FLOAT.fieldOf("max_temperature")
                                    .forGetter(AddFeaturesByTemperatureConfigBiomeModifier::maxTemperature),
                            PlacedFeature.LIST_CODEC.fieldOf("features")
                                    .forGetter(AddFeaturesByTemperatureConfigBiomeModifier::features),
                            GenerationStep.Decoration.CODEC.fieldOf("step")
                                    .forGetter(AddFeaturesByTemperatureConfigBiomeModifier::step)
                    ).apply(instance, AddFeaturesByTemperatureConfigBiomeModifier::new)).codec()
            );

    private STBiomeModifiers() {
    }

    public static void register(net.minecraftforge.eventbus.api.IEventBus modBus) {
        BIOME_MODIFIER_SERIALIZERS.register(modBus);
    }
}
