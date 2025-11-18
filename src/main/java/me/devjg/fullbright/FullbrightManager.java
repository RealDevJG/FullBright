package me.devjg.fullbright;

import me.devjg.fullbright.common.Animator;
import me.devjg.fullbright.config.Settings;
import me.devjg.fullbright.common.Utils;
import me.devjg.fullbright.strategies.IBrightnessChanger;
import me.devjg.fullbright.strategies.IBrightnessChangerFactory;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

public class FullbrightManager {
    private final Animator brightnessAnimator = new Animator(0, Utils::speedInSlowDownSpeedOut);

    private IBrightnessChanger brightnessChangeStrategy;
    private boolean isChangingBrightness;

    public FullbrightManager() {
        brightnessAnimator.setDuration(Settings.transitionDuration);
    }

    public void setStrategy(IBrightnessChangerFactory newStrategySupplier) {
        brightnessChangeStrategy = newStrategySupplier.create(this);
        brightnessChangeStrategy.setAnimator(brightnessAnimator);

        isChangingBrightness = false;
    }

    public void register() {
        KeyBindingHelper.registerKeyBinding(Settings.fullbrightKeybind);

        ClientTickEvents.END_CLIENT_TICK.register((client) -> {
            brightnessChangeStrategy.changeBrightnessIfRequired();

            if (isChangingBrightness)
                brightnessAnimator.tick();
        });
    }

    public void setChangingBrightness(boolean changing) {
        isChangingBrightness = changing;
    }

    public void setAnimationDuration(double duration) {
        brightnessAnimator.setDuration(duration);
    }
}
