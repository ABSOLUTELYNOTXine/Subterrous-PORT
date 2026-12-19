package net.hecco.subterrous.definition.block.entity;

import net.hecco.subterrous.definition.block.CitrineRoseBlock;
import net.hecco.subterrous.definition.trigger.UseCitrineRoseTrigger;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STBlockEntities;
import net.hecco.subterrous.registry.content.STParticles;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class CitrineRoseBlockEntity extends BlockEntity {
    private int cooldown = 0;

    public CitrineRoseBlockEntity(BlockPos pos, BlockState state) {
        super(STBlockEntities.CITRINE_ROSE.get(), pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, CitrineRoseBlockEntity blockEntity) {
        if (level.isClientSide) return;

        if (blockEntity.cooldown > 0) {
            blockEntity.cooldown--;
            return;
        }

        if (state.getValue(CitrineRoseBlock.CHARGES) <= 1) return;
        int radius = Services.CONFIG.getIntConfigValue("citrineRoseRadius");
        AABB targetRange = new AABB(pos).inflate(radius, 8, radius);

        List<LivingEntity> validTargets = level.getEntitiesOfClass(LivingEntity.class, targetRange, living -> living.getType().is(STTags.EntityTags.CITRINE_ROSE_BURNS)
                && level.clip(new ClipContext(Vec3.atCenterOf(pos), living.getEyePosition(),
                ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, living)).getType() == HitResult.Type.MISS
        );

        if (validTargets.isEmpty()) return;

        boolean hasValidTarget = false;
        for (LivingEntity living : validTargets) {
            if (!living.isOnFire() || living.getRemainingFireTicks() < 2) {
                hasValidTarget = true;
                break;
            }
        }

        if (!hasValidTarget) return;
        boolean setFire = false;

        for (LivingEntity living : validTargets) {
            if (!living.isOnFire() || living.getRemainingFireTicks() < 2) {
                living.hurt(new DamageSource(living.level().registryAccess()
                        .registryOrThrow(Registries.DAMAGE_TYPE)
                        .getHolderOrThrow(DamageTypes.ON_FIRE)), 8);
                living.setRemainingFireTicks(level.random.nextIntBetweenInclusive(100, 142));
                setFire = true;
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(STParticles.CITRINE_ROSE_BLOOM.get(), living.getX(), living.getEyePosition().y(), living.getZ(),
                            10, 0.4, 0.4, 0.4, 0.02);
                }
            }
        }

        if (setFire) {
            blockEntity.cooldown = 40;

            if (level.random.nextFloat() < Services.CONFIG.getIntConfigValue("citrineRoseChargeDepletionChance")/100f) {
                level.setBlock(pos, state.setValue(CitrineRoseBlock.CHARGES,
                        state.getValue(CitrineRoseBlock.CHARGES) - 1), 3);
            }

            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(STParticles.CITRINE_ROSE_BLOOM.get(), pos.getX() + 0.5, pos.getY() + 0.7, pos.getZ() + 0.5,
                        8, 0.2, 0.2, 0.2, 0.01);
                serverLevel.playSeededSound(null, pos.getX(), pos.getY(), pos.getZ(), STSounds.CITRINE_ROSE_IGNITE.get(), SoundSource.BLOCKS, 1.0f, 0.75f + level.random.nextFloat()/2, 0);
                serverLevel.gameEvent(null, GameEvent.BLOCK_ACTIVATE, pos);

                for (Player player : level.getEntitiesOfClass(Player.class, new AABB(pos).inflate(8))) {
                    STDataRegistries.CriteriaTriggers.USE_CITRINE_ROSE.get().trigger((ServerPlayer) player);
                }
            }
        }
    }
}