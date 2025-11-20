package me.devjg.fullbright.mixin;

import com.mojang.serialization.Codec;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(OptionInstance.UnitDouble.class)
public class UnitDoubleMixin {
	@Inject(at = @At("HEAD"), method = "validateValue", cancellable = true)
	public void onValidateValue(Double value, CallbackInfoReturnable<Optional<Double>> cir) {
		cir.setReturnValue(Optional.of(value));
	}

	@Inject(method = "Lnet/minecraft/client/OptionInstance$UnitDouble;codec()Lcom/mojang/serialization/Codec;", at = @At("HEAD"), cancellable = true)
	public void codecThing(CallbackInfoReturnable<Codec<Double>> cir) {
		cir.setReturnValue(Codec.withAlternative(Codec.doubleRange(0.0, 100.0), Codec.BOOL, boolean_ -> boolean_ ? 100.0 : 0.0));
	}
}
