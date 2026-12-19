package net.hecco.subterrous.definition.entity.player;

import net.hecco.nexuslib.platform.NLServices;
import net.hecco.subterrous.definition.entity.MineableEntity;
import net.hecco.subterrous.definition.networking.c2s.StartMiningEntityPayload;
import net.hecco.subterrous.definition.networking.c2s.StopMiningEntityPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class EntityMiningClient {
    private static Optional<Integer> destroyEntityId = Optional.empty();
    private static int ticks = -1;
    public static int state = -1;
    public static Map<Integer, DestroyInstance> otherPlayerDestroyStates = new HashMap<>();

    public static boolean progressDestroy(Minecraft minecraft) {
//        Subterrous.LOGGER.info("client: entity id " + destroyEntityId + " ticks " + ticks + " state " + state);
        Entity entity = minecraft.hitResult instanceof EntityHitResult hitResult && hitResult.getEntity() instanceof MineableEntity mineableEntity && mineableEntity.canBeMined(minecraft.player, minecraft.player.getMainHandItem()) ? hitResult.getEntity() : null;
        if (minecraft.player != null && minecraft.options.keyAttack.isDown() && minecraft.screen == null && minecraft.mouseHandler.isMouseGrabbed() && entity != null) {
            if (destroyEntityId.isEmpty() || !destroyEntityId.get().equals(entity.getId()))  {
                    cancel();
                    destroyEntityId = Optional.of(entity.getId());
                    ticks = 0;
                    NLServices.NETWORK.sendToServer(new StartMiningEntityPayload(entity.getId()));
                }
            if (ticks++ % 4 == 0) {
                minecraft.player.swing(InteractionHand.MAIN_HAND);
                Vec3 location = minecraft.hitResult.getLocation();
                for (int i = 0; i < 5; i++) {
                    minecraft.level.addParticle(new BlockParticleOption(ParticleTypes.BLOCK, ((MineableEntity)entity).getClosestBlockState()), location.x, location.y, location.z, 0, 0, 0);
                }
            }
            return true;
        }
        cancel();
        return false;
    }

    private static void cancel() {
        if (destroyEntityId.isPresent()) {
            NLServices.NETWORK.sendToServer(new StopMiningEntityPayload());
            reset();
        }
    }

    public static void reset() {
        destroyEntityId = Optional.empty();
        state = -1;
        ticks = -1;
    }

    public static int getStage(Entity entity) {
        int i = -1;
        if (destroyEntityId.isPresent() && destroyEntityId.get() == entity.getId()) {
            i = state;
        }
        for (DestroyInstance instance : otherPlayerDestroyStates.values()) {
            if (instance.state > i) i = instance.state;
        }
        return i;
    }

    public static boolean isMining(int i) {
        return destroyEntityId.isPresent() && destroyEntityId.get() == i;
    }

    public record DestroyInstance(int entityId, int state, long lastUpdated) {

    }
}
