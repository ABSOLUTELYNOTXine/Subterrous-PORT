package net.hecco.subterrous.mixin.minecart;

import net.hecco.subterrous.definition.entity.dnt.minecart.AbstractDNTMinecart;
import net.hecco.subterrous.definition.util.STMinecartTypes;
import net.hecco.subterrous.registry.content.STEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractMinecart.class)
public class AbstractMinecartMixin {
    @Inject(method = "createMinecart", at = @At("HEAD"), cancellable = true)
    private static void subterrous$WHYDOTHEYUSETHEORDINALWTF(
            ServerLevel level,
            double x,
            double y, double z,
            AbstractMinecart.Type type,
            ItemStack stack,
            Player player,
            CallbackInfoReturnable<AbstractMinecart> cir
    ) {
        if (type == STMinecartTypes.DNT) {
            AbstractMinecart cart = AbstractDNTMinecart.tryCreateDNT(level, x, y, z);
            EntityType.createDefaultStackConfig(level, stack, player).accept(cart);
            cir.setReturnValue(cart);
        }
    }
}
