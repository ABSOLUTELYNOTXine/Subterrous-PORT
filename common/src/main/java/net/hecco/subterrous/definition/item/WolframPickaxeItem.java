package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.definition.trigger.NegateHardnessTrigger;
import net.hecco.subterrous.registry.misc.STBlockItemRegistries;
import net.hecco.subterrous.registry.misc.STDataRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class WolframPickaxeItem extends PickaxeItem {
    public WolframPickaxeItem(Tier material, Properties settings) {
        super(material, settings);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag type) {
        super.appendHoverText(stack, context, tooltip, type);
    }

    @Override
    public boolean mineBlock(ItemStack stack, Level level, BlockState state, BlockPos pos, LivingEntity miningEntity) {
        boolean i = super.mineBlock(stack, level, state, pos, miningEntity);
        if (i && !level.isClientSide() && miningEntity instanceof ServerPlayer player) {
            STDataRegistries.CriteriaTriggers.NEGATES_HARDNESS.get().trigger(player, state);
        }
        return i;
    }
}

