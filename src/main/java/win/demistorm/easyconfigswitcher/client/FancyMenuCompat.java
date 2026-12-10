package win.demistorm.easyconfigswitcher.client;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;
import win.demistorm.easyconfigswitcher.EasyConfigSwitcher;
import win.demistorm.easyconfigswitcher.client.fancymenu.FancyMenuIntegration;

public final class FancyMenuCompat {

    private static final String UNIQUE_WIDGET_CLASS = "de.keksuccino.fancymenu.util.rendering.ui.widget.UniqueWidget";

    private static Boolean fancyMenuPresent;

    private FancyMenuCompat() {
    }

    public static boolean isFancyMenuPresent() {
        if (fancyMenuPresent == null) {
            try {
                Class.forName(UNIQUE_WIDGET_CLASS, false, FancyMenuCompat.class.getClassLoader());
                fancyMenuPresent = true;
            } catch (ClassNotFoundException e) {
                fancyMenuPresent = false;
            }
        }
        return fancyMenuPresent;
    }

    public static void init() {
        if (!isFancyMenuPresent()) {
            EasyConfigSwitcher.LOGGER.debug("FancyMenu not detected, skipping compat");
            return;
        }
        try {
            FancyMenuIntegration.register();
            EasyConfigSwitcher.LOGGER.info("FancyMenu detected, compat enabled");
        } catch (Throwable t) {
            EasyConfigSwitcher.LOGGER.error("Failed to set up FancyMenu compat", t);
        }
    }

    public static PresetButton createPresetButton(int x, int y, int width, int height, Component message,
                                                  PresetButton.OnPress onPress, String presetName) {
        if (isFancyMenuPresent()) {
            return FancyMenuIntegration.createPresetButton(x, y, width, height, message, onPress, presetName);
        }
        return new PresetButton(x, y, width, height, message, onPress);
    }

    public static StringWidget createLabel(int x, int y, int width, int height, Component message, Font font) {
        if (isFancyMenuPresent()) {
            return FancyMenuIntegration.createLabel(x, y, width, height, message, font);
        }
        //? if <=1.20.1 || (>=1.21.11 && <26) {
        return new StringWidget(x, y, width, height, message, font);
        //?} else {
        /*StringWidget label = new StringWidget(width, height, message, font);
        label.setX(x);
        label.setY(y);
        return label;
        *///?}
    }
}
