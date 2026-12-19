package net.hecco.subterrous.definition.entity.erythmite.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ErythmiteRenderer extends MobRenderer<Erythmite, HierarchicalModel<Erythmite>> {
    protected HierarchicalModel<Erythmite> normalModel;
    protected HierarchicalModel<Erythmite> babyModel;

    public ErythmiteRenderer(EntityRendererProvider.Context context) {
        super(context, new ErythmiteModel<>(context.bakeLayer(STModelLayers.ERYTHMITE)), 0.5F);
        this.normalModel = model;
        this.babyModel = new ErythmiteBabyModel<>(context.bakeLayer(STModelLayers.ERYTHMITE_BABY));
        this.addLayer(new ErythmiteTintLayer<>(this));
        this.addLayer(new AntennaeLayer(this));
    }

    @Override
    public void render(Erythmite entity, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (entity.isBaby()) {
            this.model = babyModel;
        } else {
            this.model = normalModel;
        }
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    protected float getShadowRadius(Erythmite entity) {
        float original = super.getShadowRadius(entity);
        return entity.isBaby() ? original * 0.83F : original;
    }

    @Override
    public ResourceLocation getTextureLocation(Erythmite erythmite) {
        return erythmite.isBaby() ? Subterrous.id("textures/entity/erythmite/erythmite_baby.png") : Subterrous.id("textures/entity/erythmite/erythmite.png");
    }

    @Override
    protected boolean isShaking(Erythmite entity) {
        return super.isShaking(entity) || entity.isEnervated();
    }

    @Override
    protected float getFlipDegrees(Erythmite livingEntity) {
        return 180f;
    }
}
