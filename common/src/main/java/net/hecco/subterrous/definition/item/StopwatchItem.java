package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.definition.config.enums.StopwatchDisplayMode;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.content.STSounds;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.List;
import java.util.Optional;

public class StopwatchItem extends Item {
    public StopwatchItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (!level.isClientSide()) {
            Optional<Long> startTime = Optional.ofNullable(stack.get(STComponents.START_TIME.get()));
            Optional<Long> finishTime = Optional.ofNullable(stack.get(STComponents.FINISH_TIME.get()));
            long gameTime = level.getGameTime();
            if (startTime.isPresent()) {
                if (finishTime.isPresent()) {
                    stack.remove(STComponents.START_TIME.get());
                    stack.remove(STComponents.FINISH_TIME.get());
                    level.playSound(null, player, STSounds.STOPWATCH_RESET.get(), SoundSource.PLAYERS,  1.0f, 1.0f);
                    player.gameEvent(GameEvent.EAT);
                } else {
                    stack.set(STComponents.FINISH_TIME.get(), gameTime);
                    level.playSound(null, player, STSounds.STOPWATCH_STOP.get(), SoundSource.PLAYERS,  1.0f, 1.0f);
                    player.gameEvent(GameEvent.EAT);
                }
            } else {
                stack.remove(STComponents.FINISH_TIME.get());
                stack.set(STComponents.START_TIME.get(), gameTime);
                level.playSound(null, player, STSounds.STOPWATCH_START.get(), SoundSource.PLAYERS,  1.0f, 1.0f);
                player.gameEvent(GameEvent.EAT);
            }
        }
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        long gameTime = level.getGameTime();
        Optional<Long> startTime = Optional.ofNullable(stack.get(STComponents.START_TIME.get()));
        Optional<Long> finishTime = Optional.ofNullable(stack.get(STComponents.FINISH_TIME.get()));
        if (startTime.isPresent() && finishTime.isEmpty()) {
            if ((gameTime-startTime.get()) % 20 == 3) {
                level.playSound(null, entity, STSounds.STOPWATCH_TICK.get(), SoundSource.AMBIENT, 1.0f, 1.0f);
                level.gameEvent(entity, GameEvent.EAT, entity.position());
            }
        }
        super.inventoryTick(stack, level, entity, slotId, isSelected);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        Optional<Long> startTime = Optional.ofNullable(stack.get(STComponents.START_TIME.get()));
        Optional<Long> finishTime = Optional.ofNullable(stack.get(STComponents.FINISH_TIME.get()));
        if (startTime.isPresent()) {
            if (finishTime.isPresent()) {
                if (Services.CONFIG.getEnumConfigValue("stopwatchTimeDisplayMode") == StopwatchDisplayMode.SECONDS) {
                    tooltipComponents.add(Component.translatable("tooltip.subterrous.stopwatch.seconds", String.valueOf((finishTime.get() - startTime.get())/20f)).withStyle(ChatFormatting.GRAY));
                } else {
                    tooltipComponents.add(Component.translatable("tooltip.subterrous.stopwatch.ticks", String.valueOf(finishTime.get() - startTime.get())).withStyle(ChatFormatting.GRAY));
                }
            } else {
                tooltipComponents.add(Component.translatable("tooltip.subterrous.stopwatch.ticking").withStyle(ChatFormatting.GRAY));

            }
        }
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}
