package me.devjg.fullbright.config;

import net.minecraft.client.KeyMapping;

// These are only settings that are saved, others are saved inside their respective classes
public class Settings {
    public static boolean chatNotifications = true;
    public static boolean changeWithLightLevel = true;
    public static double transitionDuration = 5.00;

//    private static KeyBindsList.CategoryEntry categoryEntry = new KeyBindsList.CategoryEntry(Component.literal("https://discord.gg/b35rQvS");
//    public static KeyMapping fullbrightKeybind = new KeyMapping("devjg-fullbright.controls.cycleBrightnessKeyName", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, KeyMapping.Category.MISC);

//    public Settings Default() {
//        return new Settings();
//    }

    public static KeyMapping fullbrightKeybind;
}
