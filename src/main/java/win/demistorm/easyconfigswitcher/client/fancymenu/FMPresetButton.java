package win.demistorm.easyconfigswitcher.client.fancymenu;

import de.keksuccino.fancymenu.util.rendering.ui.widget.UniqueWidget;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.network.chat.Component;
import win.demistorm.easyconfigswitcher.client.PresetButton;

import java.util.Locale;

public class FMPresetButton extends PresetButton implements UniqueWidget {

    private final String widgetIdentifier;
    private String identifierOverride;

    public FMPresetButton(int x, int y, int width, int height, Component message, OnPress onPress, String presetName) {
        super(x, y, width, height, message, onPress);
        this.widgetIdentifier = "ecs_preset_" + presetName.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_-]", "_");
    }

    @Override
    public String getWidgetIdentifierFancyMenu() {
        return identifierOverride != null ? identifierOverride : widgetIdentifier;
    }

    @Override
    public AbstractWidget setWidgetIdentifierFancyMenu(String identifier) {
        this.identifierOverride = identifier;
        return this;
    }
}
