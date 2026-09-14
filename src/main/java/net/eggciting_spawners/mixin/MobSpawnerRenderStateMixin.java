package net.eggciting_spawners.mixin;

import net.eggciting_spawners.accessor.MobSpawnerRenderStateAccessor;
import net.minecraft.client.renderer.blockentity.state.SpawnerRenderState;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(SpawnerRenderState.class)
public class MobSpawnerRenderStateMixin implements MobSpawnerRenderStateAccessor {

    @Unique
    private EntityType<?> eggciting_spawners$entityType;

    @Override
    public EntityType<?> eggciting_spawners$getEntityType() {
        return this.eggciting_spawners$entityType;
    }

    @Override
    public void eggciting_spawners$setEntityType(EntityType<?> entityType) {
        this.eggciting_spawners$entityType = entityType;
    }
}