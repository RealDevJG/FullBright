package me.devjg.fullbright;

import me.devjg.fullbright.bootstraps.FullbrightCommands;
import me.devjg.fullbright.bootstraps.FullbrightKeybinding;
import me.devjg.fullbright.bootstraps.FullbrightLifecycle;
import me.devjg.fullbright.common.Constants;
import me.devjg.fullbright.config.Config;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Fullbright implements ModInitializer {
	public static final String MOD_ID = "devjg-fullbright";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static Fullbright INSTANCE;

    private FullbrightManager fullbrightManager;
    private Config config;

    @Override
    public void onInitialize() {
        LOGGER.info("Loading DevJG's FullBright Mod");

        INSTANCE = this;
        initConfig();
        initManager();

        FullbrightCommands.init();
        FullbrightKeybinding.init();
        FullbrightLifecycle.init(fullbrightManager);
    }

    private void initConfig() {
        config = new Config(Constants.CONFIG_PATH);
    }

    private void initManager() {
        fullbrightManager = new FullbrightManager();
    }

    public static Fullbright get() {
        return INSTANCE;
    }

    public FullbrightManager getFullbrightManager() {
        return fullbrightManager;
    }

    public Config getConfig() {
        return config;
    }
}
