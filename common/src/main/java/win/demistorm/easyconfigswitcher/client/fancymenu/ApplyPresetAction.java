package win.demistorm.easyconfigswitcher.client.fancymenu;

import de.keksuccino.fancymenu.customization.action.Action;
import net.minecraft.network.chat.Component;
import win.demistorm.easyconfigswitcher.EasyConfigSwitcher;
import win.demistorm.easyconfigswitcher.client.PresetApplier;
import win.demistorm.easyconfigswitcher.config.ModConfig;

public class ApplyPresetAction extends Action {

    public ApplyPresetAction() {
        super("ecs_apply_preset");
    }

    @Override
    public boolean hasValue() {
        return true;
    }

    @Override
    public void execute(String value) {
        if (value == null || value.isBlank()) {
            EasyConfigSwitcher.LOGGER.warn("ecs_apply_preset action called without a preset name");
            return;
        }
        PresetApplier.applyAndShutdown(value.trim());
    }

    @Override
    public Component getDisplayName() {
        return Component.literal("Apply ECS Preset");
    }

    @Override
    public Component getDescription() {
        return Component.literal("Applies an Easy Config Switcher preset. The game will shutdown and the preset gets applied on the next launch.");
    }

    @Override
    public Component getValueDisplayName() {
        return Component.literal("Preset name");
    }

    @Override
    public String getValuePreset() {
        String current = ModConfig.getCurrentPreset();
        return current != null ? current : "";
    }
}
