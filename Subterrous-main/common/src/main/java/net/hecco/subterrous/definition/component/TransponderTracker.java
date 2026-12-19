package net.hecco.subterrous.definition.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.hecco.subterrous.definition.item.AnimalTransponderAccessor;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.misc.STComponents;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.IntSupplier;
import java.util.stream.Stream;

public record TransponderTracker(Optional<GlobalPos> target) {
    public static final Codec<TransponderTracker> CODEC = RecordCodecBuilder.create((p_337949_) -> p_337949_.group(GlobalPos.CODEC.optionalFieldOf("target").forGetter(TransponderTracker::target)).apply(p_337949_, TransponderTracker::new));
    public static final StreamCodec<ByteBuf, TransponderTracker> STREAM_CODEC;
    public static final IntSupplier TRANSPONDER_COMPASS_PET_RADIUS = () -> Services.CONFIG.getIntConfigValue("transponderCompassPetRadius");

    public TransponderTracker tameableTick(ServerLevel level, ItemStack stack, String id, LivingEntity owner) {
        if (owner != null) {
            List<Animal> entities = level.getEntitiesOfClass(Animal.class, new AABB(BlockPos.containing(owner.position())).inflate(TRANSPONDER_COMPASS_PET_RADIUS.getAsInt()), a -> a instanceof TamableAnimal || a instanceof AbstractHorse);
            for (Animal entity : entities) {
                if (entity.getType().is(STTags.EntityTags.TRANSPONDER_COMPASS_LINKABLE_PETS)) {
                    if (Objects.equals(((AnimalTransponderAccessor) entity).subterrous$getTransponderFrequency().get(STComponents.TRANSPONDER_FREQUENCY.get()), id)) {
                        stack.remove(STComponents.LINKED_COMPASS_INFO.get());
                        stack.set(STComponents.LINKED_ENTITY_INFO.get(), entity.getDisplayName());
                        stack.set(STComponents.LINKED_ENTITY.get(), entity.getStringUUID());
                        return new TransponderTracker(Optional.of(new GlobalPos(entity.level().dimension(), BlockPos.containing(entity.position()))));
                    }
                }
            }
            List<ItemEntity> items = level.getEntitiesOfClass(ItemEntity.class, new AABB(BlockPos.containing(owner.position())).inflate(16));
            for (ItemEntity itemEntity : items) {
                if (itemEntity.getItem().has(STComponents.TRANSPONDER_FREQUENCY.get()) && Objects.equals(itemEntity.getItem().get(STComponents.TRANSPONDER_FREQUENCY.get()), id)) {
                    stack.remove(STComponents.LINKED_COMPASS_INFO.get());
                    stack.remove(STComponents.LINKED_ENTITY_INFO.get());
                    stack.remove(STComponents.LINKED_ENTITY.get());
                    return new TransponderTracker(Optional.of(new GlobalPos(itemEntity.level().dimension(), BlockPos.containing(itemEntity.position()))));
                }
            }
        }
        stack.remove(STComponents.LINKED_COMPASS_INFO.get());
        stack.remove(STComponents.LINKED_ENTITY_INFO.get());
        stack.remove(STComponents.LINKED_ENTITY.get());
        return new TransponderTracker(Optional.empty());
    }

    public TransponderTracker tick(ServerLevel level, ItemStack stack, String id, LivingEntity owner) {
        for (ServerPlayer player : level.players()) {
            if (owner == null || owner != player) {
                Inventory inventory = player.getInventory();
                for (int i = 0; i < inventory.getContainerSize(); ++i) {
                    ItemStack invStack = inventory.getItem(i);
                    if (invStack.isEmpty()) continue;
                    if (id.equals(invStack.get(STComponents.TRANSPONDER_FREQUENCY.get()))) {
                        if (invStack.has(DataComponents.CUSTOM_NAME)) {
                            stack.remove(STComponents.LINKED_ENTITY_INFO.get());
                            stack.remove(STComponents.LINKED_ENTITY.get());
                            stack.set(STComponents.LINKED_COMPASS_INFO.get(), invStack.get(DataComponents.CUSTOM_NAME));
                        } else {
                            stack.remove(STComponents.LINKED_COMPASS_INFO.get());
                            stack.set(STComponents.LINKED_ENTITY_INFO.get(), player.getDisplayName());
                            stack.set(STComponents.LINKED_ENTITY.get(), player.getStringUUID());
                        }
                        return new TransponderTracker(Optional.of(new GlobalPos(player.level().dimension(), BlockPos.containing(player.position()))));
                    }
                }
            }
        }
        return tameableTick(level, stack, id, owner);
    }

    static {
        STREAM_CODEC = StreamCodec.composite(GlobalPos.STREAM_CODEC.apply(ByteBufCodecs::optional), TransponderTracker::target, TransponderTracker::new);
    }
}
