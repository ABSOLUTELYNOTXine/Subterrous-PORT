package net.hecco.subterrous.registry.misc;

import net.hecco.subterrous.Subterrous;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class STModelLayers {
    public static final ModelLayerLocation MIASMER_HEAD = new ModelLayerLocation(Subterrous.id("miasmer_head"), "main");
    public static final ModelLayerLocation LEDGER = new ModelLayerLocation(Subterrous.id("ledger"), "main");

    public static final ModelLayerLocation ERYTHMITE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "erythmite"), "main");
    public static final ModelLayerLocation ERYTHMITE_BABY = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "erythmite_baby"), "main");
    public static final ModelLayerLocation ERYTHMITE_ANTENNAE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "erythmite_antennae"), "main");
    public static final ModelLayerLocation MIASMER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "miasmer"), "main");
    public static final ModelLayerLocation SPARKSLIME = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "sparkslime"), "main");
    public static final ModelLayerLocation SPARKSLIME_OUTER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "sparkslime_outer"), "main");
    public static final ModelLayerLocation CITRINE_GOLEM = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "citrine_golem"), "main");
    public static final ModelLayerLocation DNT_MINECART = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Subterrous.MOD_ID, "dnt_minecart"), "main");
}
