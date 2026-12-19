package net.hecco.subterrous.definition.entity.throwing_pick;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.LightLayer;
import org.jetbrains.annotations.NotNull;

public class ThrowingPickRenderer extends EntityRenderer<ThrowingPick>  {

    private final ItemRenderer itemRenderer;

    public ThrowingPickRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(@NotNull ThrowingPick throwingPick, float yaw, float ticks, PoseStack stack, MultiBufferSource bufferSource, int i) {
        super.render(throwingPick, yaw, ticks, stack, bufferSource, i);
        stack.pushPose();

        stack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(ticks, throwingPick.yRotO, throwingPick.getYRot()) - 90.0F));
        stack.translate(0, 0.2, 0);

        if (throwingPick.isInGround()) {
            float rotation = -70;
            if (throwingPick.getBlockSide().isPresent()) {
                Direction direction = throwingPick.getBlockSide().get();
                if (direction == Direction.UP) {
                    rotation = -160;
                } else if (direction == Direction.DOWN) {
                    rotation = 20;
                }
            }
            stack.mulPose(Axis.ZP.rotationDegrees(rotation + throwingPick.embeddedRotOffset));
            if (throwingPick.getBlockSide().isPresent()) {
                if (throwingPick.getBlockSide().get() == Direction.DOWN) {
                    stack.translate(0, -0.5, 0);
                } else if (throwingPick.getBlockSide().get() != Direction.UP) {
                    stack.translate(0, -0.2, 0);
                }
            }
        } else {
            stack.mulPose(Axis.ZP.rotationDegrees(-50*(throwingPick.tickCount + ticks)));
        }

        float shakeTime = (float) throwingPick.shakeTime - ticks;
        if (shakeTime > 0.0F) {
            float f10 = -Mth.sin(shakeTime * 1.5f) * shakeTime;
            stack.translate(0, 0.2, 0);
            stack.mulPose(Axis.XN.rotationDegrees(f10));
            stack.translate(0, -0.2, 0);
        }
        float loosenAmount = 100-((throwingPick.removeDelay - ticks)+50);
        if (throwingPick.removeDelay > 0 && throwingPick.removeDelay < 50) {
            float f11 = -Mth.sin(loosenAmount) * loosenAmount/20;
            stack.mulPose(Axis.YN.rotationDegrees(f11));
            if (throwingPick.getBlockSide().isPresent()) {
                stack.translate(0, 0.2, 0);
                stack.mulPose(Axis.ZN.rotationDegrees(((float) Math.pow(loosenAmount / 3, 2) / 15) * -1));
                stack.translate(0, -0.2, 0);

                if (throwingPick.getBlockSide().get() != Direction.UP) {
                    stack.translate(0, loosenAmount * -0.0005f, 0);
                }
            }
        }

        itemRenderer.render(throwingPick.getItem(), ItemDisplayContext.FIXED, false, stack, bufferSource, i, OverlayTexture.NO_OVERLAY, itemRenderer.getModel(throwingPick.getItem().copy(), throwingPick.level(), null, throwingPick.getId()));

        stack.popPose();
    }

    @Override
    protected int getBlockLightLevel(ThrowingPick entity, BlockPos pos) {
        if (entity.getBlockSide().isPresent() && !entity.level().getBlockState(pos).isAir()) {
            return entity.isOnFire() ? 15 : entity.level().getBrightness(LightLayer.BLOCK, pos.relative(entity.getBlockSide().get()));
        }
        return super.getBlockLightLevel(entity, pos);
    }

    @Override
    public ResourceLocation getTextureLocation(ThrowingPick entity) {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
