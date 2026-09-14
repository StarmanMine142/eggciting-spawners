package net.eggciting_spawners.mixin;

import java.util.Optional;
import net.eggciting_spawners.accessor.TrialSpawnerDataAccessor;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TrialSpawnerBlockEntity.class)
public class TrialSpawnerDataMixin implements TrialSpawnerDataAccessor {

  @Override
  public Optional<SpawnData> eggciting_spawners$getSpawnData() {
    return ((TrialSpawnerBlockEntity)(Object)this)
            .getTrialSpawner()
            .getStateData()
            .pack().nextSpawnData();
  }
}