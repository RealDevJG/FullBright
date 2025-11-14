package me.devjg.fullbright;

import com.llamalad7.mixinextras.lib.apache.commons.tuple.Pair;
import me.devjg.fullbright.common.Settings;
import me.devjg.fullbright.common.TransitionModeEnum;
import me.devjg.fullbright.common.Utils;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.Minecraft;

import java.util.List;

public class FullbrightHandler {
    private static final Minecraft CLIENT = Minecraft.getInstance();

    private static final Pair<String, Double> DIMMEST = Pair.of("§4DIMMEST", 0.0);
    private static final Pair<String, Double> DIM = Pair.of("§cDIM", 0.5);
    private static final Pair<String, Double> BRIGHT = Pair.of("§eBRIGHT", 1.0);
    private static final Pair<String, Double> BRIGHTEST = Pair.of("§aBRIGHTEST", 15.0);
    private static final List<Pair<String, Double>> levels = List.of(DIMMEST, DIM, BRIGHT, BRIGHTEST);

    private boolean shouldIncrement;
    private int currentLevel = 0;

    private Pair<String, Double> getCurrentLevel() {
        return levels.get(currentLevel);
    }

    private void setNextLevel() {
        currentLevel = (currentLevel + 1) % levels.size();
    }

    private Pair<String, Double> getNextLevel() {
        setNextLevel();
        return levels.get(currentLevel);
    }

    private void instantChange(double toLevel) {
        CLIENT.options.gamma().set(toLevel);

        // TODO: fix this not saving past the default slider limit (brightest mode)
        CLIENT.options.save();
    }

    public TransitionModeEnum getMode() {
        if (Utils.getTransitionSpeed() == 0)
            return TransitionModeEnum.INSTANT_MODE;

        return TransitionModeEnum.GRADUAL_MODE;
    }

    private void keyPressed() {
        final TransitionModeEnum currentMode = getMode();

        if (currentMode == TransitionModeEnum.INSTANT_MODE)
            instantChange(getNextLevel().getValue());
        else if (currentMode == TransitionModeEnum.GRADUAL_MODE)
            shouldIncrement = true;

        if (Settings.chatNotifications)
            Utils.addChatMessage("§7set to " + getCurrentLevel().getKey());
    }

    private void graduallyChange() {
        double value = Utils.lerp(CLIENT.options.gamma().get(), getNextLevel().getValue(), Utils.getTransitionSpeed());
        CLIENT.options.gamma().set(value);

        if (CLIENT.options.gamma().get().doubleValue() == getNextLevel().getValue().doubleValue()) {
            shouldIncrement = false;
            CLIENT.options.save();
            setNextLevel();
        }
    }

    public void register() {
        KeyBindingHelper.registerKeyBinding(Settings.fullbrightKeybind);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (shouldIncrement)
                graduallyChange();
            else if (Settings.fullbrightKeybind.consumeClick())
                keyPressed();
        });
    }
}
