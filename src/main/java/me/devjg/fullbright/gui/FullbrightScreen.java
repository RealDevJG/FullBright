package me.devjg.fullbright.gui;

import com.mojang.brigadier.context.CommandContext;
import me.devjg.fullbright.Fullbright;
import me.devjg.fullbright.FullbrightManager;
import me.devjg.fullbright.common.Constants;
import me.devjg.fullbright.common.Utils;
import me.devjg.fullbright.config.Config;
import me.devjg.fullbright.config.Settings;
import me.devjg.fullbright.gui.components.TransitionDurationSlider;
import me.devjg.fullbright.strategies.AutoBrightness;
import me.devjg.fullbright.strategies.ManualBrightness;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.NonNull;

import java.net.URI;

@Environment(EnvType.CLIENT)
public class FullbrightScreen extends Screen {
    public static boolean show = false;
    private static final int FONT_COLOUR = 0xAC829FFF;

    private final Screen parent;
    private final Config config;
    private final Settings settings;

    public Button autoBrightnessButton;
    public Button notificationsButton;
    public Button discordButton;

    public TransitionDurationSlider transitionDurationSlider;

    public FullbrightScreen(Screen parent) {
        super(Component.literal("DevJG's Fullbright"));
        this.parent = parent;

        config = Fullbright.get().getConfig();
        settings = config.getSettings();
    }

    @Override
    public void init() {
        final int cornerButtonSizes = 100;
        final int centreButtonSizes = 150;

        transitionDurationSlider = new TransitionDurationSlider(this.width/2 - centreButtonSizes/2, this.height/2 - 20, centreButtonSizes, 20, "devjg-fullbright.text.transitionDurationSlider", 0.0, 6.0);
        transitionDurationSlider.setTooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.transitionDurationSlider")));

        autoBrightnessButton = Button.builder(getAutoBrightnessText(settings.autoBrightness), this::onAutoBrightnessButton)
            .size(centreButtonSizes, 20)
            .pos(this.width/2 - centreButtonSizes/2, height/2 + 2)
            .tooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.autoBrightnessButton")))
            .build();

        notificationsButton = Button.builder(getNotificationText(settings.chatNotifications), this::onNotificationButton)
            .size(cornerButtonSizes, 20)
            .pos(width - cornerButtonSizes - 2, height - 44)
            .tooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.chatNotificationsButton")))
            .build();

        discordButton = Button.builder(Component.translatable("devjg-fullbright.text.discordButton"), this::onDiscordButton)
            .size(cornerButtonSizes, 20)
            .pos(width - cornerButtonSizes - 2, height - 22)
            .tooltip(Tooltip.create(Component.translatable("devjg-fullbright.tooltip.discordButton")))
            .build();

        addRenderableWidget(transitionDurationSlider);
        addRenderableWidget(autoBrightnessButton);
        addRenderableWidget(notificationsButton);
        addRenderableWidget(discordButton);
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);
        Matrix3x2fStack matrices = graphics.pose();

        matrices.pushMatrix();
        matrices.scale(2.0f, 2.0f);
        graphics.centeredText(font, "The Future Of", width/4, 3, FONT_COLOUR);
        graphics.centeredText(font, "Fullbright", width/4, 4 + font.lineHeight, FONT_COLOUR);
        matrices.popMatrix();
    }

    @Override
    public void onClose() {
        config.save();

        if (parent != null)
            Minecraft.getInstance().gui.setScreen(parent);
        else
            super.onClose();
    }

    private void onNotificationButton(Button button) {
        settings.chatNotifications = !settings.chatNotifications;
        notificationsButton.setMessage(getNotificationText(settings.chatNotifications));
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

    private void onAutoBrightnessButton(Button button) {
        settings.autoBrightness = !settings.autoBrightness;
        autoBrightnessButton.setMessage(getAutoBrightnessText(settings.autoBrightness));

        FullbrightManager fullbrightManager = Fullbright.get().getFullbrightManager();

        if (settings.autoBrightness)
            fullbrightManager.setStrategy(AutoBrightness::new);
        else
            fullbrightManager.setStrategy(ManualBrightness::new);
    }

    private static Component getAutoBrightnessText(boolean value) {
        return Component.translatable("devjg-fullbright.text.autoBrightnessButton", value);
    }

    private static Component getNotificationText(boolean value) {
        return Component.translatable("devjg-fullbright.text.chatNotificationsButton", value);
    }

    public static int openGui(CommandContext<FabricClientCommandSource> context) {
        show = true;
        return 1;
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (FullbrightScreen.show) {
                client.gui.setScreen(new FullbrightScreen(null));
                show = false;
            }
        });
    }
}
