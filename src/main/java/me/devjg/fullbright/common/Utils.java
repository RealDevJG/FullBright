package me.devjg.fullbright.common;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.net.URI;
import java.net.URISyntaxException;

public class Utils {
    public static double getTransitionSpeed() {
        return 3.0 * Settings.transitionDuration / 500;
    }

    public static double lerp(double a, double b, double t) {
        return a * (b - a) * t;
    }

    // TODO: fix this mess of chat utils and just make addChatMessage() and make prefix static const
    public static void addChatMessage(String message) {
        Minecraft client = Minecraft.getInstance();

        client.execute(() -> {
            client.gui.getChat().addMessage(Component.literal(Constants.CHAT_PREFIX + message));
        });
    }

    public static void addChatMessage(Component message) {
        addChatMessage(message.toString());
    }

    public static URI getUri(String uri) {
        try {
            return new URI(uri);
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }
}
