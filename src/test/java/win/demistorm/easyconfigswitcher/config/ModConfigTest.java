package win.demistorm.easyconfigswitcher.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModConfigTest {

    @Test
    void configWithoutMaxPresetsUsesDefault() {
        assertEquals(10, ModConfig.parse("{\"titleLabel\": \"Custom\"}").maxPresets);
        assertEquals(10, ModConfig.parse("{}").maxPresets);
        assertEquals(10, ModConfig.parse("null").maxPresets);
    }

    @Test
    void configuredMaxPresetsIsKept() {
        assertEquals(25, ModConfig.parse("{\"maxPresets\": 25}").maxPresets);
        assertEquals(1, ModConfig.parse("{\"maxPresets\": 1}").maxPresets);
    }

    @Test
    void nonPositiveMaxPresetsFallsBackToDefault() {
        assertEquals(10, ModConfig.parse("{\"maxPresets\": 0}").maxPresets);
        assertEquals(10, ModConfig.parse("{\"maxPresets\": -3}").maxPresets);
    }

    @Test
    void savedConfigExposesMaxPresets() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String json = gson.toJson(new ModConfig.Data(), ModConfig.Data.class);

        assertTrue(json.contains("\"maxPresets\": 10"));
    }
}
