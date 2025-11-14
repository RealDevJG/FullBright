package me.devjg.fullbright.gui;

import com.mojang.brigadier.context.CommandContext;
import me.devjg.fullbright.Fullbright;
import me.devjg.fullbright.FullbrightHandler;
import me.devjg.fullbright.common.Constants;
import me.devjg.fullbright.common.Settings;
import me.devjg.fullbright.common.TransitionModeEnum;
import me.devjg.fullbright.common.Utils;
import me.devjg.fullbright.gui.components.FullbrightSlider;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.Style;
import org.joml.Matrix3x2fStack;

import java.net.URI;

@Environment(EnvType.CLIENT)
public class FullbrightScreen extends Screen {
    private static final int FONT_COLOUR = 0xAC829FFF;
    public static boolean show = false;

    public Button changeWithLightLevelButton;
    public Button notificationsButton;
    public Button discordButton;

    public FullbrightSlider transitionDurationSlider;

    public FullbrightScreen(Screen screen) {
        super(Component.literal("Fullbright"));
    }

    @Override
    public void init() {
        final int cornerButtonSizes = 100;
        final int centreButtonSizes = 150;

        transitionDurationSlider = new FullbrightSlider(this.width/2 - centreButtonSizes/2, this.height/2 - 9, centreButtonSizes, 20, "Transition Duration", 0.0, 5.0);
        transitionDurationSlider.setValue(Settings.transitionDuration);
        transitionDurationSlider.setTooltip(Tooltip.create(Component.literal("Choose how quickly you transition between brightness levels")));

        changeWithLightLevelButton = Button.builder(Component.literal("Change w/ Light Level: false"), this::onChangeWithLightLevelButton)
            .size(centreButtonSizes, 20)
            .pos(this.width/2 - centreButtonSizes/2, height/2 + 13)
            .tooltip(Tooltip.create(Component.literal("Enable this to automatically change brightness depending on light level")))
            .build();

        notificationsButton = Button.builder(notificationText(), this::onNotificationButton)
            .size(cornerButtonSizes, 20)
            .pos(width - cornerButtonSizes - 2, height - 44)
            .tooltip(Tooltip.create(Component.literal("Enable Fullbright notifications in chat")))
            .build();

        discordButton = Button.builder(Component.literal("Discord"), this::onDiscordButton)
            .size(cornerButtonSizes, 20)
            .pos(width - cornerButtonSizes - 2, height - 22)
            .tooltip(Tooltip.create(Component.literal("Click here to join the discord")))
            .build();

        addRenderableWidget(transitionDurationSlider);
        addRenderableWidget(changeWithLightLevelButton);
        addRenderableWidget(notificationsButton);
        addRenderableWidget(discordButton);
    }

    @Override
	public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
		super.render(context, mouseX, mouseY, delta);
        Matrix3x2fStack matrices = context.pose();

        matrices.pushMatrix();
        matrices.scale(2.0f, 2.0f);
        context.drawCenteredString(font, "The Future Of", width/4, 3, FONT_COLOUR);
        context.drawCenteredString(font, "Fullbright", width/4, 4 + font.lineHeight, FONT_COLOUR);
        matrices.popMatrix();

        final String modeString = getModeString();
        context.drawCenteredString(font, "Mode: " + modeString, width/2, height/2 - this.font.lineHeight*2 - 2, FONT_COLOUR);
	}

    private String getModeString() {
        FullbrightHandler fullbrightHandler = Fullbright.get().getFullbrightHandler();

        if (fullbrightHandler.getMode() == TransitionModeEnum.INSTANT_MODE)
            return "INSTANT";

        return "GRADUAL";
    }

    private void onNotificationButton(Button button) {
        Settings.chatNotifications = !Settings.chatNotifications;
        notificationsButton.setMessage(notificationText());
    }

    private void onDiscordButton(Button button) {
        URI discordUri = Utils.getUri(Constants.DISCORD_LINK);

        Component discordLink = Component.literal("§7§nClick here to join the Discord!")
            .setStyle(Style.EMPTY
                .withClickEvent(new ClickEvent.OpenUrl(discordUri))
                .withHoverEvent(new HoverEvent.ShowText(Component.literal(Constants.DISCORD_LINK))));

        Utils.addChatMessage(discordLink);
        onClose();
    }

    private void onChangeWithLightLevelButton(Button button) {

    }

    private static Component notificationText() {
        return Component.literal("Notifications: " + Settings.chatNotifications);
    }

    public static int openGui(CommandContext<FabricClientCommandSource> context) {
        show = true;
        return 1;
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (FullbrightScreen.show) {
                client.setScreen(new FullbrightScreen(null));
                show = false;
            }
        });
    }
}
