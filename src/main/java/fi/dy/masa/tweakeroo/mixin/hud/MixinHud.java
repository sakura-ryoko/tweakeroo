package fi.dy.masa.tweakeroo.mixin.hud;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.tweakeroo.config.Configs;
import fi.dy.masa.tweakeroo.config.FeatureToggle;

@Mixin(value = Hud.class, priority = 900)
public abstract class MixinHud
{
	@Inject(method = "displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V",
	        at = @At("HEAD"), cancellable = true)
	private void tweakeroo_disableScoreboardRendering(GuiGraphicsExtractor graphics, Objective objective, CallbackInfo ci)
	{
		if (Configs.Disable.DISABLE_SCOREBOARD_RENDERING.getBooleanValue())
		{
			ci.cancel();
		}
	}

	@Inject(method = "extractEffects", at = @At("HEAD"), cancellable = true)
	private void tweakeroo_disableStatusEffectHudRendering(GuiGraphicsExtractor graphics, CallbackInfo ci)
	{
		if (Configs.Disable.DISABLE_STATUS_EFFECT_HUD.getBooleanValue())
		{
			ci.cancel();
		}
	}

	@Inject(method = "extractCrosshair", at = @At("HEAD"), cancellable = true)
	private void tweakeroo$disableVanillaCrosshair(GuiGraphicsExtractor graphics, CallbackInfo ci)
	{
		if (FeatureToggle.TWEAK_F3_CURSOR.getBooleanValue())
		{
			ci.cancel();
		}
	}

	@WrapOperation(method = "extractCameraOverlays",
	               at = @At(value = "INVOKE",
	                        target = "Lnet/minecraft/client/player/LocalPlayer;getTicksFrozen()I"))
	private int tweakeroo$disableFreezeOverlay(LocalPlayer instance, Operation<Integer> original)
	{
		if (Configs.Disable.DISABLE_FREEZE_OVERLAY.getBooleanValue())
		{
			return 0;
		}

		return original.call(instance);
	}
}
