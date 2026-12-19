package net.hecco.subterrous.mixin.citrine;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.hecco.subterrous.platform.Services;
import net.hecco.subterrous.registry.misc.STTags;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.village.poi.PoiManager;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityLightMagicMixin {
    @Shadow public abstract BlockPos blockPosition();

    @Shadow private Level level;

    @ModifyReturnValue(method = "getLightLevelDependentMagicValue", at = @At("RETURN"))
    private float subterrous$citrineRoseBehavior(float original) {
        if (level instanceof ServerLevel serverLevel) {
            if (serverLevel.getPoiManager().getCountInRange(
                    holder -> holder.is(STTags.PoITags.CREATES_LIGHT_LEVEL_DEPENDENT_MAGIC),
                    blockPosition(),
                    Services.CONFIG.getIntConfigValue("citrineRoseRadius"),
                    PoiManager.Occupancy.ANY
                ) > 0
            ) {
                return 1.0f;
            }
        }
        return original;
    }
}
