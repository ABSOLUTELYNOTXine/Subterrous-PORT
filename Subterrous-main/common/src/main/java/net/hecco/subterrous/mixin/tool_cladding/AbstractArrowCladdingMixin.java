package net.hecco.subterrous.mixin.tool_cladding;

import net.hecco.subterrous.definition.component.ToolCladding;
import net.hecco.subterrous.definition.component.ToolCladdingEffectComponents;
import net.hecco.subterrous.registry.misc.STComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractArrow.class)
public abstract class AbstractArrowCladdingMixin extends Entity {
    @Shadow private ItemStack pickupItemStack;

    @Shadow protected boolean inGround;

    @Shadow private ItemStack firedFromWeapon;

    public AbstractArrowCladdingMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void subterrous$addCladdingEffects(CallbackInfo ci) {
        if (!(level().isClientSide()) && !inGround) {
            boolean flag = false;
            if (!pickupItemStack.isEmpty()) {
                ToolCladding cladding = pickupItemStack.get(STComponents.TOOL_CLADDING.get());
                if (cladding != null) {
                    if (cladding.material().effects().has(ToolCladdingEffectComponents.PARTICLE_EFFECT)) {
                        ((ServerLevel) level()).sendParticles(cladding.material().effects().get(ToolCladdingEffectComponents.PARTICLE_EFFECT), getX(), getY(), getZ(), 1, 0.2, 0.2, 0.2, 0.1);
                        flag = true;
                    }
                    if (cladding.material().effects().has(ToolCladdingEffectComponents.INTERACT_SOUND) && level().getGameTime() % 20 + random.nextIntBetweenInclusive(-5, 5) == 0) {
                        playSound(cladding.material().effects().get(ToolCladdingEffectComponents.INTERACT_SOUND).value(), 1.0f, (random.nextFloat()/4)+0.75f);
                        flag = true;
                    }
                }
            }
            if (!flag && firedFromWeapon != null && !firedFromWeapon.isEmpty()) {
                ToolCladding cladding = firedFromWeapon.get(STComponents.TOOL_CLADDING.get());
                if (cladding != null) {
                    if (cladding.material().effects().has(ToolCladdingEffectComponents.PARTICLE_EFFECT)) {
                        ((ServerLevel) level()).sendParticles(cladding.material().effects().get(ToolCladdingEffectComponents.PARTICLE_EFFECT), getX(), getY(), getZ(), 1, 0.2, 0.2, 0.2, 0.1);
                    }
                    if (cladding.material().effects().has(ToolCladdingEffectComponents.PARTICLE_EFFECT) && level().getGameTime() % 20 + random.nextIntBetweenInclusive(-5, 5) == 0) {
                        playSound(cladding.material().effects().get(ToolCladdingEffectComponents.INTERACT_SOUND).value(), 1.0f, (random.nextFloat()/4)+0.75f);
                    }
                }
            }
        }

    }
}
