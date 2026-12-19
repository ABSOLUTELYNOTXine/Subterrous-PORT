package net.hecco.subterrous.definition.item;

//import net.hecco.subterrous.registry.content.STEffects;
//import net.hecco.subterrous.registry.content.STItems;
//import net.hecco.subterrous.registry.content.STSounds;
//import net.minecraft.ChatFormatting;
//import net.minecraft.client.CameraType;
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.player.LocalPlayer;
//import net.minecraft.network.chat.Component;
//import net.minecraft.sounds.SoundSource;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.effect.MobEffects;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EquipmentSlot;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.TooltipFlag;
//import net.minecraft.world.level.Level;
//
//import java.util.List;
//
//public class DealmakerItem extends AbstractSpectaclesItem {
//    public DealmakerItem(Properties properties) {
//        super(properties);
//    }
//
//    @Override
//    public Component getName(ItemStack stack) {
//        return Component.literal("§dDeal§emaker");
//    }
//
//    @Override
//    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
//        if (entity instanceof Player player && level.isClientSide()) {
//            if (player.getItemBySlot(EquipmentSlot.HEAD) == stack) {
//                if (level.getGameTime() % level.random.nextIntBetweenInclusive(15, 30) == 0) {
//                    player.level().playLocalSound(player, STSounds.SPAM.get(), SoundSource.NEUTRAL, 1.0f, 0.5f + level.random.nextFloat());
//                }
//            }
//            if (player.getItemBySlot(EquipmentSlot.HEAD).is(STItems.DEALMAKER.get())) {
//                if (!Minecraft.getInstance().options.smoothCamera) {
//                    Minecraft.getInstance().options.smoothCamera = true;
//                }
//            } else if (Minecraft.getInstance().options.smoothCamera) {
//                Minecraft.getInstance().options.smoothCamera = false;
//            }
//        }
//        if (entity instanceof Player player) {
//            if (player.getItemBySlot(EquipmentSlot.HEAD) == stack) {
//                player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 102, 0, true, false, false));
//            }
//        }
//        super.inventoryTick(stack, level, entity, slotId, isSelected);
//    }
//
//    @Override
//    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
//        tooltipComponents.add(Component.literal("Fashionable pink and yellow glasses.").withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
//        tooltipComponents.add(Component.literal("Does absolutely nothing, and...?").withStyle(ChatFormatting.GRAY).withStyle(ChatFormatting.ITALIC));
//        tooltipComponents.add(Component.literal("§kaaa§4[§nWARNING!]§r§f§kaaa §fthese <cool shades!> will make you a '§eBIG §d[[SHOT]]§f\" (talk to your doctor if you experience §e§lseizures, headaches, nausea, §f§ror §e§ldeath§f) NO §b[light-nerds]§f ALL-LOUD!"));
//        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
//    }
//
//    public static boolean canLookThrough(Entity entity) {
//        return entity instanceof LocalPlayer player &&
//                player.getInventory().getArmor(3).is(STItems.DEALMAKER.get()) &&
//                Minecraft.getInstance().options.getCameraType() == CameraType.FIRST_PERSON
//                ;
//    }
//}
