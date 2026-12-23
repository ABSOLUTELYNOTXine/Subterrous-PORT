package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.definition.block.AzaleaLiliesBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class AzaleaLilyItem extends BlockItem {
    public AzaleaLilyItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return InteractionResult.PASS;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        BlockPos hitPos = hit.getBlockPos();
        BlockState hitState = level.getBlockState(hitPos);

        if (hitState.is(Blocks.WATER) || AzaleaLiliesBlock.floorStates(hitState)) {
            BlockPos placementPos = hitState.is(Blocks.WATER) ? hitPos.above() : hitPos;
            InteractionResult result = super.useOn(new UseOnContext(player, hand, hit.withPosition(placementPos)));
            return new InteractionResultHolder<>(result, player.getItemInHand(hand));
        }

        if (hitState.is(this.getBlock())) {
            InteractionResult result = super.useOn(new UseOnContext(player, hand, hit.withPosition(hitPos)));
            return new InteractionResultHolder<>(result, player.getItemInHand(hand));
        }

        return super.use(level, player, hand);
    }
}
