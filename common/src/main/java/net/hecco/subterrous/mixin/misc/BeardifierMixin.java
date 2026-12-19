package net.hecco.subterrous.mixin.misc;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.hecco.subterrous.registry.misc.STTerrainAdjustmentTypes;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.DensityFunction;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Beardifier.class)
public abstract class BeardifierMixin {
    @Shadow
    private static double getBeardContribution(int x, int y, int z, int height) {
        return 0;
    }
    @Shadow @Final
    private ObjectListIterator<Beardifier.Rigid> pieceIterator;

    @Inject(method = "compute", at = @At("RETURN"), cancellable = true)
    private void substerrous$beardThinnerCompute(DensityFunction.FunctionContext context, CallbackInfoReturnable<Double> cir) {
        int x = context.blockX();
        int y = context.blockY();
        int z = context.blockZ();

        double compute;
        double contribution;
        for(compute = cir.getReturnValueD(); pieceIterator.hasNext(); compute += contribution) {
            Beardifier.Rigid beardifier$rigid = pieceIterator.next();
            BoundingBox boundingbox = beardifier$rigid.box();
            int groundLevelDelta = beardifier$rigid.groundLevelDelta();
            int i1 = Math.max(0, Math.max(boundingbox.minX() - x, x - boundingbox.maxX()));
            int j1 = Math.max(0, Math.max(boundingbox.minZ() - z, z - boundingbox.maxZ()));
            int k1 = boundingbox.minY() + groundLevelDelta;
            int l1 = y - k1;

            if (beardifier$rigid.terrainAdjustment() == STTerrainAdjustmentTypes.BEARD_THINNER) {
                contribution = l1 < 0 ? getBeardContribution(i1, l1, j1, l1) * 0.1 : getBeardContribution(i1, l1, j1, l1) * 0.03;
            } else {
                contribution = 0;
            }
        }
        pieceIterator.back(Integer.MAX_VALUE);
        cir.setReturnValue(compute);
    }

    @ModifyExpressionValue(method = "compute", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/Beardifier$Rigid;terrainAdjustment()Lnet/minecraft/world/level/levelgen/structure/TerrainAdjustment;"))
    private TerrainAdjustment subterrous$modifyTerrainAdjustment(TerrainAdjustment adjustment) {
        return adjustment == STTerrainAdjustmentTypes.BEARD_THINNER ? TerrainAdjustment.NONE : adjustment;
    }

}
