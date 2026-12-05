package fi.dy.masa.tweakeroo.mixin.freecam;

import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = LevelRenderer.class)
public abstract class MixinLevelRenderer_freeCam
{
//    @Inject(method = "render",
//            at = @At(value = "INVOKE_STRING",
//                     target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
//                     args = "ldc=repositionCamera"))
//    private void tweakeroo_preSetupTerrain(GraphicsResourceAllocator resourceAllocator, boolean renderOutline, CameraRenderState cameraState, GpuBufferSlice fogBuffer, boolean consistentDepthRequired, CallbackInfo ci)
//    {
//        if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue())
//        {
//            CameraUtils.setFreeCameraSpectator(true);
//        }
//    }
//
//    @Inject(method = "render",
//            at = @At(value = "INVOKE_STRING",
//                     target = "Lnet/minecraft/util/profiling/ProfilerFiller;push(Ljava/lang/String;)V",
//                     args = "ldc=compileSections"))
//    private void tweakeroo_postSetupTerrain(GraphicsResourceAllocator resourceAllocator, boolean renderOutline, CameraRenderState cameraState, GpuBufferSlice fogBuffer, boolean consistentDepthRequired, CallbackInfo ci)
//    {
//        CameraUtils.setFreeCameraSpectator(false);
//    }
}
