package net.hecco.subterrous.registry;

import net.hecco.subterrous.definition.entity.erythmite.Erythmite;
import net.hecco.subterrous.definition.entity.miasmer.Miasmer;
import net.hecco.subterrous.definition.entity.sparkslime.Sparkslime;
import net.hecco.subterrous.registry.content.STEntities;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;

public class STMobSpawns {
    public static void register() {
        SpawnPlacements.register(STEntities.ERYTHMITE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Erythmite::canSpawn);
        SpawnPlacements.register(STEntities.MIASMER.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Miasmer::canSpawn);
        SpawnPlacements.register(STEntities.SPARKSLIME.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Sparkslime::canSpawn);
    }
}
