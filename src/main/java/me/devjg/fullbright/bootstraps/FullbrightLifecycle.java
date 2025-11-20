package me.devjg.fullbright.bootstraps;

import me.devjg.fullbright.FullbrightManager;
import me.devjg.fullbright.gui.FullbrightScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

public class FullbrightLifecycle {
    public static void init(FullbrightManager fullbrightManager) {
        ClientLifecycleEvents.CLIENT_STARTED.register((client) -> {
            fullbrightManager.register();
            FullbrightScreen.register();

            fullbrightManager.onReady();
        });
    }
}
