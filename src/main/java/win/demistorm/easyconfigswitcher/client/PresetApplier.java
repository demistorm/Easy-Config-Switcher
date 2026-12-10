package win.demistorm.easyconfigswitcher.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.network.chat.Component;
import win.demistorm.easyconfigswitcher.EasyConfigSwitcher;
import win.demistorm.easyconfigswitcher.PresetManager;

public final class PresetApplier {

    private static final String SHUTDOWN_PREFIX = "SHUTDOWN:";

    private PresetApplier() {
    }

    public static boolean applyAndShutdown(String presetName) {
        String result = PresetManager.applyOnRestart(presetName);
        if (result.startsWith(SHUTDOWN_PREFIX)) {
            String message = result.substring(SHUTDOWN_PREFIX.length());
            EasyConfigSwitcher.LOGGER.info("Shutting down game: {}", message);
            Minecraft.getInstance().stop();
            return true;
        }
        EasyConfigSwitcher.LOGGER.warn("Failed to apply preset '{}': {}", presetName, result);
        showFailureToast(presetName);
        return false;
    }

    private static void showFailureToast(String presetName) {
        Minecraft mc = Minecraft.getInstance();
        Component title = Component.literal("Easy Config Switcher");
        String name = presetName != null ? " '" + presetName + "'" : "";
        Component body = Component.literal("Failed to apply preset" + name + ", check the log for details");
        mc.getToastManager().addToast(SystemToast.multiline(mc, SystemToast.SystemToastId.PERIODIC_NOTIFICATION, title, body));
    }
}
