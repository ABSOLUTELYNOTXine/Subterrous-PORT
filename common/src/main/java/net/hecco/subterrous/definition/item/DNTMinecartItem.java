package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.definition.compat.util.ReflectionUtils;
import net.hecco.subterrous.definition.util.STMinecartTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MinecartItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.level.gameevent.GameEvent;

public class DNTMinecartItem extends MinecartItem {
    public DNTMinecartItem(Properties properties) {
        super(STMinecartTypes.DNT, properties);
    }

    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos blockpos = context.getClickedPos();
        BlockState blockstate = level.getBlockState(blockpos);
        if (!blockstate.is(BlockTags.RAILS)) {
            return InteractionResult.FAIL;
        } else {
            ItemStack itemstack = context.getItemInHand();
            if (level instanceof ServerLevel serverlevel) {
                RailShape railshape = blockstate.getBlock() instanceof BaseRailBlock ? blockstate.getValue(((BaseRailBlock)blockstate.getBlock()).getShapeProperty()) : RailShape.NORTH_SOUTH;
                double d0 = 0.0F;
                if (railshape.isAscending()) {
                    d0 = 0.5F;
                }

                double x = (double) blockpos.getX() + (double) 0.5F;
                double y = (double) blockpos.getY() + (double) 0.0625F + d0;
                double z = (double) blockpos.getZ() + (double) 0.5F;
                Player player = context.getPlayer();
                try {
                    AbstractMinecart abstractminecart = ReflectionUtils.createReflection("net.hecco.subterrous.entity.DNTMinecart", new Class<?>[]{Level.class, double.class, double.class, double.class}, level, x, y, z);
                    EntityType.createDefaultStackConfig(serverlevel, itemstack, player).accept(abstractminecart);
                    serverlevel.addFreshEntity(abstractminecart);
                    serverlevel.gameEvent(GameEvent.ENTITY_PLACE, blockpos, GameEvent.Context.of(player, serverlevel.getBlockState(blockpos.below())));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }

            itemstack.shrink(1);
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
    }
}
