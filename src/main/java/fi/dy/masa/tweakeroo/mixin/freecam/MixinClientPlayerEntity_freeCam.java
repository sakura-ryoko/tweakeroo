package fi.dy.masa.tweakeroo.mixin.freecam;

import com.mojang.authlib.GameProfile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fi.dy.masa.tweakeroo.config.FeatureToggle;
import fi.dy.masa.tweakeroo.util.CameraEntity;
import fi.dy.masa.tweakeroo.util.CameraUtils;
import fi.dy.masa.tweakeroo.util.DummyMovementInput;

import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;

@Mixin(value = LocalPlayer.class, priority = 1005)
public abstract class MixinClientPlayerEntity_freeCam extends AbstractClientPlayer
{
    @Shadow public ClientInput input;

    @Unique private final DummyMovementInput dummyMovementInput = new DummyMovementInput(null);

    private MixinClientPlayerEntity_freeCam(ClientLevel world, GameProfile profile)
    {
        super(world, profile);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void tweakeroo_updateMovementInputs(CallbackInfo ci)
    {
        if (CameraUtils.shouldPreventPlayerMovement())
        {
            if (this.input != this.dummyMovementInput)
            {
                this.dummyMovementInput.setRealInput(this.input);
                this.input = this.dummyMovementInput;
            }
        }
        else if (this.dummyMovementInput.getRealInput() != null)
        {
            // check if another mod replaced input to prevent overwriting it
            if (this.input == this.dummyMovementInput)
            {
                this.input = this.dummyMovementInput.getRealInput();
            }

            this.dummyMovementInput.setRealInput(null);
        }
    }

    @Inject(method = "isControlledCamera", at = @At("HEAD"), cancellable = true)
    private void tweakeroo_allowPlayerMovementInFreeCameraMode(CallbackInfoReturnable<Boolean> cir)
    {
        if (FeatureToggle.TWEAK_FREE_CAMERA.getBooleanValue() && CameraEntity.originalCameraWasPlayer())
        {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "swing", at = @At("HEAD"), cancellable = true)
    private void tweakeroo_preventHandSwing(InteractionHand hand, CallbackInfo ci)
    {
        if (CameraUtils.shouldPreventPlayerInputs())
        {
            ci.cancel();
        }
    }
}
