package net.hecco.subterrous;

import net.hecco.subterrous.definition.block.entity.NoteChannelBlockEntity;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterialResourceLoader;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterials;
import net.hecco.subterrous.definition.data.note_channel_instrument.NoteChannelInstrumentResourceLoader;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.definition.entity.sparkslime.Sparkslime;
import net.hecco.subterrous.definition.item.AnimalTransponderAccessor;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.hecco.subterrous.definition.item.TransponderCompassItem;
import net.hecco.subterrous.definition.networking.definition_sync.CladdingMaterialsSyncPayload;
import net.hecco.subterrous.definition.networking.definition_sync.NoteChannelInstrumentsSyncPayload;
import net.hecco.subterrous.mixin.misc.EnchantmentDefinitionAccessor;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STEntities;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STAttributes;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@EventBusSubscriber(modid = Subterrous.MOD_ID)
public class NeoForgeEvents {
    @SubscribeEvent
    public static void onRegisterSpawnRestrictions(RegisterSpawnPlacementsEvent event) {
        event.register(STEntities.ERYTHMITE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Erythmite::canSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(STEntities.MIASMER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Miasmer::canSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
        event.register(STEntities.SPARKSLIME.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Sparkslime::canSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        CladdingMaterialsSyncPayload claddingPayload = new CladdingMaterialsSyncPayload(CladdingMaterials.CLADDINGS);
        PacketDistributor.sendToPlayer(player, claddingPayload);
        NoteChannelInstrumentsSyncPayload noteChannelPayload = new NoteChannelInstrumentsSyncPayload(NoteChannelBlockEntity.INSTRUMENTS, NoteChannelBlockEntity.TAG_INSTRUMENTS);
        PacketDistributor.sendToPlayer(player, noteChannelPayload);
    }

    @SubscribeEvent
    public static void reloadResourcesSetup(AddReloadListenerEvent event) {
        event.addListener(new CladdingMaterialResourceLoader());
        event.addListener(new NoteChannelInstrumentResourceLoader());
    }

    @SubscribeEvent
    public static void modifyLootTables(LootTableLoadEvent event) {
        if (event.getName().equals(ResourceLocation.withDefaultNamespace("chests/abandoned_mineshaft")) || event.getName().equals(ResourceLocation.withDefaultNamespace("chests/simple_dungeon"))) {
            LootTable table = event.getTable();
            table.addPool(LootPool.lootPool()
                    .setRolls(ConstantValue.exactly(1))
                    .add(LootItem.lootTableItem(STItems.TOOL_CLADDING_SMITHING_TEMPLATE.get()))
                    .when(LootItemRandomChanceCondition.randomChance(0.25f))
                    .build());
        }
    }

    @SubscribeEvent
    public static void onShieldBlock(LivingShieldBlockEvent event) {
        if (event.getEntity().getUseItem().getItem() instanceof BulwarkItem) {
            int charged = event.getEntity().getUseItem().getUseDuration(event.getEntity()) - event.getEntity().getUseItemRemainingTicks();
            if (charged >= 16) {
                event.setBlocked(event.getOriginalBlock());
            }
        }
    }

    @SubscribeEvent
    public static void onTagsUpdated(TagsUpdatedEvent event) {
        try {
            Enchantment.EnchantmentDefinition definition = event.getRegistryAccess().registryOrThrow(Registries.ENCHANTMENT).get(Enchantments.KNOCKBACK).definition();
            addItemsToEnchantment(definition, true, STItems.BULWARK.get());
        } catch (Exception ignored) {
        }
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

    @SubscribeEvent
    public static void onLoad(ModConfigEvent.Loading event) {
        Services.CONFIG.triggerConfigUpdateListeners();
    }

    @SubscribeEvent
    public static void onReload(ModConfigEvent.Reloading event) {
        Services.CONFIG.triggerConfigUpdateListeners();
    }


    @SubscribeEvent
    public static void onTameableInteract(PlayerInteractEvent.EntityInteract event) {
        if (event.getTarget() instanceof TamableAnimal animal && animal.getType().is(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS)) {
            ItemStack stack = event.getItemStack();
            Player player = event.getEntity();
            InteractionResult result = null;
            if (stack.is(STItems.TRANSPONDER_COMPASS.get())) {
                result = stack.interactLivingEntity(player, animal, event.getHand());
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
                event.setCancellationResult(result);
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onModifyEntityAttributes(EntityAttributeModificationEvent event) {
        for (EntityType<? extends LivingEntity> type : event.getTypes()) {
            if (!event.has(type, STAttributes.GENERIC_BUOYANCY)) event.add(type, STAttributes.GENERIC_BUOYANCY);
            if (!event.has(type, STAttributes.GENERIC_SPRINT_SPEED)) event.add(type, STAttributes.GENERIC_SPRINT_SPEED);
            if (!event.has(type, STAttributes.GENERIC_HARDNESS_NEGATION)) event.add(type, STAttributes.GENERIC_HARDNESS_NEGATION);
            if (!event.has(type, STAttributes.GENERIC_HEALTH_NEGATION)) event.add(type, STAttributes.GENERIC_HEALTH_NEGATION);
        }
    }
}
