package net.hecco.subterrous.definition.entity.player;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.entity.MineableEntity;
import net.hecco.subterrous.definition.networking.s2c.EntityMiningStatePayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Optional;

public class EntityMiningData {
    private Optional<Integer> destroyEntityId = Optional.empty();
    private ItemStack miningTool = ItemStack.EMPTY;
    private float progress;
    private int ticks = -1;
    private int destroyState = -1;

    public void start(ServerPlayer player, int id) {
        cancel(player);
        Entity entity = player.level().getEntity(id);
        if (entity instanceof MineableEntity mineableEntity && isValidTarget(player, entity, mineableEntity)) {
            destroyEntityId = Optional.of(id);
            miningTool = player.getMainHandItem().copy();
            progress = 0;
            ticks = 0;
            destroyState = -1;
        }
    }

    public void tick(ServerPlayer player) {
        destroyEntityId.ifPresent(id -> {
            Level level = player.level();
            Entity entity = level.getEntity(id);
            if (entity instanceof MineableEntity mineableEntity && isValidTarget(player, entity, mineableEntity) && ItemStack.isSameItemSameComponents(miningTool, player.getMainHandItem()) && isTargeting(player, entity)) {
                progress += mineableEntity.getMiningProgressIncrement(player);
                if (ticks++ % 4 == 0) {
                    player.level().playSound(null, entity.blockPosition(), mineableEntity.getMiningProgressSound(), SoundSource.BLOCKS, 0.25f, 0.5f);
                }
                int newState = (int) (progress * 10);
                if (newState != destroyState) {
                    destroyState = newState;
                    NLServices.NETWORK.sendToPlayersTrackingChunk(player.serverLevel(), entity.blockPosition(), new EntityMiningStatePayload(player.getId(), entity.getId(), destroyState));
                }
                if (progress >= 1) {
                    mine(player, entity, mineableEntity);
                }
            } else {
                cancel(player);
            }
        });
    }

    public void cancel(ServerPlayer player) {
        destroyEntityId.ifPresent(id -> {
            Level level = player.level();
            Entity entity = level.getEntity(id);
            if (entity != null) {
                NLServices.NETWORK.sendToPlayersTrackingChunk(player.serverLevel(), entity.blockPosition(), new EntityMiningStatePayload(player.getId(), entity.getId(), -1));
            }
            reset();
        });
    }

    private void reset() {
        destroyEntityId = Optional.empty();
        miningTool = ItemStack.EMPTY;
        progress = 0;
        destroyState = -1;
    }

    private void mine(ServerPlayer player, Entity entity, MineableEntity mineableEntity) {
        reset();
        NLServices.NETWORK.sendToPlayersTrackingChunk(player.serverLevel(), entity.blockPosition(), new EntityMiningStatePayload(player.getId(), entity.getId(), destroyState));
        mineableEntity.onMined(player, player.getMainHandItem());
        player.getMainHandItem().hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
    }

    private boolean isValidTarget(ServerPlayer player, Entity entity, MineableEntity mineableEntity) {
        return player.isAlive() && entity.isAlive() && !player.isSpectator() && mineableEntity.getHardness() >= 0 && mineableEntity.canBeMined(player, player.getMainHandItem()) && player.canInteractWithEntity(entity, 1.0f);
    }

    private boolean isTargeting(ServerPlayer player, Entity entity) {
        return true;
    }
}
