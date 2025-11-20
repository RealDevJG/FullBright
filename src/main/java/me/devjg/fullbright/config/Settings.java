package me.devjg.fullbright.config;

import net.minecraft.client.KeyMapping;

// These are only settings that are saved, others are saved inside their respective classes
public class Settings {
    public static KeyMapping fullbrightKeybind;

    public boolean chatNotifications;
    public boolean autoBrightness;
    public double transitionDuration;

    public static Settings defaults() {
        Settings settings = new Settings();

        settings.chatNotifications = true;
        settings.autoBrightness = false;
        settings.transitionDuration = 0.60;

        return settings;
    }

    public ValidationResult validOrSetDefaults() {
        ValidationResult status = ValidationResult.VALID_AND_UNCHANGED;

        if (transitionDuration < 0 || Double.isNaN(transitionDuration) || Double.isInfinite(transitionDuration)) {
            transitionDuration = 0.60;
            status = ValidationResult.FIXED_AN_OPTION_WITH_DEFAULTS;
        }

        return status;
    }
}
