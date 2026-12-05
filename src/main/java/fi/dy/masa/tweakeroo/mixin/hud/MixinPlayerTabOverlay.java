package fi.dy.masa.tweakeroo.mixin.hud;

import com.llamalad7.mixinextras.sugar.Local;
import org.jspecify.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fi.dy.masa.tweakeroo.config.FeatureToggle;

@Mixin(PlayerTabOverlay.class)
public abstract class MixinPlayerTabOverlay
{
	@Shadow public abstract void setVisible(boolean visible);
	@Shadow protected abstract void extractContents(GuiGraphicsExtractor graphics, int screenWidth, Scoreboard scoreboard, @Nullable Objective displayObjective);

	@Inject(method = "extractRenderState",
	        at = @At(value = "INVOKE",
	                 target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;setVisible(Z)V",
	                 ordinal = 1, shift = At.Shift.AFTER))
	private void tweakeroo_alwaysRenderPlayerList(GuiGraphicsExtractor graphics, CallbackInfo ci,
	                                              @Local(name = "scoreboard") Scoreboard scoreboard,
	                                              @Local(name = "displayObjective") Objective displayObjective)
	{
		if (FeatureToggle.TWEAK_PLAYER_LIST_ALWAYS_ON.getBooleanValue())
		{
			this.setVisible(true);
			graphics.nextStratum();
			this.extractContents(graphics, graphics.guiWidth(), scoreboard, displayObjective);
		}
	}
}
