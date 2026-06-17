package me.devjg.fullbright.common;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.net.URI;
import java.net.URISyntaxException;

public class Utils {
    public static double lerp(double a, double b, double t) {
        return a + (b - a) * t;
    }

    public static void addChatMessage(Component message) {
        Minecraft client = Minecraft.getInstance();

        client.execute(() -> {
            client.gui.hud.getChat().addClientSystemMessage(Constants.CHAT_PREFIX.copy().append(message));
        });
    }

    public static URI getUri(String uri) {
        try {
            return new URI(uri);
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static float speedInSlowDownSpeedOut(float t) {
        final float a = 0.6f;
        return (float)(t + (a / (2f * Math.PI)) * Math.sin(2f * Math.PI * t));
    }
}
