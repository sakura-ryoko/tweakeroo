package fi.dy.masa.tweakeroo.mixin.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;

import fi.dy.masa.tweakeroo.config.Configs;

@Mixin(SkyRenderer.class)
public abstract class MixinSkyRenderer
{
	@WrapMethod(method = "isBelowMinY")
	private boolean tweakeroo_disableBelowMinY(float deltaPartialTick, ClientLevel level, Operation<Boolean> original)
	{
        // Disable the dark sky effect in normal situations
		if (Configs.Disable.DISABLE_SKY_DARKNESS.getBooleanValue())
		{
			return false;
		}

		return original.call(deltaPartialTick, level);
	}
}
