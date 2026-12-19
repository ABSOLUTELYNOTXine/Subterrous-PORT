package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.definition.block.RedstoneBoreBlock;
import net.hecco.subterrous.registry.content.STBlocks;
import net.hecco.subterrous.registry.content.STItems;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.AbstractMinecartContainer;
import net.minecraft.world.entity.vehicle.MinecartHopper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(MinecartHopper.class)
public abstract class MinecartHopperMixin extends AbstractMinecartContainer {
    @Shadow public abstract int getContainerSize();

    protected MinecartHopperMixin(EntityType<?> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void subterrous$feedIntoBore(CallbackInfo ci) {
        if (tickCount % 8 == 0) {
            if (countItem(STItems.SPARKGEL.get()) > 0) {
                BlockState bore = this.level().getBlockState(blockPosition().below());
                if (bore.is(STBlocks.REDSTONE_BORE.get())) {
                    int charges = bore.getValue(RedstoneBoreBlock.CHARGES);
                    if (List.of(
                            0,
                            RedstoneBoreBlock.FIRST_LEVEL_USES,
                            RedstoneBoreBlock.FIRST_LEVEL_USES + RedstoneBoreBlock.SECOND_LEVEL_USES
                    ).contains(charges)) {
                        if (RedstoneBoreBlock.chargeBore(null, level(), blockPosition().below(), bore)) {
                            for (int i = 0; i < getContainerSize(); i++) {
                                if (getItem(i).is(STItems.SPARKGEL.get())) {
                                    getItem(i).shrink(1);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
