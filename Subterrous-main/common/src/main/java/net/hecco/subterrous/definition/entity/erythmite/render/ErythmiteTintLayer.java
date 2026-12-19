package net.hecco.subterrous.definition.entity.erythmite.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.util.FastColor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.item.DyeColor;

import java.time.LocalDate;
import java.time.Month;

public class ErythmiteTintLayer<T extends Erythmite, M extends HierarchicalModel<T>> extends RenderLayer<T, M> {

    public ErythmiteTintLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }
    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T erythmite, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        if (erythmite.isInvisible()) {
            Minecraft minecraft = Minecraft.getInstance();
            boolean flag = minecraft.shouldEntityAppearGlowing(erythmite);
            if (flag) {
                VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.outline(getTextureLocation(erythmite)));
                this.getParentModel().renderToBuffer(poseStack, vertexconsumer, packedLight, LivingEntityRenderer.getOverlayCoords(erythmite, 0.0F), -16777216);
            }
        } else {
            int tint = FastColor.ARGB32.lerp((Math.clamp(Mth.lerp(partialTicks, erythmite.oPowerLerp, erythmite.powerLerp), 200, 1400) - 200) / 1200, 7029824, 16718080);
            String entityName = erythmite.getName().getString();
            if (erythmite.hasCustomName()) {
                if (entityName.equalsIgnoreCase("jeb_")) {
                    int k = erythmite.tickCount / 25 + erythmite.getId();
                    int l = DyeColor.values().length;
                    int i1 = k % l;
                    int j1 = (k + 1) % l;
                    float f = ((float) (erythmite.tickCount % 25) + partialTicks) / 25.0F;
                    int k1 = Sheep.getColor(DyeColor.byId(i1));
                    int l1 = Sheep.getColor(DyeColor.byId(j1));
                    tint = FastColor.ARGB32.lerp(f, k1, l1);
                } else if (entityName.equalsIgnoreCase("thehecco")) {
                    tint = 0x4623cb;
                } else if (entityName.equalsIgnoreCase("yirmiri")) {
                    tint = 0xe3086d;
                } else if (entityName.equalsIgnoreCase("pancakes")) {
                    tint = 0x2b0000;
                } else if (entityName.equalsIgnoreCase("poopbug")) {
                    tint = 0x906e12;
                } else if (entityName.equalsIgnoreCase("dri")) {
                    tint = 0xffffff;
                }
                else if (entityName.equalsIgnoreCase("_artyrian")) {
                    tint = 0xa15d25;
                }
            } else if (LocalDate.now().getMonth() == Month.APRIL && LocalDate.now().getDayOfMonth() == 1) {
                int k = erythmite.tickCount / 25 + erythmite.getId();
                int l = DyeColor.values().length;
                int i1 = k % l;
                int j1 = (k + 1) % l;
                float f = ((float) (erythmite.tickCount % 25) + partialTicks) / 25.0F;
                int k1 = Sheep.getColor(DyeColor.byId(i1));
                int l1 = Sheep.getColor(DyeColor.byId(j1));
                tint = FastColor.ARGB32.lerp(f, k1, l1);
            }
            VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entityCutoutNoCull(getTextureLocation(erythmite)));
            this.getParentModel().renderToBuffer(poseStack, vertexconsumer, erythmite.hasCustomName() && entityName.equalsIgnoreCase("jeb_") ? 0xF000F0 : packedLight, LivingEntityRenderer.getOverlayCoords(erythmite, 0.0F), tint);
        }
    }
}