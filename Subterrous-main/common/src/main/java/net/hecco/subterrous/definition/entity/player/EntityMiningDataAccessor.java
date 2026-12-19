package net.hecco.subterrous.definition.entity.player;

import net.minecraft.server.level.ServerPlayer;

public interface EntityMiningDataAccessor {
    EntityMiningData subterrous$getEntityMiningData();

    static EntityMiningData getDataOf(ServerPlayer player) {
        return ((EntityMiningDataAccessor) player).subterrous$getEntityMiningData();
    }
}
