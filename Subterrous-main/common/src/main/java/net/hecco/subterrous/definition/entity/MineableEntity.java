package net.hecco.subterrous.definition.entity;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public interface MineableEntity {

    float getHardness();

    BlockState getClosestBlockState();

    void onMined(ServerPlayer player, ItemStack stack);

    SoundEvent getMiningProgressSound();

    SoundEvent getMineSound();

    default boolean canBeMined(Player player, ItemStack stack) {
        return !player.isSpectator();
    }

    default float getMiningProgressIncrement(Player player) {
        float f = getHardness();
        if (f == -1.0F) {
            return 0.0F;
        } else {
            BlockState closestBlockState = getClosestBlockState();
            int i = player.hasCorrectToolForDrops(closestBlockState) ? 30 : 100;
            return player.getDestroySpeed(closestBlockState) / f / (float)i;
        }
    }
}
