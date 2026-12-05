package fi.dy.masa.tweakeroo.mixin.freecam;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import fi.dy.masa.tweakeroo.config.FeatureToggle;
import fi.dy.masa.tweakeroo.util.CameraEntity;

@Mixin(EntityRenderer.class)
@SuppressWarnings("unchecked")
public abstract class MixinEntityRenderer_freeCam
{
	@WrapOperation(method = "createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;",
	               at = @At(value = "INVOKE",
	                        target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;F)V"
	               )
	)
	private <T extends Entity, S extends EntityRenderState> void tweakeroo_fixCameraPlayerRenderer1(EntityRenderer<T, S> instance, T entity, S state, float partialTicks, Operation<Void> original)
	{
		if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue() &&
            entity instanceof AbstractClientPlayer acp)
		{
			Minecraft mc = Minecraft.getInstance();

			if (mc.getCameraEntity() instanceof CameraEntity ce && acp.getUUID().equals(ce.getUUID()))
			{
				if (ce.getOriginalCameraEntity() != null)
				{
					instance.extractRenderState((T) ce.getOriginalCameraEntity(), state, partialTicks);
				}
			}
		}

		original.call(instance, entity, state, partialTicks);
	}

	@WrapOperation(method = "createRenderState(Lnet/minecraft/world/entity/Entity;F)Lnet/minecraft/client/renderer/entity/state/EntityRenderState;",
	               at = @At(value = "INVOKE",
	                        target = "Lnet/minecraft/client/renderer/entity/EntityRenderer;finalizeRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/EntityRenderState;)V"
	               )
	)
	private <T extends Entity, S extends EntityRenderState> void tweakeroo_fixCameraPlayerRenderer2(EntityRenderer<T, S> instance, T entity, S state, Operation<Void> original)
	{
		if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue() &&
			entity instanceof AbstractClientPlayer acp)
		{
			Minecraft mc = Minecraft.getInstance();

			if (mc.getCameraEntity() instanceof CameraEntity ce && acp.getUUID().equals(ce.getUUID()))
			{
				if (ce.getOriginalCameraEntity() != null)
				{
					instance.finalizeRenderState((T) ce.getOriginalCameraEntity(), state);
				}
			}
		}

		original.call(instance, entity, state);
	}
}
