package me.devjg.fullbright.common;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

// General settings only, others are saved inside their respective classes
public class Settings {
    public static boolean chatNotifications = true;

    // Fullbright settings
    // TODO MOVE MAYBE?
    public static double transitionDuration = 0;

    public static KeyMapping fullbrightKeybind = new KeyMapping("devjg-fullbright.controls.cycleBrightnessKeyName", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, "https://discord.gg/b35rQvS");
}
