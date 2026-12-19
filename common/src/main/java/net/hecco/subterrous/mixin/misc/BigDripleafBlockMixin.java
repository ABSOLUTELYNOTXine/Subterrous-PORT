package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BigDripleafBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Tilt;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(BigDripleafBlock.class)
public abstract class BigDripleafBlockMixin extends HorizontalDirectionalBlock {

    @Shadow @Final private static Map<Tilt, VoxelShape> LEAF_SHAPES;

    @Shadow @Final private static EnumProperty<Tilt> TILT;

    protected BigDripleafBlockMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "getCollisionShape", at = @At("HEAD"), cancellable = true)
    private void subterrous$oneWayCollision(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context, CallbackInfoReturnable<VoxelShape> cir) {
        //try {
            if (Services.CONFIG.getBoolConfigValue("bigDripleafCollisionChanges")) {
                VoxelShape shape = LEAF_SHAPES.get(state.getValue(TILT));
                if (context.isAbove(shape, pos, false)) {
                    cir.setReturnValue(shape);
                    cir.cancel();
                } else {
                    cir.setReturnValue(Shapes.empty());
                    cir.cancel();
                }
            }
        //} catch (Exception ignored) {

        //}
    }
}
