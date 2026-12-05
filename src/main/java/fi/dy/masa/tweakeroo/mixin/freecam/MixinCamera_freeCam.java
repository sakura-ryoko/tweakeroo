package fi.dy.masa.tweakeroo.mixin.freecam;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fi.dy.masa.tweakeroo.config.FeatureToggle;

@Mixin(value = Camera.class)
public class MixinCamera_freeCam
{
    @Inject(method = "getFogType", at = @At("HEAD"), cancellable = true)
    private void tweakeroo_disableFog(CallbackInfoReturnable<FogType> cir)
    {
        if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue())
        {
            cir.setReturnValue(FogType.NONE);
        }
    }

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void tweakeroo_disableSmartCulling(CameraRenderState cameraState, DeltaTracker deltaTracker, CallbackInfo ci)
    {
        if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue())
        {
            cameraState.smartCull = false;
        }
    }
}
