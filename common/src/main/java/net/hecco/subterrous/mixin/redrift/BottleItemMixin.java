package net.hecco.subterrous.mixin.redrift;

import net.hecco.subterrous.definition.entity.large_area_effect.LargeAreaEffectCloud;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.registry.content.STItems;
import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BottleItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(BottleItem.class)
public abstract class BottleItemMixin {
    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void subterrous$use(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
        ItemStack stack = player.getItemInHand(hand);
        List<LargeAreaEffectCloud> clouds = level.getEntitiesOfClass(LargeAreaEffectCloud.class,
                player.getBoundingBox().inflate(2.0D), cloud -> cloud != null && cloud.isAlive() && cloud.getOwner() instanceof Miasmer);

        if (!clouds.isEmpty()) {
            LargeAreaEffectCloud cloud = clouds.get(0);
            cloud.setRadius(cloud.getRadius() - 0.5F);

            level.playSound(null, player.getX(), player.getY(), player.getZ(), STSounds.BOTTLE_FILL_REDRIFT.get(), SoundSource.NEUTRAL, 1.0F, 1.0F);
            level.gameEvent(player, GameEvent.FLUID_PICKUP, player.position());

            if (player instanceof ServerPlayer serverplayer) {
                CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY.trigger(serverplayer, stack, cloud);
            }
            ItemStack result = stack.copy();
            result.shrink(1);

            if (result.isEmpty()) {
                result = STItems.REDRIFT_BOTTLE.get().getDefaultInstance();
            } else {
                if (!player.getInventory().add(STItems.REDRIFT_BOTTLE.get().getDefaultInstance())) {
                    player.drop(STItems.REDRIFT_BOTTLE.get().getDefaultInstance(), false);
                }
            }
            cir.setReturnValue(InteractionResultHolder.sidedSuccess(result, level.isClientSide()));
        }
    }
}
