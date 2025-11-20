package me.devjg.fullbright.bootstraps;

import me.devjg.fullbright.commands.FullbrightCommand;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public class FullbrightCommands {
    public static void init() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            FullbrightCommand.register(dispatcher);
        });
    }
}
