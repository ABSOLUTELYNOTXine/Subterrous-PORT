package net.hecco.subterrous.definition.entity.miasmer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.Subterrous;
import net.hecco.subterrous.definition.entity.MineableEntityCrackLayer;
import net.hecco.subterrous.definition.entity.player.EntityMiningClient;
import net.hecco.subterrous.registry.misc.STModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class MiasmerRenderer extends MobRenderer<Miasmer, MiasmerModel<Miasmer>> {

    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer.png");
    public static final ResourceLocation TEXTURE_EASTEREGG = ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_amethyst.png");

    public MiasmerRenderer(EntityRendererProvider.Context context) {
        super(context, new MiasmerModel<>(context.bakeLayer(STModelLayers.MIASMER)), 0.5F);
        this.addLayer(new MiasmerEyesLayer<>(this, Miasmer::vibeCheck, MiasmerModel::getEyes));
        this.addLayer(new MineableEntityCrackLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(Miasmer entity) {
        int destroy = entity.getEntityData().get(Miasmer.DATA_MINING_PROGRESS);
//        int state = EntityMiningClient.getStage(entity);
//        if (state < 0) {
//            return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer.png");
//        }
//        if (state < 3) {
//            return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_destroy_1.png");
//        }
//        if (state < 6) {
//            return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_destroy_2.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_destroy_3.png");

//        switch (destroy) {
//            case 1 -> {
//                return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_destroy_1.png");
//            }
//            case 2 -> {
//                return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_destroy_2.png");
//            }
//            case 3 -> {
//                return ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "textures/entity/miasmer/miasmer_destroy_3.png");
//            }
//        }
        return (entity.isShiny()) ? TEXTURE_EASTEREGG : TEXTURE;
    }

    @Override
    protected float getFlipDegrees(Miasmer livingEntity) {
        return 0;
    }

    @Override
    protected void setupRotations(Miasmer entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        yBodyRot += (float)(Math.sin(entity.tickCount * 3)) * Math.max(0, EntityMiningClient.getStage(entity) * 0.2f);
        super.setupRotations(entity, poseStack, bob, yBodyRot, partialTick, scale);
        if (entity.deathTime > 0) {
            poseStack.scale(0, 0, 0);
            shadowRadius = 0.0F;
        }
    }

    @Override
    protected boolean isShaking(Miasmer entity) {
        return super.isShaking(entity);
    }
}
