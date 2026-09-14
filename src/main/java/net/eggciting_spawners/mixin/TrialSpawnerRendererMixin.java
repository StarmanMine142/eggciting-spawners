package net.eggciting_spawners.mixin;

import net.eggciting_spawners.accessor.EntityTypeAccessor;
import net.eggciting_spawners.accessor.SpawnDataAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.TrialSpawnerRenderer;
import net.minecraft.client.renderer.blockentity.state.SpawnerRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.entity.TrialSpawnerBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TrialSpawnerRenderer.class)
public class TrialSpawnerRendererMixin {

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void captureEntityType(TrialSpawnerBlockEntity blockEntity, SpawnerRenderState state, float partialTicks, Vec3 cameraPosition, net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay breakProgress, CallbackInfo ci) {
        if (blockEntity.getLevel() == null) return;

        EntityType<?> entityType = ((SpawnDataAccessor) blockEntity)
                .eggciting_spawners$getSpawnData()
                .flatMap(spawnData -> spawnData.getEntityToSpawn().getString("id"))
                .map(Identifier::tryParse)
                .map(id -> BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null))
                .orElse(null);

        ((EntityTypeAccessor) state).eggciting_spawners$setEntityType(entityType);
    }

    @Inject(method = "submit", at = @At("HEAD"), cancellable = true)
    private void renderEgg(SpawnerRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera, CallbackInfo ci) {
        EntityType<?> entityType = ((EntityTypeAccessor) state).eggciting_spawners$getEntityType();
        if (entityType == null) return;

        Item eggItem = SpawnEggItem.byId(entityType)
                .map(holder -> holder.value())
                .orElse(null);

        if (eggItem == null) return;

        ItemStack eggStack = new ItemStack(eggItem);
        ItemStackRenderState itemRenderState = new ItemStackRenderState();

        ItemModelResolver resolver = Minecraft.getInstance().getItemModelResolver();
        resolver.updateForTopItem(itemRenderState, eggStack, ItemDisplayContext.FIXED, Minecraft.getInstance().level, null, 0);

        poseStack.pushPose();
        float time = (float) (System.currentTimeMillis() % 1000000L) / 50.0F;
        float floatOffset = (float) Math.sin(time / 8.0D) * 0.1F + 0.5F;
        poseStack.translate(0.5D, floatOffset, 0.5D);
        poseStack.mulPose(Axis.YP.rotationDegrees(time * 5.0F));
        poseStack.scale(0.6F, 0.6F, 0.6F);

        itemRenderState.submit(poseStack, submitNodeCollector, 15728880, OverlayTexture.NO_OVERLAY, 0);

        poseStack.popPose();
        ci.cancel();
    }
}