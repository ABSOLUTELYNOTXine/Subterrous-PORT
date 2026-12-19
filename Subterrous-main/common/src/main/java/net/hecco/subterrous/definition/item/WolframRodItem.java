package net.hecco.subterrous.definition.item;

import net.hecco.subterrous.registry.content.STSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

public class WolframRodItem extends BlockItem {
    public WolframRodItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        attacker.level().playSound(
                null,
                attacker.position().x,
                attacker.position().y,
                attacker.position().z,
                STSounds.WOLFRAM_PIPE_HIT.get(),
                SoundSource.HOSTILE,
                1.5F,
                1.0F + (0.3F * (0.5F + attacker.level().random.nextFloat()))
        );
        return false;
    }
}
