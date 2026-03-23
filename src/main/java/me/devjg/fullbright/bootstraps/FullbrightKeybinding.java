package me.devjg.fullbright.bootstraps;

import com.mojang.blaze3d.platform.InputConstants;
import me.devjg.fullbright.config.Settings;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class FullbrightKeybinding {
    public static void init() {
        KeyMapping.Category category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath("devjg", "mods"));
        Settings.fullbrightKeybind = new KeyMapping("devjg-fullbright.controls.cycleBrightnessKeyName", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_B, category);
        KeyMappingHelper.registerKeyMapping(Settings.fullbrightKeybind);
    }
}
