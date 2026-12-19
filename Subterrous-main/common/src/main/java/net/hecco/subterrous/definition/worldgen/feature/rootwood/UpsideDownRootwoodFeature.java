package net.hecco.subterrous.definition.worldgen.feature.rootwood;

import com.mojang.serialization.Codec;
import net.minecraft.core.Direction;

public class UpsideDownRootwoodFeature extends RootwoodFeature {
    public UpsideDownRootwoodFeature(Codec<RootwoodFeatureConfig> codec) {
        super(codec);
        GENERATION_DIRECTION = Direction.DOWN;
    }
}