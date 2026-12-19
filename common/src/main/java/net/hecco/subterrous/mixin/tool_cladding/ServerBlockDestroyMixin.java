package net.hecco.subterrous.mixin.tool_cladding;

import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(ServerLevel.class)
public abstract class ServerBlockDestroyMixin {
    @Shadow
    @Final
    private MinecraftServer server;

    @Inject(method = "destroyBlockProgress", at = @At("HEAD"))
    private void subterrous$claddingEffectParticles(int breakerId, BlockPos pos, int progress, CallbackInfo ci) {
        Optional<ServerPlayer> player = server.getPlayerList().getPlayers().stream().filter((i) -> i.getId() == breakerId).findFirst();
        if (player.isPresent() && player.get().getMainHandItem().has(STComponents.TOOL_CLADDING.get())) {
            ToolCladding cladding = player.get().getMainHandItem().get(STComponents.TOOL_CLADDING.get());
            if (cladding.material().effects().has(ToolCladdingEffectComponents.PARTICLE_EFFECT)) {
                player.get().serverLevel().sendParticles(cladding.material().effects().get(ToolCladdingEffectComponents.PARTICLE_EFFECT), pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, player.get().serverLevel().random.nextIntBetweenInclusive(1, 2), 0.3, 0.3, 0.3, 0.1);
            }
        }
    }
}
