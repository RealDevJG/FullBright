package me.devjg.fullbright;

import me.devjg.fullbright.commands.FullbrightCommand;
import me.devjg.fullbright.gui.FullbrightScreen;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Fullbright implements ModInitializer {
	public static final String MOD_ID = "devjg-fullbright";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static Fullbright INSTANCE;
    private FullbrightHandler fullbrightHandler;

    @Override
    public void onInitialize() {
        LOGGER.info("Loading DevJG's FullBright Mod");

        INSTANCE = this;
        fullbrightHandler = new FullbrightHandler();

        FullbrightScreen.register();
        fullbrightHandler.register();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            FullbrightCommand.register(dispatcher);
        });

//        ClientTickEvents.END_CLIENT_TICK.register(client -> {
//            if (!applied && client.player != null) {
//                client.gameRenderer.lightTexture().turnOnLightLayer();
//                applied = true;
//            }
//        });
    }

    public static Fullbright get() {
        return INSTANCE;
    }

    public FullbrightHandler getFullbrightHandler() {
        return fullbrightHandler;
    }
}
