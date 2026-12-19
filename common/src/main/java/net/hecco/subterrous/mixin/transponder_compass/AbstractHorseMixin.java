package net.hecco.subterrous.mixin.transponder_compass;

import net.hecco.subterrous.definition.item.AnimalTransponderAccessor;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;
import java.util.UUID;

@Mixin(AbstractHorse.class)
public abstract class AbstractHorseMixin extends Animal implements AnimalTransponderAccessor {
    @Shadow @Nullable
    public abstract UUID getOwnerUUID();

    @Unique
    private static final EntityDataAccessor<String> subterrous$TRANSPONDER_LINK_FREQUENCY = SynchedEntityData.defineId(AbstractHorse.class, EntityDataSerializers.STRING);
    @Unique
    private static final EntityDataAccessor<ItemStack> subterrous$TAGGED_TRANSPONDER = SynchedEntityData.defineId(AbstractHorse.class, EntityDataSerializers.ITEM_STACK);

    protected AbstractHorseMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void subterrous$defineSyncedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(subterrous$TRANSPONDER_LINK_FREQUENCY, "");
        builder.define(subterrous$TAGGED_TRANSPONDER, ItemStack.EMPTY);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$addAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        AbstractHorse entity = ((AbstractHorse) (Object) this);
        if (!Objects.equals(entity.getEntityData().get(subterrous$TRANSPONDER_LINK_FREQUENCY), "")) {
            compound.putString("TransponderCompassFrequency", entity.getEntityData().get(subterrous$TRANSPONDER_LINK_FREQUENCY));
        }
        if (!entity.getEntityData().get(subterrous$TAGGED_TRANSPONDER).isEmpty()) {
            compound.put("TransponderCompass", entity.getEntityData().get(subterrous$TAGGED_TRANSPONDER).save(entity.registryAccess()));
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$readAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        AbstractHorse entity = ((AbstractHorse) (Object) this);
        if (compound.contains("TransponderCompassFrequency")) {
            entity.getEntityData().set(subterrous$TRANSPONDER_LINK_FREQUENCY, compound.getString("TransponderCompassFrequency"));
        } else {
            entity.getEntityData().set(subterrous$TRANSPONDER_LINK_FREQUENCY, compound.getString(""));
        }
        ItemStack itemstack;
        if (compound.contains("TransponderCompass", 10)) {
            CompoundTag compoundtag = compound.getCompound("TransponderCompass");
            itemstack = ItemStack.parse(entity.registryAccess(), compoundtag).orElse(ItemStack.EMPTY);
        } else {
            itemstack = ItemStack.EMPTY;
        }
        entity.getEntityData().set(subterrous$TAGGED_TRANSPONDER, itemstack);
    }

    @Override
    public ItemStack subterrous$getTransponderFrequency() {
        AbstractHorse entity = ((AbstractHorse) (Object) this);
        return entity.getEntityData().get(subterrous$TAGGED_TRANSPONDER);
    }

    @Override
    public void subterrous$setTransponderFrequency(ItemStack id) {
        AbstractHorse entity = ((AbstractHorse) (Object) this);
        entity.getEntityData().set(subterrous$TAGGED_TRANSPONDER, id);
    }


    @Inject(method = "mobInteract", at = @At("HEAD"), cancellable = true)
    private void subterrous$cancelCompassInteraction(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(STItems.TRANSPONDER_COMPASS.get())) {
            cir.setReturnValue(super.mobInteract(player, hand));
            cir.cancel();
        } else if (stack.isEmpty() && !this.subterrous$getTransponderFrequency().isEmpty() && Objects.equals(this.getOwnerUUID(), player.getUUID()) && player.isCrouching()) {
            this.playSound(STSounds.TRANSPONDER_COMPASS_UNEQUIP.get());
            this.gameEvent(GameEvent.ENTITY_INTERACT);
            this.spawnAtLocation(this.subterrous$getTransponderFrequency().copy());
            this.subterrous$setTransponderFrequency(ItemStack.EMPTY);
            cir.setReturnValue(InteractionResult.SUCCESS);
            cir.cancel();
        }
    }
}
