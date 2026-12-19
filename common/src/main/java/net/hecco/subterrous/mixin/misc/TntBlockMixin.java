package net.hecco.subterrous.mixin.misc;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.hecco.subterrous.definition.entity.sparkgel_arrow.SparkgelArrow;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TntBlock.class)
public class TntBlockMixin {
    @WrapOperation(method = "onProjectileHit", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/projectile/Projectile;isOnFire()Z"))
    private boolean subterrous$sparkgelIgniteTnt(Projectile instance, Operation<Boolean> original, @Local(argsOnly = true)Level level, @Local(argsOnly = true) BlockHitResult hit) {
        if (instance instanceof SparkgelArrow) {
            BlockPos pos = hit.getBlockPos();
            Entity entity = instance.getOwner();
            if (!level.isClientSide) {
                PrimedTnt primedtnt = new PrimedTnt(level, (double)pos.getX() + 0.5D, pos.getY(), (double)pos.getZ() + 0.5D, entity instanceof LivingEntity ? (LivingEntity)entity : null);
                level.addFreshEntity(primedtnt);
                primedtnt.setFuse(10);
                level.playSound(null, primedtnt.getX(), primedtnt.getY(), primedtnt.getZ(), SoundEvents.TNT_PRIMED, SoundSource.BLOCKS, 1.0F, 1.0F);
                level.gameEvent(entity, GameEvent.PRIME_FUSE, pos);
            }
            level.removeBlock(pos, false);
            return false;
        }
        return original.call(instance);
    }
}
