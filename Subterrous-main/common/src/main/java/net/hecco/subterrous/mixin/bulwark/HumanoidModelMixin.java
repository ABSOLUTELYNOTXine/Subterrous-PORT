package net.hecco.subterrous.mixin.bulwark;

import net.hecco.subterrous.definition.entity.bulwark.BulwarkAnimations;
import net.hecco.subterrous.definition.entity.bulwark.HeldItemModel;
import net.hecco.subterrous.definition.item.BulwarkItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.AgeableListModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;

import static net.hecco.subterrous.definition.item.BulwarkItem.START_BLOCKING;

@Mixin(HumanoidModel.class)
public abstract class HumanoidModelMixin<T extends LivingEntity> extends AgeableListModel<T> implements HeldItemModel {
    @Unique
    private static final Vector3f subterrous$ANIMATION_VECTOR_CACHE = new Vector3f();

    @Shadow @Final public ModelPart rightArm;

    @Shadow @Final public ModelPart leftArm;

    @Shadow @Final public ModelPart head;

    @Shadow protected abstract HumanoidArm getAttackArm(T entity);

    @Unique
    public ModelPart subterrous$rightItem;
    @Unique
    public ModelPart subterrous$leftItem;

    @Inject(method = "setupAnim(Lnet/minecraft/world/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void subterrous$bulwarkPose(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, CallbackInfo ci) {
        subterrous$getHeldItemModelPart(HumanoidArm.RIGHT).resetPose();
        subterrous$getHeldItemModelPart(HumanoidArm.LEFT).resetPose();
        if (entity.isUsingItem() && entity.getUseItem().getItem() instanceof BulwarkItem) {
            HumanoidArm arm = entity.getUsedItemHand() == InteractionHand.MAIN_HAND ? entity.getMainArm() : entity.getMainArm().getOpposite();
            float partialTicks = ageInTicks - entity.tickCount;
            float seconds = (entity.getTicksUsingItem() + partialTicks) / START_BLOCKING.getAsInt();
            if (this.attackTime <= 0.0F) {
                BulwarkAnimations.animateBulwarkPose(entity, ageInTicks, arm == HumanoidArm.RIGHT, rightArm, leftArm, subterrous$rightItem, subterrous$leftItem, subterrous$ANIMATION_VECTOR_CACHE);
            } else if (seconds > 1) {
                BulwarkAnimations.animateBulwarkBash(entity, this.attackTime, arm == HumanoidArm.RIGHT, rightArm, leftArm, subterrous$rightItem, subterrous$leftItem, subterrous$ANIMATION_VECTOR_CACHE);
            }
        }
    }

    @Inject(method = "poseRightArm", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/HumanoidModel;poseBlockingArm(Lnet/minecraft/client/model/geom/ModelPart;Z)V", shift = At.Shift.BEFORE), cancellable = true)
    private void subterrous$cancelBulwarkRightBlockingPose(T entity, CallbackInfo ci) {
        if (entity.isUsingItem() && entity.getUseItem().getItem() instanceof BulwarkItem) {
            float seconds = Math.clamp((entity.getTicksUsingItem() + Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false)) / START_BLOCKING.getAsInt(), 0, 1);
            this.rightArm.xRot = (this.rightArm.xRot * 0.5F) - (((float)Math.PI / 10F) * (1-seconds));
            this.rightArm.yRot = Mth.clamp(this.head.yRot, (-(float)Math.PI / 6F), ((float)Math.PI / 8F)) * seconds;
            ci.cancel();
        }
    }

    @Inject(method = "poseLeftArm", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/HumanoidModel;poseBlockingArm(Lnet/minecraft/client/model/geom/ModelPart;Z)V", shift = At.Shift.BEFORE), cancellable = true)
    private void subterrous$cancelBulwarkLeftBlockingPose(T entity, CallbackInfo ci) {
        if (entity.isUsingItem() && entity.getUseItem().getItem() instanceof BulwarkItem) {
            float seconds = Math.clamp((entity.getTicksUsingItem() + Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(false)) / START_BLOCKING.getAsInt(), 0, 1);
            this.leftArm.xRot = (this.leftArm.xRot * 0.5F) - (((float)Math.PI / 10F) * (1-seconds));
            this.leftArm.yRot = Mth.clamp(this.head.yRot, (-(float)Math.PI / 8F), ((float)Math.PI / 6F)) * seconds;
            ci.cancel();
        }
    }

    @Inject(method = "setupAttackAnimation", at = @At("HEAD"), cancellable = true)
    private void subterrous$bulwarkBashAnimation(T livingEntity, float ageInTicks, CallbackInfo ci) {
        if (livingEntity.isUsingItem() && livingEntity.getUseItem().getItem() instanceof BulwarkItem) {
            ci.cancel();
        }
    }

    @Override
    public ModelPart subterrous$getHeldItemModelPart(HumanoidArm arm) {
        Vector3f vec = BulwarkAnimations.getItemPivotOffsets();
        if (arm == HumanoidArm.RIGHT) {
            if (subterrous$rightItem == null) {
                subterrous$rightItem = new ModelPart(List.of(), Map.of());
                subterrous$rightItem.setInitialPose(PartPose.offset(vec.x, vec.y, vec.z));
                subterrous$rightItem.resetPose();
            }
            return subterrous$rightItem;
        }
        if (subterrous$leftItem == null) {
            subterrous$leftItem = new ModelPart(List.of(), Map.of());
            subterrous$leftItem.setInitialPose(PartPose.offset(-vec.x, vec.y, vec.z));
            subterrous$leftItem.resetPose();
        }
        return subterrous$leftItem;
    }
}