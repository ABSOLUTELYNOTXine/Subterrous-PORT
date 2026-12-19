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

public class AzaleaLilyItem extends BlockItem {
    public AzaleaLilyItem(Block block, Properties settings) {
        super(block, settings);
    }

    public InteractionResult useOn(UseOnContext context) {
        return InteractionResult.PASS;
    }

    public InteractionResultHolder<ItemStack> use(Level world, Player user, InteractionHand hand) {
        BlockHitResult blockHitResult = getPlayerPOVHitResult(world, user, ClipContext.Fluid.SOURCE_ONLY);
        BlockPos blockPos = blockHitResult.getBlockPos();
        BlockState blockState = world.getBlockState(blockPos);
        if (blockState.getBlock() == Blocks.WATER || AzaleaLiliesBlock.floorStates(blockState)) {
            BlockPos placePos = blockState.getBlock() == Blocks.WATER ? blockPos.above() : blockPos;
            BlockHitResult blockHitResult2 = blockHitResult.withPosition(placePos);
            InteractionResult actionResult = super.useOn(new UseOnContext(user, hand, blockHitResult2));
            return new InteractionResultHolder<>(actionResult, user.getItemInHand(hand));
        } else if (blockState.is(this.getBlock())) {
            InteractionResult actionResult = super.useOn(new UseOnContext(user, hand, blockHitResult.withPosition(blockState.getBlock() == Blocks.WATER ? blockPos.above() : blockPos)));
            return new InteractionResultHolder<>(actionResult, user.getItemInHand(hand));
        }
        return super.use(world, user, hand);
    }
}
