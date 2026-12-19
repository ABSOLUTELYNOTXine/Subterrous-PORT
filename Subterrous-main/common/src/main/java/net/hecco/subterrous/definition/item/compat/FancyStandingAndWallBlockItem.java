package net.hecco.subterrous.definition.item.compat;

import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.level.block.Block;

public class FancyStandingAndWallBlockItem extends StandingAndWallBlockItem {
    public FancyStandingAndWallBlockItem(Block block, Block wallBlock, Properties properties, Direction attachmentDirection) {
        super(block, wallBlock, properties, attachmentDirection);
    }

    @Override
    public Component getName(ItemStack stack) {
        return super.getName(stack).copy().withColor(0x2BFF75);
    }
}
