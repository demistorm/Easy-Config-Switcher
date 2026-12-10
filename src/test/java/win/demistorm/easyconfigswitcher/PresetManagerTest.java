package win.demistorm.easyconfigswitcher;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import win.demistorm.easyconfigswitcher.config.ModConfig;
import win.demistorm.easyconfigswitcher.config.Preset;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PresetManagerTest {

    private List<Preset> savedPresets;
    private int savedMaxPresets;

    @BeforeEach
    void saveConfigState() {
        savedPresets = new ArrayList<>(ModConfig.INSTANCE.presets);
        savedMaxPresets = ModConfig.INSTANCE.maxPresets;
        ModConfig.INSTANCE.presets.clear();
    }

    @AfterEach
    void restoreConfigState() {
        ModConfig.INSTANCE.presets.clear();
        ModConfig.INSTANCE.presets.addAll(savedPresets);
        ModConfig.INSTANCE.maxPresets = savedMaxPresets;
    }

    @Test
    void presetLimitFollowsConfigValue() {
        ModConfig.INSTANCE.presets.add(new Preset("one", 0));
        ModConfig.INSTANCE.presets.add(new Preset("two", 1));

        ModConfig.INSTANCE.maxPresets = 2;
        assertEquals("Maximum number of presets (2) reached", PresetManager.createPreset("three"));

        ModConfig.INSTANCE.maxPresets = 3;
        assertEquals(3, PresetManager.getMaxPresets());
    }
}
