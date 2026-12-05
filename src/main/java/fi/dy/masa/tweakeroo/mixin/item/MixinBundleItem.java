package fi.dy.masa.tweakeroo.mixin.item;

import java.util.Optional;

import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fi.dy.masa.malilib.util.input.InputUtils;
import fi.dy.masa.tweakeroo.config.Configs;
import fi.dy.masa.tweakeroo.config.FeatureToggle;

@Mixin(BundleItem.class)
public class MixinBundleItem
{
    @Inject(method = "getTooltipImage", at = @At("HEAD"), cancellable = true)
    private void tweakeroo_getTooltipData(ItemStack bundle, CallbackInfoReturnable<Optional<TooltipComponent>> cir)
    {
        if (FeatureToggle.TWEAK_BUNDLE_DISPLAY.getBooleanValue() &&
            Configs.Generic.BUNDLE_DISPLAY_REQUIRE_SHIFT.getBooleanValue() &&
            InputUtils.isShiftDown())
        {
            cir.setReturnValue(Optional.empty());
        }
        else if (FeatureToggle.TWEAK_BUNDLE_DISPLAY.getBooleanValue() &&
                !Configs.Generic.BUNDLE_DISPLAY_REQUIRE_SHIFT.getBooleanValue())
        {
            cir.setReturnValue(Optional.empty());
        }
    }
}
