package me.devjg.fullbright.config;

import me.devjg.fullbright.common.Constants;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Properties;

public class Config {
    private final Properties properties = new Properties();
    private final Settings settings;
    private final Path path;

    public Config(Path path) {
        this.path = path;
        this.settings = Settings.defaults();
        load();
    }

    private void load() {
        try (InputStream inputStream = Files.newInputStream(path)) {
            properties.load(inputStream);

            settings.autoBrightness = parseBool(properties.getProperty(Constants.CONFIG_AUTO_BRIGHTNESS_KEY), settings.autoBrightness);
            settings.chatNotifications = parseBool(properties.getProperty(Constants.CONFIG_CHAT_NOTIFICATIONS_KEY), settings.chatNotifications);
            settings.transitionDuration = parseDouble(properties.getProperty(Constants.CONFIG_TRANSITION_DURATION_KEY), settings.transitionDuration);

            if (settings.validOrSetDefaults() != ValidationResult.VALID_AND_UNCHANGED)
                save();
        } catch (IOException e) {
            save();
        }
    }

    public void save() {
        try {
            Files.createDirectories(path.getParent());

            try (OutputStream outputStream = Files.newOutputStream(path)) {
                properties.setProperty(Constants.CONFIG_AUTO_BRIGHTNESS_KEY, String.valueOf(settings.autoBrightness));
                properties.setProperty(Constants.CONFIG_CHAT_NOTIFICATIONS_KEY, String.valueOf(settings.chatNotifications));
                properties.setProperty(Constants.CONFIG_TRANSITION_DURATION_KEY, String.valueOf(settings.transitionDuration));

                properties.store(outputStream, "Fullbright Settings");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static double parseDouble(String property, double def) {
        try {
            return Double.parseDouble(property);
        } catch (NumberFormatException | NullPointerException e) {
            return def;
        }
    }

    private static boolean parseBool(String property, boolean def) {
        if (property == null)
            return def;

        return switch (property.toLowerCase(Locale.ROOT)) {
            case "true" -> true;
            case "false" -> false;
            default -> def;
        };
    }

    public Settings getSettings() {
        return settings;
    }
}
