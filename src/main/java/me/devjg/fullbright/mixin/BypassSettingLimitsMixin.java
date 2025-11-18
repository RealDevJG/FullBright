package me.devjg.fullbright.mixin;

import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(OptionInstance.UnitDouble.class)
public class BypassSettingLimitsMixin {
	// Allows gamma values to be saved that usually wouldn't
	@Inject(at = @At("HEAD"), method = "validateValue", cancellable = true)
	public void bypassValidation(Double value, CallbackInfoReturnable<Optional<Double>> cir) {
		cir.setReturnValue(Optional.of(value));
	}
}
