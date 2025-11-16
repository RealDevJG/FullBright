package me.devjg.fullbright;

import com.llamalad7.mixinextras.lib.apache.commons.tuple.Pair;
import me.devjg.fullbright.common.Animator;
import me.devjg.fullbright.common.Settings;
import me.devjg.fullbright.common.Utils;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;

public class FullbrightManager {
    private static final Minecraft CLIENT = Minecraft.getInstance();

    private static final Pair<String, Double> DIMMEST = Pair.of("§4DIMMEST", 0.0);
    private static final Pair<String, Double> DIM = Pair.of("§cDIM", 0.5);
    private static final Pair<String, Double> BRIGHT = Pair.of("§eBRIGHT", 1.0);
    private static final Pair<String, Double> BRIGHTEST = Pair.of("§aBRIGHTEST", 12.0);
    private static final List<Pair<String, Double>> levels = List.of(DIMMEST, DIM, BRIGHT, BRIGHTEST);

    private final Animator brightnessAnimator = new Animator(0, Utils::speedInSlowDownSpeedOut, this::animationUpdater, this::onTransitionFinished);

    private boolean isChangingBrightness;
    private int currentLevelIndex = 0;
    private double previousGammaValue;

    private void setNextTargetLevel() {
        currentLevelIndex = (currentLevelIndex + 1) % levels.size();
    }

    private void keyPressed() {
        previousGammaValue = CLIENT.options.gamma().get();
        setNextTargetLevel();

        brightnessAnimator.resetElapsedTime();
        isChangingBrightness = true;

        if (Settings.chatNotifications)
            Utils.addChatMessage(Component.translatable("devjg-fullbright.chat.newBrightnessSet", levels.get(currentLevelIndex).getKey()));
    }

    public void setDuration(double duration) {
        brightnessAnimator.setDuration(duration);
    }

    public void register() {
        KeyBindingHelper.registerKeyBinding(Settings.fullbrightKeybind);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (Settings.fullbrightKeybind.consumeClick())
                keyPressed();

            if (isChangingBrightness)
                brightnessAnimator.tick();
        });
    }

    private void animationUpdater(Float interpolationFactor) {
        double targetGamma = levels.get(currentLevelIndex).getValue();
        double newGamma = Utils.lerp(previousGammaValue, targetGamma, interpolationFactor);
        CLIENT.options.gamma().set(newGamma);
    }

    private void onTransitionFinished() {
        isChangingBrightness = false;
        CLIENT.options.save();
    }
}
