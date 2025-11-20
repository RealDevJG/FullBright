package me.devjg.fullbright.bootstraps;

import com.mojang.blaze3d.platform.InputConstants;
import me.devjg.fullbright.config.Settings;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

public class FullbrightKeybinding {
    public static void init() {
        KeyMapping.Category category = KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath("devjg", "mods"));
        Settings.fullbrightKeybind = new KeyMapping("devjg-fullbright.controls.cycleBrightnessKeyName", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, category);
        KeyBindingHelper.registerKeyBinding(Settings.fullbrightKeybind);
    }
}
