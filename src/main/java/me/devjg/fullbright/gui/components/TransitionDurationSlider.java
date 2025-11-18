package me.devjg.fullbright.gui.components;

import me.devjg.fullbright.Fullbright;
import me.devjg.fullbright.config.Settings;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public class TransitionDurationSlider extends AbstractSliderButton {
    private final String textTranslationKey;
    private final double maxValue;

    public TransitionDurationSlider(int x, int y, int width, int height, String textTranslationKey, double value, double maxValue) {
        super(x, y, width, height, Component.translatable(textTranslationKey), value);

        this.textTranslationKey = textTranslationKey;
        this.maxValue = maxValue;

        updateMessage();
    }

    @Override
    public void updateMessage() {
        var message = Component.translatable(textTranslationKey, String.format("%.2f", value * maxValue));
        setMessage(message);
    }

    @Override
    protected void applyValue() {
        Settings.transitionDuration = value * maxValue;
        Fullbright.get().getFullbrightManager().setAnimationDuration(Settings.transitionDuration);
    }

    // TODO: can make this a reusable slider by providing a setValue strategy into the constructor, but idk if worth it at this point (no plans for more sliders)
    public void setValue(double value) {
        this.value = value / maxValue;
        updateMessage();
    }
}
