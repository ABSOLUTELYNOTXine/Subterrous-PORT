package net.hecco.subterrous.registry.content;

import net.hecco.subterrous.SubterrousForge;
import net.hecco.subterrous.definition.block.entity.renderer.LucentGlassRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = SubterrousForge.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT
)
public final class LucentGlassClientEvents {
    private LucentGlassClientEvents() {
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(STBlockEntities.LUCENT_GLASS.get(), LucentGlassRenderer::new);
    }
}
