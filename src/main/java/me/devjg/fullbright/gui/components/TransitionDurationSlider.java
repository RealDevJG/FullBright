package me.devjg.fullbright.gui.components;

import me.devjg.fullbright.Fullbright;
import me.devjg.fullbright.config.Settings;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public class TransitionDurationSlider extends AbstractSliderButton {
    private final String textTranslationKey;
    private final double maxValue;
    private final Settings settings;

    public TransitionDurationSlider(int x, int y, int width, int height, String textTranslationKey, double value, double maxValue) {
        super(x, y, width, height, Component.translatable(textTranslationKey), value);

        this.textTranslationKey = textTranslationKey;
        this.maxValue = maxValue;
        this.settings = Fullbright.get().getConfig().getSettings();

        updateMessage();
    }

    @Override
    public void updateMessage() {
        var message = Component.translatable(textTranslationKey, String.format("%.2f", value * maxValue));
        setMessage(message);
    }

    @Override
    protected void applyValue() {
        settings.transitionDuration = value * maxValue;
        Fullbright.get().getFullbrightManager().setAnimationDuration(settings.transitionDuration);
    }

    // TODO: can make this a reusable slider by providing a setValue strategy into the constructor if adding more sliders
    public void setValue(double value) {
        this.value = value / maxValue;
        updateMessage();
    }
}
