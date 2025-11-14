package me.devjg.fullbright.gui.components;

import me.devjg.fullbright.common.Settings;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public class FullbrightSlider extends AbstractSliderButton {
    private final String message;
    private final double maxValue;

    public FullbrightSlider(int x, int y, int width, int height, String message, double value, double maxValue) {
        super(x, y, width, height, Component.literal(message), value);
        this.message = message;
        this.maxValue = maxValue;

        setMessage(createMessage());
    }

    private Component createMessage() {
        return Component.literal(message + ": " + String.format("%.2f", value));
    }

    @Override
    public void updateMessage() {
        setMessage(createMessage());
    }

    @Override
    protected void applyValue() {
        Settings.transitionDuration = value * maxValue;
    }

    public void setValue(double value) {
        this.value = value / maxValue;
        updateMessage();
    }
}
