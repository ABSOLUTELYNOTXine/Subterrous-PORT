package net.hecco.subterrous.definition.entity.transponder_compass;

import com.mojang.blaze3d.vertex.PoseStack;
import net.hecco.subterrous.definition.entity.transponder_compass.compat.HamsterEntityAccessor;
import net.hecco.subterrous.definition.entity.transponder_compass.compat.HamsterModelAccessor;
import net.hecco.subterrous.definition.entity.transponder_compass.compat.RatEntityAccessor;
import net.hecco.subterrous.definition.entity.transponder_compass.compat.RatModelAccessor;
import net.hecco.subterrous.mixin.transponder_compass.*;
import net.minecraft.client.model.*;
import net.minecraft.world.entity.LivingEntity;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;

public class TransponderCompassPlacements {
    public static final Map<String, BiFunction<EntityModel<?>, LivingEntity, TransponderCompassPlacement>> PARENT_PARTS = new LinkedHashMap<>();

    static {
        PARENT_PARTS.put(WolfModel.class.getName(), (model, entity) -> new TransponderCompassPlacement(pose -> ((WolfModelAccessor) model).subterrous$getUpperBody().translateAndRotate(pose), 1, -3.5f, -2, -20, 0, 0, 1));
        PARENT_PARTS.put(CatModel.class.getName(), (model, entity) -> new TransponderCompassPlacement(pose -> ((OcelotModelAccessor) model).subterrous$getBody().translateAndRotate(pose), 0, 2.5f, -6, -15, 0, 0, 1));
        PARENT_PARTS.put(ParrotModel.class.getName(), (model, entity) -> new TransponderCompassPlacement(pose -> ((ParrotModelAccessor) model).subterrous$getBody().translateAndRotate(pose), 0, 0, -1.8f, 60, 0, 0, 1));
        PARENT_PARTS.put(HorseModel.class.getName(), (model, entity) -> new TransponderCompassPlacement(pose -> ((HorseModelAccessor) model).subterrous$getBody().translateAndRotate(pose), 0, -3.5f, -17.4f, 60, 0, 0, 1));
        PARENT_PARTS.put(ChestedHorseModel.class.getName(), (model, entity) -> new TransponderCompassPlacement(pose -> ((HorseModelAccessor) model).subterrous$getBody().translateAndRotate(pose), 0, -3.5f, -17.4f, 60, 0, 0, 1));
        PARENT_PARTS.put("com.ninni.spawn.client.model.entity.mammal.HamsterModel", (model, entity) -> {
            Consumer<PoseStack> parenting = pose -> {
                ((HamsterModelAccessor) model).subterrous$getRoot().translateAndRotate(pose);
                ((HamsterModelAccessor) model).subterrous$getAll().translateAndRotate(pose);
                ((HamsterModelAccessor) model).subterrous$getBody().translateAndRotate(pose);
            };
            if (entity instanceof HamsterEntityAccessor accessor && accessor.subterrous$isStanding()) {
                return new TransponderCompassPlacement(parenting, -0.25f, -1.5f, -2, 70, 0, 0, 0.8f);
            } else {
                return new TransponderCompassPlacement(parenting, -0.25f, 2f, -5.2f, 100, 0, 0, 0.8f);
            }
        });
        PARENT_PARTS.put("com.teamabnormals.caverns_and_chasms.client.model.RatModel", (model, entity) -> {
            Consumer<PoseStack> parenting = pose -> ((RatModelAccessor) model).subterrous$getBody().translateAndRotate(pose);
            if (entity instanceof RatEntityAccessor accessor && accessor.subterrous$isSitting()) {
                return new TransponderCompassPlacement(parenting, 0, 2.2f, 0, 150, 0, 0, 1f);
            } else {
                return new TransponderCompassPlacement(parenting, 0, 1f, -0.5f, 80, 0, 0, 1f);
            }
        });
    }

    public static TransponderCompassPlacement getParentPart(EntityModel<?> model, LivingEntity entity) {
        if (!PARENT_PARTS.containsKey(model.getClass().getName())) return null;
        return PARENT_PARTS.get(model.getClass().getName()).apply(model, entity);
    }

    public record TransponderCompassPlacement(Consumer<PoseStack> parentTransforms, float xOffset, float yOffset, float zOffset, float xRot, float yRot, float zRot, float scale) {
    }

}