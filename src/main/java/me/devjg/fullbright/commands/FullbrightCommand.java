package me.devjg.fullbright.commands;

import com.mojang.brigadier.CommandDispatcher;
import me.devjg.fullbright.gui.FullbrightScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

@Environment(EnvType.CLIENT)
public class FullbrightCommand {
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(
            ClientCommandManager.literal("fullbright")
                .executes(FullbrightScreen::openGui)

            // TODO: make this toggle fullbright instantly to max level?
            //    .then(ClientCommandManager.literal("toggle")
            //    .executes(context -> {
            //        Minecraft.getInstance().gui.getChat().addMessage(Component.literal("toggled"));
            //        return 1;
            //    }))
        );
    }
}
