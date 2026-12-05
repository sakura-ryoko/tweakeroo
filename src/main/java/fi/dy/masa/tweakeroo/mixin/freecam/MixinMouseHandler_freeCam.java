package fi.dy.masa.tweakeroo.mixin.freecam;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.tweakeroo.config.FeatureToggle;
import fi.dy.masa.tweakeroo.util.CameraUtils;

@Mixin(MouseHandler.class)
public abstract class MixinMouseHandler_freeCam
{
	@Inject(method = "onScroll", at = @At("HEAD"))
	private void tweakeroo_onScrollPre(long handle, double xoffset, double yoffset, CallbackInfo ci)
	{
		CameraUtils.setFreeCameraScrollFix(FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue());
	}

	@Inject(method = "onScroll", at = @At("RETURN"))
	private void tweakeroo_onScrollPost(long handle, double xoffset, double yoffset, CallbackInfo ci)
	{
		CameraUtils.setFreeCameraScrollFix(false);
	}
}
