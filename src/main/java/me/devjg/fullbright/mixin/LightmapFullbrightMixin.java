package me.devjg.fullbright.mixin;

import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightTexture.class)
public class LightmapFullbrightMixin {
    // TODO: Stop lightmap from adjusting on its own (this works but need to integrate it using a button in the gui)
    @Inject(method = "updateLightTexture", at = @At("HEAD"), cancellable = true)
    private void onUpdateLightTexture(float delta, CallbackInfo ci) {
//        ci.cancel();
    }
}
