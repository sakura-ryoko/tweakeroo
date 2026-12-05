package fi.dy.masa.tweakeroo.mixin.freecam;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.world.entity.Avatar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.tweakeroo.config.FeatureToggle;
import fi.dy.masa.tweakeroo.util.CameraEntity;

@Mixin(AvatarRenderer.class)
public abstract class MixinAvatarRenderer_freeCam
{
	@Inject(method = "extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V", at = @At("TAIL"))
	private <AvatarlikeEntity extends Avatar> void tweakeroo_fixSpectatorRendering(AvatarlikeEntity entity, AvatarRenderState state, float partialTicks, CallbackInfo ci)
	{
		if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue() &&
			entity instanceof AbstractClientPlayer cp)
		{
			Minecraft mc = Minecraft.getInstance();

			if (mc.getCameraEntity() instanceof CameraEntity ce && ce.getUUID().equals(cp.getUUID()))
			{
				state.y = ce.getOriginalY();
				state.isInvisible = false;
				state.isSpectator = false;
			}
		}
	}
}
