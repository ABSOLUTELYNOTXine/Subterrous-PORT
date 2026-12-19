package net.hecco.subterrous;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.hecco.subterrous.config.STFabricConfigValues;
import net.hecco.subterrous.data.FabricCladdingMaterialsResourceLoader;
import net.hecco.subterrous.data.FabricNoteChannelInstrumentResourceLoader;
import net.hecco.subterrous.definition.block.entity.NoteChannelBlockEntity;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.definition.item.AnimalTransponderAccessor;
import net.hecco.subterrous.definition.networking.definition_sync.CladdingMaterialsSyncPayload;
import net.hecco.subterrous.definition.networking.definition_sync.NoteChannelInstrumentsSyncPayload;
import net.hecco.subterrous.mixin.misc.EnchantmentDefinitionAccessor;
import net.hecco.subterrous.registry.*;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STConfiguration;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STResourcePacks;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.packs.PackType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class SubterrousFabric implements ModInitializer {

    public static STFabricConfigValues CONFIG = new STFabricConfigValues();

    @Override
    public void onInitialize() {
        STConfiguration.register();
        SubterrousFabric.CONFIG = STFabricConfigValues.load();

        Subterrous.init();

        Subterrous.commonSetup();

        STFeatureGeneration.generate();
        STLootModifiers.modify();
        STMobSpawns.register();
        STServerMessages.registerPayloads();
        STClientMessages.registerPayloads();
        STBlockItemRegistries.PoIs.register();
        STResourcePacks.register();

        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new FabricCladdingMaterialsResourceLoader());
        ResourceManagerHelper.get(PackType.SERVER_DATA).registerReloadListener(new FabricNoteChannelInstrumentResourceLoader());

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            CladdingMaterialsSyncPayload claddingPayload = new CladdingMaterialsSyncPayload(CladdingMaterials.CLADDINGS);
            sender.sendPacket(claddingPayload);
            NoteChannelInstrumentsSyncPayload noteChannelPayload = new NoteChannelInstrumentsSyncPayload(NoteChannelBlockEntity.INSTRUMENTS, NoteChannelBlockEntity.TAG_INSTRUMENTS);
            sender.sendPacket(noteChannelPayload);
        });

        CommonLifecycleEvents.TAGS_LOADED.register((registryAccess, client) -> {
            try {
                Enchantment.EnchantmentDefinition definition = registryAccess.registryOrThrow(Registries.ENCHANTMENT).get(Enchantments.KNOCKBACK).definition();
                addItemsToEnchantment(definition, true, STItems.BULWARK.get());
            } catch (Exception ignored) {}
        });

        UseEntityCallback.EVENT.register((player, level, interactionHand, entity, entityHitResult) -> {
            if (entity instanceof TamableAnimal animal && animal.getType().is(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS)) {
                ItemStack stack = player.getItemInHand(interactionHand);
                InteractionResult result = null;
                if (stack.is(STItems.TRANSPONDER_COMPASS.get())) {
                    result = stack.interactLivingEntity(player, animal, interactionHand);
                } else {
                    AnimalTransponderAccessor accessor = (AnimalTransponderAccessor) animal;
                    if (stack.isEmpty() && !accessor.subterrous$getTransponderFrequency().isEmpty() && animal.getOwner() == player && player.isCrouching()) {
                        animal.playSound(STSounds.TRANSPONDER_COMPASS_UNEQUIP.get());
                        animal.gameEvent(GameEvent.ENTITY_INTERACT);
                        animal.spawnAtLocation(accessor.subterrous$getTransponderFrequency().copy());
                        accessor.subterrous$setTransponderFrequency(ItemStack.EMPTY);
                        result = InteractionResult.SUCCESS;
                    }
                }
                if (result != null) {
                    return result;
                }
            }
            return InteractionResult.PASS;
        });
    }

    private static void addItemsToEnchantment(Enchantment.EnchantmentDefinition definition, boolean primary, Item... items) {
        List<Holder<Item>> newSupported = new ArrayList<>();
        definition.supportedItems().forEach(newSupported::add);
        Arrays.stream(items).forEach(item -> newSupported.add(BuiltInRegistries.ITEM.wrapAsHolder(item)));
        ((EnchantmentDefinitionAccessor) (Object) definition).subterrous$setSupportedItems(HolderSet.direct(newSupported));
        if (primary) {
            List<Holder<Item>> newPrimary = new ArrayList<>();
            definition.supportedItems().forEach(newPrimary::add);
            Arrays.stream(items).forEach(item -> newPrimary.add(BuiltInRegistries.ITEM.wrapAsHolder(item)));
            ((EnchantmentDefinitionAccessor) (Object) definition).subterrous$setPrimaryItems(Optional.of(HolderSet.direct(newPrimary)));
        }
    }
}
