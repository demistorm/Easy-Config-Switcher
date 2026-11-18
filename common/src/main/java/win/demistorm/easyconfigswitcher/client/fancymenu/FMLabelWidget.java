package win.demistorm.easyconfigswitcher.client.fancymenu;

import de.keksuccino.fancymenu.util.rendering.ui.widget.UniqueWidget;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.network.chat.Component;

public class FMLabelWidget extends StringWidget implements UniqueWidget {

    private String identifierOverride;

    public FMLabelWidget(int x, int y, int width, int height, Component message, Font font) {
        super(x, y, width, height, message, font);
    }

    @Override
    public String getWidgetIdentifierFancyMenu() {
        return identifierOverride != null ? identifierOverride : "ecs_preset_label";
    }

    @Override
    public AbstractWidget setWidgetIdentifierFancyMenu(String identifier) {
        this.identifierOverride = identifier;
        return this;
    }
}
