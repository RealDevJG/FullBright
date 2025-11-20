package me.devjg.fullbright.common;

import net.minecraft.network.chat.Component;

import java.nio.file.Path;

public class Constants {
    public static final Component DISCORD_LINK = Component.literal("https://discord.gg/b35rQvS");
    protected static final Component CHAT_PREFIX = Component.literal("§7[§eFullbright§7]§r ");

    public static final Path CONFIG_PATH = Path.of("config/devjg/devjg-fullbright.properties");
    public static final String CONFIG_AUTO_BRIGHTNESS_KEY = "autoBrightness";
    public static final String CONFIG_CHAT_NOTIFICATIONS_KEY = "chatNotifications";
    public static final String CONFIG_TRANSITION_DURATION_KEY = "transitionDuration";
}
