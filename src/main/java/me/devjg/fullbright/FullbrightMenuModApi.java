package me.devjg.fullbright;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.devjg.fullbright.gui.FullbrightScreen;

public class FullbrightMenuModApi implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return FullbrightScreen::new;
    }
}
