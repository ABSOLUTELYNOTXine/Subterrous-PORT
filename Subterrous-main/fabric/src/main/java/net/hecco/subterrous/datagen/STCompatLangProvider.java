package net.hecco.subterrous.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.hecco.nexuslib.lib.util.NLUtility;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.registry.integration.mods.BountifulFaresIntegration;
import net.hecco.subterrous.registry.integration.mods.CavernsAndChasmsIntegration;
import net.hecco.subterrous.registry.integration.mods.NoMansLandIntegration;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class STCompatLangProvider extends FabricLanguageProvider {
    protected Set<String> usedTranslationKeys = new HashSet();
    public STCompatLangProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, "en_us_", registryLookup);
    }

    public void generate(FabricLanguageProvider.TranslationBuilder builder, String key, String translation) {
        if (!this.usedTranslationKeys.contains(key)) {
            builder.add(key, translation);
            this.usedTranslationKeys.add(key);
        }
    }

    public void generate(FabricLanguageProvider.TranslationBuilder translationBuilder, Block block, String translation) {
        this.generate(translationBuilder, block.getDescriptionId(), translation);
    }

    public void generate(FabricLanguageProvider.TranslationBuilder translationBuilder, Item item, String translation) {
        this.generate(translationBuilder, item.getDescriptionId(), translation);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {

        generate(translationBuilder, CavernsAndChasmsIntegration.SPINEL_TORCH_ITEM.get(), "Spinel Torch");
        generate(translationBuilder, CavernsAndChasmsIntegration.SPINEL_TORCH.get(), "Spinel Torch");
        generate(translationBuilder, CavernsAndChasmsIntegration.SPINEL_WALL_TORCH.get(), "Spinel Torch");

        generate(translationBuilder, CavernsAndChasmsIntegration.TURQUOISE_TORCH_ITEM.get(), "Turquoise Torch");
        generate(translationBuilder, CavernsAndChasmsIntegration.TURQUOISE_TORCH.get(), "Turquoise Torch");
        generate(translationBuilder, CavernsAndChasmsIntegration.TURQUOISE_WALL_TORCH.get(), "Turquoise Torch");

        generate(translationBuilder, CavernsAndChasmsIntegration.ZIRCONIA_TORCH_ITEM.get(), "Zirconia Torch");
        generate(translationBuilder, CavernsAndChasmsIntegration.ZIRCONIA_TORCH.get(), "Zirconia Torch");
        generate(translationBuilder, CavernsAndChasmsIntegration.ZIRCONIA_WALL_TORCH.get(), "Zirconia Torch");

        generate(translationBuilder, NoMansLandIntegration.ROOTWOOD_BOOKSHELF.get(), "Rootwood Bookshelf");
        generate(translationBuilder, NoMansLandIntegration.VIRID_BOOKSHELF.get(), "Virid Bookshelf");

        generate(translationBuilder, CavernsAndChasmsIntegration.WOLFRAM_BRICKS.get(), "Wolfram Plated Bricks");
        generate(translationBuilder, CavernsAndChasmsIntegration.WOLFRAM_BRICK_STAIRS.get(), "Wolfram Plated Brick Stairs");
        generate(translationBuilder, CavernsAndChasmsIntegration.WOLFRAM_BRICK_SLAB.get(), "Wolfram Plated Brick Slab");
        generate(translationBuilder, CavernsAndChasmsIntegration.WOLFRAM_BRICK_WALL.get(), "Wolfram Plated Brick Wall");
        generate(translationBuilder, CavernsAndChasmsIntegration.CHISELED_WOLFRAM_BRICKS.get(), "Chiseled Wolfram Plated Bricks");

        generate(translationBuilder, BountifulFaresIntegration.ROOTWOOD_TRELLIS.get(), "Rootwood Trellis");
        generate(translationBuilder, BountifulFaresIntegration.VIRID_TRELLIS.get(), "Virid Trellis");

        var compat_content = Subterrous.COMPAT_MANAGER.CONTENT_TO_INTEGRATION.keySet().stream().map(Supplier::get).toList();
        for (Object content : compat_content) {
            if (content instanceof Block block && !usedTranslationKeys.contains(block.getDescriptionId())) {
                translationBuilder.add(block.getDescriptionId(), NLUtility.toSentanceCase(BuiltInRegistries.BLOCK.getKey(block).getPath()));
                usedTranslationKeys.add(block.getDescriptionId());
            }
            if (content instanceof Item item && !usedTranslationKeys.contains(item.getDescriptionId())) {
                translationBuilder.add(item.getDescriptionId(), NLUtility.toSentanceCase(BuiltInRegistries.ITEM.getKey(item).getPath()));
                usedTranslationKeys.add(item.getDescriptionId());
            }
        }

        translationBuilder.add("cladding_material.dungeonsdelight.stained", "Stained Material");
        translationBuilder.add("cladding_material.caverns_and_chasms.spinel", "Spinel Material");
        translationBuilder.add("cladding_material.caverns_and_chasms.turquoise", "Turquoise Material");


        translationBuilder.add("painting.subterrous.malignance.title", "Malignance");
        translationBuilder.add("painting.subterrous.malignance.author", "§k?????");
    }


}
