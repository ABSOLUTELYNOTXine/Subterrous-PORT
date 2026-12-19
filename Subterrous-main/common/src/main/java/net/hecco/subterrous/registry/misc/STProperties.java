package net.hecco.subterrous.registry.misc;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;

public class STProperties {
    public static final DirectionProperty VERTICAL_FACE = DirectionProperty.create("face", Direction.UP, Direction.DOWN);
    public static final BooleanProperty PULSING = BooleanProperty.create("pulsing");
}
