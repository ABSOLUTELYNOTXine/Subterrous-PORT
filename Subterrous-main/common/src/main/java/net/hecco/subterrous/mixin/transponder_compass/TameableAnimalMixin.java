package net.hecco.subterrous.mixin.transponder_compass;

import net.hecco.subterrous.definition.item.AnimalTransponderAccessor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TamableAnimal.class)
public abstract class TameableAnimalMixin extends Animal implements AnimalTransponderAccessor {
    @Unique
    private static final EntityDataAccessor<ItemStack> subterrous$TAGGED_TRANSPONDER = SynchedEntityData.defineId(TamableAnimal.class, EntityDataSerializers.ITEM_STACK);

    protected TameableAnimalMixin(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void subterrous$defineSyncedData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(subterrous$TAGGED_TRANSPONDER, ItemStack.EMPTY);
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$addAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        TamableAnimal entity = ((TamableAnimal) (Object) this);
        if (!entity.getEntityData().get(subterrous$TAGGED_TRANSPONDER).isEmpty()) {
            compound.put("TransponderCompass", entity.getEntityData().get(subterrous$TAGGED_TRANSPONDER).save(entity.registryAccess()));
        }
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void subterrous$readAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        TamableAnimal entity = ((TamableAnimal) (Object) this);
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
        TamableAnimal entity = ((TamableAnimal) (Object) this);
        return entity.getEntityData().get(subterrous$TAGGED_TRANSPONDER);
    }

    @Override
    public void subterrous$setTransponderFrequency(ItemStack id) {
        TamableAnimal entity = ((TamableAnimal) (Object) this);
        entity.getEntityData().set(subterrous$TAGGED_TRANSPONDER, id);
    }

    @Inject(method = "die", at = @At("HEAD"))
    private void subterrous$dropTransponderOnDeath(DamageSource cause, CallbackInfo ci) {
        if (!subterrous$getTransponderFrequency().isEmpty()) this.spawnAtLocation(subterrous$getTransponderFrequency());
    }
}
