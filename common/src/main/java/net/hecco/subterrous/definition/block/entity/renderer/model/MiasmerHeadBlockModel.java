package net.hecco.subterrous.definition.block.entity.renderer.model;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class MiasmerHeadBlockModel {
    public static LayerDefinition  createEyesLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition eyes = partdefinition.addOrReplaceChild("eyes", CubeListBuilder.create().texOffs(2, 6).addBox(-6.0F, -10.0F, 8.001F, 12.0F, 2.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

        return LayerDefinition.create(meshdefinition, 16, 16);
    }
}
