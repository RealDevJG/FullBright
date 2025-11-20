package me.devjg.fullbright;

import me.devjg.fullbright.common.Animator;
import me.devjg.fullbright.common.Utils;
import me.devjg.fullbright.config.Settings;
import me.devjg.fullbright.strategies.AutoBrightness;
import me.devjg.fullbright.strategies.IBrightnessChanger;
import me.devjg.fullbright.strategies.IBrightnessChangerFactory;
import me.devjg.fullbright.strategies.ManualBrightness;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class FullbrightManager {
    private final Animator brightnessAnimator = new Animator(0, Utils::speedInSlowDownSpeedOut);

    private IBrightnessChanger changeBrightnessStrategy;
    private boolean isChangingBrightness;

    public FullbrightManager() {
        Settings settings = Fullbright.get().getConfig().getSettings();
        brightnessAnimator.setDuration(settings.transitionDuration);
    }

    public void onReady() {
        Settings settings = Fullbright.get().getConfig().getSettings();

        if (settings.autoBrightness)
            setStrategy(AutoBrightness::new);
        else
            setStrategy(ManualBrightness::new);
    }

    public void setStrategy(IBrightnessChangerFactory newStrategySupplier) {
        changeBrightnessStrategy = newStrategySupplier.create(this);
        changeBrightnessStrategy.setAnimator(brightnessAnimator);

        isChangingBrightness = false;
        changeBrightnessStrategy.onReady();
    }

    public void register() {
        ClientTickEvents.END_CLIENT_TICK.register((client) -> {
            changeBrightnessStrategy.changeBrightnessIfRequired();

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
