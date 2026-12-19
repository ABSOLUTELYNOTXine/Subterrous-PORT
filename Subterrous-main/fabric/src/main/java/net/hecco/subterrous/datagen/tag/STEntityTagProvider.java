package net.hecco.subterrous.datagen.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.integration.STCompat;
import net.hecco.subterrous.registry.integration.mods.DungeonsDelightIntegration;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;

import java.util.concurrent.CompletableFuture;

public class STEntityTagProvider extends FabricTagProvider.EntityTypeTagProvider {

    public STEntityTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        getOrCreateTagBuilder(EntityTypeTags.FROG_FOOD)
                .add(STEntities.SPARKSLIME.get())
        ;

        getOrCreateTagBuilder(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS)
                .add(EntityType.WOLF)
                .add(EntityType.CAT)
                .add(EntityType.PARROT)
                .add(EntityType.HORSE)
                .add(EntityType.DONKEY)
                .add(EntityType.MULE)
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.CAVERNS_AND_CHASMS_MOD_ID, "rat"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.SPAWN_MOD_ID, "hamster"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.PET_CEMETERY_MOD_ID, "zombie_wolf"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.PET_CEMETERY_MOD_ID, "zombie_cat"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.PET_CEMETERY_MOD_ID, "zombie_parrot"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.PET_CEMETERY_MOD_ID, "skeleton_wolf"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.PET_CEMETERY_MOD_ID, "skeleton_cat"))
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.PET_CEMETERY_MOD_ID, "skeleton_parrot"))
        ;

        getOrCreateTagBuilder(STTags.EntityTags.CITRINE_ROSE_BURNS)
                .add(EntityType.ZOMBIE)
                .add(EntityType.DROWNED)
                .add(EntityType.ZOMBIE_VILLAGER)
                .add(EntityType.SKELETON)
                .add(EntityType.STRAY)
                .add(EntityType.BOGGED)
                .add(EntityType.PHANTOM)
        ;

        getOrCreateTagBuilder(STTags.EntityTags.REDUCED_HEALTH_NEGATION)
                .add(EntityType.ENDER_DRAGON)
                .addOptional(ResourceLocation.fromNamespaceAndPath(STCompat.DUNGEONS_DELIGHT_MOD_ID, "monster_yam"))
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath(STCompat.COMMON_MOD_ID, "bosses"))
        ;

        getOrCreateTagBuilder(STTags.EntityTags.PARTIALLY_REDUCED_HEALTH_NEGATION)
                .add(EntityType.WITHER)
        ;

        getOrCreateTagBuilder(STTags.EntityTags.HEALTH_NEGATION_IMMUNE)
                .add(EntityType.WARDEN)
                .addOptionalTag(ResourceLocation.fromNamespaceAndPath(STCompat.TWILIGHT_FOREST_MOD_ID, "bosses"))
        ;
    }
}
