package me.devjg.fullbright.gui;

import com.mojang.brigadier.context.CommandContext;
import me.devjg.fullbright.common.Constants;
import me.devjg.fullbright.common.Settings;
import me.devjg.fullbright.common.Utils;
import me.devjg.fullbright.gui.components.TransitionDurationSlider;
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
import org.joml.Matrix3x2fStack;

import java.net.URI;

@Environment(EnvType.CLIENT)
public class FullbrightScreen extends Screen {
    private static final int FONT_COLOUR = 0xAC829FFF;
    public static boolean show = false;

    public Button changeWithLightLevelButton;
    public Button notificationsButton;
    public Button discordButton;

    public TransitionDurationSlider transitionDurationSlider;

    public FullbrightScreen(Screen screen) {
        super(Component.literal("DevJG's Fullbright"));
    }

    @Override
    public void init() {
        final int cornerButtonSizes = 100;
        final int centreButtonSizes = 150;

        transitionDurationSlider = new TransitionDurationSlider(this.width/2 - centreButtonSizes/2, this.height/2 - 20, centreButtonSizes, 20, "devjg-fullbright.text.durationSlider", 0.0, 5.0);
        transitionDurationSlider.setValue(Settings.transitionDuration);
        transitionDurationSlider.setTooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.transitionDurationSlider")));

        changeWithLightLevelButton = Button.builder(Component.translatable("devjg-fullbright.text.changeWithLightLevelButton", "false"), this::onChangeWithLightLevelButton)
            .size(centreButtonSizes, 20)
            .pos(this.width/2 - centreButtonSizes/2, height/2 + 2)
            .tooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.changeWithLightLevelButton")))
            .build();

        notificationsButton = Button.builder(getNotificationText(), this::onNotificationButton)
            .size(cornerButtonSizes, 20)
            .pos(width - cornerButtonSizes - 2, height - 44)
            .tooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.notificationsButton")))
            .build();

        discordButton = Button.builder(Component.translatable("devjg-fullbright.text.discord"), this::onDiscordButton)
            .size(cornerButtonSizes, 20)
            .pos(width - cornerButtonSizes - 2, height - 22)
            .tooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.discordButton")))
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
    }

    private void onNotificationButton(Button button) {
        Settings.chatNotifications = !Settings.chatNotifications;
        notificationsButton.setMessage(getNotificationText());
    }

    private void onDiscordButton(Button button) {
        URI discordUri = Utils.getUri(Constants.DISCORD_LINK.getString());

        Component discordLink = Component.translatable("devjg-fullbright.chat.discordMessage")
            .withStyle(style -> style
                .withClickEvent(new ClickEvent.OpenUrl(discordUri))
                .withHoverEvent(new HoverEvent.ShowText(Constants.DISCORD_LINK))
            );

        Utils.addChatMessage(discordLink);
        onClose();
    }

    private void onChangeWithLightLevelButton(Button button) {

    }

    private static Component getNotificationText() {
        return Component.translatable("devjg-fullbright.text.chatNotificationsButton", Settings.chatNotifications);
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
