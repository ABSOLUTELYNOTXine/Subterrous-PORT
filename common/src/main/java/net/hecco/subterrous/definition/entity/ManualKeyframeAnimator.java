package net.hecco.subterrous.definition.entity;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.joml.Vector3f;

import java.util.function.Function;

public class ManualKeyframeAnimator {
    public static void animate(AnimationDefinition animation, Function<String, ModelPart> parts, float progress, float scale, Vector3f cache) {
        animation.boneAnimations().forEach((name, channels) -> {
            ModelPart part = parts.apply(name);
            if (part != null) {
                for (AnimationChannel channel : channels) {
                        Keyframe[] keyframes = channel.keyframes();
                        int i = Math.max(0, Mth.binarySearch(0, keyframes.length, (p_232315_) -> progress <= keyframes[p_232315_].timestamp()) - 1);
                        int j = Math.min(keyframes.length - 1, i + 1);
                        Keyframe keyframe = keyframes[i];
                        Keyframe keyframe1 = keyframes[j];
                        float f1 = progress - keyframe.timestamp();
                        float f2;
                        if (j != i) {
                            f2 = Mth.clamp(f1 / (keyframe1.timestamp() - keyframe.timestamp()), 0.0F, 1.0F);
                        } else {
                            f2 = 0.0F;
                        }

                        keyframe1.interpolation().apply(cache, f2, keyframes, i, j, scale);
                        channel.target().apply(part, cache);
                }
            }
        });
    }
}
