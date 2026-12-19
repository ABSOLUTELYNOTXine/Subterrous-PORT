package net.hecco.subterrous.definition.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.hecco.subterrous.definition.data.cladding_material.CladdingMaterial;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public class ToolCladding implements TooltipProvider {
    public static final Codec<ToolCladding> CODEC = RecordCodecBuilder.create(
            (p_337943_) ->
                    p_337943_.group(
                            CladdingMaterial.CODEC.fieldOf("material").forGetter(ToolCladding::material),
                            Codec.BOOL.optionalFieldOf("show_in_tooltip", true).forGetter((p_330108_) -> p_330108_.showInTooltip)
                    ).apply(p_337943_, ToolCladding::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ToolCladding> STREAM_CODEC =
            StreamCodec.composite(
                    CladdingMaterial.STREAM_CODEC, ToolCladding::material,
                    ByteBufCodecs.BOOL, ToolCladding::showInTooltip,
                    ToolCladding::new
            );
    private static final Component UPGRADE_TITLE = Component.translatable(Util.makeDescriptionId("item", ResourceLocation.withDefaultNamespace("smithing_template.upgrade"))).withStyle(ChatFormatting.GRAY);
    private final CladdingMaterial material;
    private final boolean showInTooltip;

    public ToolCladding(CladdingMaterial material, boolean showInTooltip) {
        this.material = material;
        this.showInTooltip = showInTooltip;
    }

    public ToolCladding(CladdingMaterial material) {
        this(material, true);
    }

    public CladdingMaterial material() {
        return this.material;
    }

    public boolean showInTooltip() {
        return true;
    }

    public boolean equals(Object other) {
        boolean var10000;
        if (other instanceof ToolCladding toolCladding) {
            var10000 = this.showInTooltip == toolCladding.showInTooltip && this.material.equals(toolCladding.material);
        } else {
            var10000 = false;
        }

        return var10000;
    }

    public int hashCode() {
        int i = this.material.hashCode();
        return 31 * i + (this.showInTooltip ? 1 : 0);
    }

    public void addToTooltip(Item.TooltipContext context, Consumer<Component> tooltipAdder, TooltipFlag tooltipFlag) {
        if (this.showInTooltip) {
            tooltipAdder.accept(UPGRADE_TITLE);
            tooltipAdder.accept(CommonComponents.space().append(this.material.description()));
        }
    }

    public ToolCladding withTooltip(boolean showInTooltip) {
        return new ToolCladding(this.material, showInTooltip);
    }
}
