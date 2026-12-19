package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.definition.entity.player.EntityMiningData;
import net.hecco.subterrous.definition.entity.player.EntityMiningDataAccessor;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin implements EntityMiningDataAccessor {
    @Unique
    private final EntityMiningData subterrous$entityMiningData = new EntityMiningData();

    @Inject(method = "tick", at = @At("TAIL"))
    private void setSubterrous$entityMiningData(CallbackInfo ci) {
        subterrous$entityMiningData.tick(((ServerPlayer) (Object)this));
    }

    @Override
    public EntityMiningData subterrous$getEntityMiningData() {
        return subterrous$entityMiningData;
    }
}
