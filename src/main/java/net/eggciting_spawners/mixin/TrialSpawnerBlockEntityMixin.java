package net.eggciting_spawners.mixin;

import java.util.Optional;
import net.eggciting_spawners.accessor.SpawnDataAccessor;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(TrialSpawnerBlockEntity.class)
public class TrialSpawnerBlockEntityMixin implements SpawnDataAccessor {

  @Override
  public Optional<SpawnData> eggciting_spawners$getSpawnData() {
    return ((TrialSpawnerBlockEntity)(Object)this)
            .getTrialSpawner()
            .getStateData()
            .pack().nextSpawnData();
  }
}