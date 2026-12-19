package net.hecco.subterrous.definition.entity.sparkgel_arrow;

import net.hecco.subterrous.Subterrous;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class SparkgelArrowRenderer extends ArrowRenderer<SparkgelArrow> {
    public static final ResourceLocation TEXTURE = Subterrous.id("textures/entity/sparkgel_arrow.png");

    public SparkgelArrowRenderer(EntityRendererProvider.Context ctx) {
        super(ctx);
    }

    @Override
    public ResourceLocation getTextureLocation(SparkgelArrow sparkgelArrow) {
        return TEXTURE;
    }
}
