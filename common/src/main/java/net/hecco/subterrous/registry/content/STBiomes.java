package net.hecco.subterrous.registry.content;

//import com.terraformersmc.biolith.api.biome.BiomePlacement;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.worldgen.biome.RedstoneCavesBiome;
import net.hecco.subterrous.definition.worldgen.biome.RootwoodThicketBiome;
import net.hecco.subterrous.platform.Services;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;

public class STBiomes {
    public static final ResourceKey<Biome> REDSTONE_CAVES = ResourceKey.create(Registries.BIOME, Subterrous.id("redstone_caves"));
    public static final ResourceKey<Biome> ROOTWOOD_THICKET = ResourceKey.create(Registries.BIOME, Subterrous.id("rootwood_thicket"));

    public static void bootstrap(BootstrapContext<Biome> ctx) {
        ctx.register(REDSTONE_CAVES, RedstoneCavesBiome.create(ctx));
        ctx.register(ROOTWOOD_THICKET, RootwoodThicketBiome.create(ctx));
    }

    public static void registerBiomePlacement() {
//        if (Services.CONFIG.getBoolConfigValue("redstoneCavesCanGenerate")) {
//            BiomePlacement.addOverworld(REDSTONE_CAVES, new Climate.ParameterPoint(
//                    Climate.Parameter.span(-0.8F, 0.2F),        // temperature
//                    Climate.Parameter.span(-0.3F, 0.1F),        // humidity
//                    Climate.Parameter.span(-0.3F, 0.2F),        // continentalness
//                    Climate.Parameter.span(-0.2F, 0.1F),        // erosion
//                    Climate.Parameter.span(0.8F, 2.2f),         // depth <!>
//                    Climate.Parameter.point(-0.21F),     // weirdness
//                    0 //offset(?)
//            ));
//        }
//        if (Services.CONFIG.getBoolConfigValue("rootwoodThicketCanGenerate")) {
//            BiomePlacement.addOverworld(ROOTWOOD_THICKET, new Climate.ParameterPoint(
//                    Climate.Parameter.span(-0.3F, 0.2F),            // temperature
//                    Climate.Parameter.span(-0.2F, 0.8F),            // humidity
//                    Climate.Parameter.span(-0.1F, 0.3F),            // continentalness
//                    Climate.Parameter.span(0.8F, 1.0F),             // erosion
//                    Climate.Parameter.span(0.3F, 0.8f),             // depth <!>
//                    Climate.Parameter.point(0.2F),     // weirdness
//                    0 //offset(?)
//            ));
//        }
    }
}
