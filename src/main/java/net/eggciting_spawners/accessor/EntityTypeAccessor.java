package net.eggciting_spawners.accessor;

import net.minecraft.world.entity.EntityType;

public interface EntityTypeAccessor {
  EntityType<?> eggciting_spawners$getEntityType();

  void eggciting_spawners$setEntityType(EntityType<?> entityType);
}