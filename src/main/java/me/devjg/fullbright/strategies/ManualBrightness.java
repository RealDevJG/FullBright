package me.devjg.fullbright.strategies;

import com.llamalad7.mixinextras.lib.apache.commons.tuple.Pair;
import me.devjg.fullbright.Fullbright;
import me.devjg.fullbright.FullbrightManager;
import me.devjg.fullbright.common.Animator;
import me.devjg.fullbright.common.Utils;
import me.devjg.fullbright.config.Settings;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ManualBrightness implements IBrightnessChanger {
    private static final Pair<String, Double> DIMMEST = Pair.of("§4DIMMEST", 0.0);
    private static final Pair<String, Double> DIM = Pair.of("§cDIM", 0.5);
    private static final Pair<String, Double> BRIGHT = Pair.of("§eBRIGHT", 1.0);
    private static final Pair<String, Double> BRIGHTEST = Pair.of("§aBRIGHTEST", 12.0);
    private static final List<Pair<String, Double>> levels = List.of(DIMMEST, DIM, BRIGHT, BRIGHTEST);

    private final FullbrightManager fullbrightManager;
    private final Settings settings;

    private Animator brightnessAnimator;
    private int currentLevelIndex = 0;
    private double previousGammaValue;

    public ManualBrightness(FullbrightManager fullbrightManager) {
        this.fullbrightManager = fullbrightManager;
        settings = Fullbright.get().getConfig().getSettings();
    }

    @Override
    public void changeBrightnessIfRequired() {
        if (Settings.fullbrightKeybind.consumeClick()) {
            keyPressed();
            fullbrightManager.setChangingBrightness(true);
        }
    }

    @Override
    public void setAnimator(Animator animator) {
        brightnessAnimator = animator;

        brightnessAnimator.setOnAnimationTick(this::onAnimationTick);
        brightnessAnimator.setOnAnimationFinished(this::onAnimationFinished);

        brightnessAnimator.setEasingFunction(Utils::speedInSlowDownSpeedOut);
        brightnessAnimator.resetElapsedTime();
    }

    @Override
    public void onReady() {
        // TODO set currentLevelIndex to the closest level to the current gamma value AND previousGammaValue to the exact current gamma value
        previousGammaValue = Minecraft.getInstance().options.gamma().get();
    }

    private void setNextTargetLevel() {
        currentLevelIndex = (currentLevelIndex + 1) % levels.size();
    }

    private void keyPressed() {
        brightnessAnimator.resetElapsedTime();
        previousGammaValue = Minecraft.getInstance().options.gamma().get();

        setNextTargetLevel();

        if (settings.chatNotifications)
            Utils.addChatMessage(Component.translatable("devjg-fullbright.chat.newBrightnessSet", levels.get(currentLevelIndex).getKey()));
    }

    private void onAnimationTick(Float interpolationFactor) {
        double fromGamma = previousGammaValue;
        double toGamma = levels.get(currentLevelIndex).getValue();

        double newGamma = Utils.lerp(fromGamma, toGamma, interpolationFactor);
        Minecraft.getInstance().options.gamma().set(newGamma);
    }

    private void onAnimationFinished() {
        fullbrightManager.setChangingBrightness(false);
        Minecraft.getInstance().options.save();
    }
}
