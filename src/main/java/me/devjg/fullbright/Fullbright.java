package me.devjg.fullbright;

import me.devjg.fullbright.commands.FullbrightCommand;
import me.devjg.fullbright.gui.FullbrightScreen;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Fullbright implements ModInitializer {
	public static final String MOD_ID = "devjg-fullbright";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static Fullbright INSTANCE;
    private FullbrightManager fullbrightManager;

    @Override
    public void onInitialize() {
        LOGGER.info("Loading DevJG's FullBright Mod");

        INSTANCE = this;
        fullbrightManager = new FullbrightManager();

        FullbrightScreen.register();
        fullbrightManager.register();

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            FullbrightCommand.register(dispatcher);
        });

        // TODO: add lightmap overrides for texture pack users (maybe won't work with good performance with gradual brightness change feature)
//        ClientTickEvents.END_CLIENT_TICK.register(client -> {
//            if (!applied && client.player != null) {
//                client.gameRenderer.lightTexture().turnOnLightLayer();
//                applied = true;
//            }
//        });

        // TODO: preparation for saving mod settings as client closes to avoid constant writes for every slider change or fullbright toggle
//        ClientLifecycleEvents.CLIENT_STOPPING.register((client) -> {
//
//        });
    }

    public static Fullbright get() {
        return INSTANCE;
    }

    public FullbrightManager getFullbrightManager() {
        return fullbrightManager;
    }
}
