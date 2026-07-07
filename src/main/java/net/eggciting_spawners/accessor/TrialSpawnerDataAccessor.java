package net.eggciting_spawners.accessor;

import java.util.Optional;
import net.minecraft.world.level.SpawnData;

public interface TrialSpawnerDataAccessor {
  Optional<SpawnData> eggciting_spawners$getSpawnData();
}