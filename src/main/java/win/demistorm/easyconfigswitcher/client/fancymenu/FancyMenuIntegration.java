package win.demistorm.easyconfigswitcher.client.fancymenu;

import de.keksuccino.fancymenu.customization.action.ActionRegistry;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;
import win.demistorm.easyconfigswitcher.client.PresetButton;

public final class FancyMenuIntegration {

    private FancyMenuIntegration() {
    }

    public static void register() {
        ActionRegistry.register(new ApplyPresetAction());
    }

    public static PresetButton createPresetButton(int x, int y, int width, int height, Component message,
                                                  PresetButton.OnPress onPress, String presetName) {
        return new FMPresetButton(x, y, width, height, message, onPress, presetName);
    }

    public static StringWidget createLabel(int x, int y, int width, int height, Component message, Font font) {
        return new FMLabelWidget(x, y, width, height, message, font);
    }
}
