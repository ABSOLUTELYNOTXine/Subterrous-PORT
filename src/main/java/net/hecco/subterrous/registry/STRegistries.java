package net.hecco.subterrous.registry;

import net.hecco.subterrous.SubterrousForge;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Arrays;
import java.util.Set;
import java.util.function.Supplier;

public final class STRegistries {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SubterrousForge.MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SubterrousForge.MOD_ID);
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, SubterrousForge.MOD_ID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, SubterrousForge.MOD_ID);
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, SubterrousForge.MOD_ID);
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, SubterrousForge.MOD_ID);
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, SubterrousForge.MOD_ID);
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, SubterrousForge.MOD_ID);
    public static final DeferredRegister<PoiType> POI_TYPES =
            DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE, SubterrousForge.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SubterrousForge.MOD_ID);

    private STRegistries() {
    }

    public static void registerAll(IEventBus modBus) {
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        ENTITY_TYPES.register(modBus);
        BLOCK_ENTITY_TYPES.register(modBus);
        SOUND_EVENTS.register(modBus);
        PARTICLE_TYPES.register(modBus);
        MOB_EFFECTS.register(modBus);
        RECIPE_SERIALIZERS.register(modBus);
        POI_TYPES.register(modBus);
        CREATIVE_TABS.register(modBus);
    }

    public static <T extends Block> RegistryObject<T> registerBlock(String id, Supplier<T> block) {
        RegistryObject<T> registered = BLOCKS.register(id, block);
        ITEMS.register(id, () -> new BlockItem(registered.get(), new Item.Properties()));
        return registered;
    }

    public static <T extends Block> RegistryObject<T> registerBlock(
            String id,
            Supplier<T> block,
            Item.Properties itemProperties
    ) {
        RegistryObject<T> registered = BLOCKS.register(id, block);
        ITEMS.register(id, () -> new BlockItem(registered.get(), itemProperties));
        return registered;
    }

    public static <T extends Block> RegistryObject<T> registerBlockNoItem(String id, Supplier<T> block) {
        return BLOCKS.register(id, block);
    }

    public static <T extends Item> RegistryObject<T> registerItem(String id, Supplier<T> item) {
        return ITEMS.register(id, item);
    }

    public static RegistryObject<SoundEvent> registerSound(String id) {
        return SOUND_EVENTS.register(id, () -> SoundEvent.createVariableRangeEvent(
                new net.minecraft.resources.ResourceLocation(SubterrousForge.MOD_ID, id)
        ));
    }

    @SuppressWarnings("unchecked")
    public static RegistryObject<SimpleParticleType> registerSimpleParticle(String id) {
        return (RegistryObject<SimpleParticleType>) (RegistryObject<?>) PARTICLE_TYPES.register(
                id,
                () -> new SimpleParticleType(false)
        );
    }

    @SuppressWarnings("unchecked")
    public static <T extends EntityType<?>> RegistryObject<T> registerEntityType(String id, Supplier<T> type) {
        return (RegistryObject<T>) (RegistryObject<?>) ENTITY_TYPES.register(id, type);
    }

    @SuppressWarnings("unchecked")
    public static <T extends BlockEntity> RegistryObject<BlockEntityType<T>> registerBlockEntityType(
            String id,
            BlockEntityType.BlockEntitySupplier<T> factory,
            Supplier<? extends Block>... validBlocks
    ) {
        return (RegistryObject<BlockEntityType<T>>) (RegistryObject<?>) BLOCK_ENTITY_TYPES.register(
                id,
                () -> {
                    Block[] blocks = Arrays.stream(validBlocks).map(Supplier::get).toArray(Block[]::new);
                    return BlockEntityType.Builder.of(factory, blocks).build(null);
                }
        );
    }

    public static RegistryObject<PoiType> registerPoiType(
            String id,
            Set<net.minecraft.world.level.block.state.BlockState> states,
            int maxTickets,
            int validRange
    ) {
        return POI_TYPES.register(id, () -> new PoiType(states, maxTickets, validRange));
    }
}
