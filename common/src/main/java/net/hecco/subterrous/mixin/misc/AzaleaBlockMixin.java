package net.hecco.subterrous.mixin.misc;

import net.hecco.subterrous.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AzaleaBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(AzaleaBlock.class)
public abstract class AzaleaBlockMixin extends BushBlock {

    @Shadow @Final private static VoxelShape SHAPE;

    protected AzaleaBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        try {
            if (Services.CONFIG.getBoolConfigValue("azaleaCollisionChanges")) {
                if (context.isAbove(SHAPE, pos, false)) {
                    return SHAPE;
                } else {
                    return Shapes.empty();
                }
            }
        } catch (Exception ignored) {

        }
        return super.getCollisionShape(state, level, pos, context);
    }
}
