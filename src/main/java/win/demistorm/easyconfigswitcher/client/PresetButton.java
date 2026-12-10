package win.demistorm.easyconfigswitcher.client;

//? if >=1.21.11
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
//? if >=1.21.11
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;

public class PresetButton extends AbstractButton {

    public interface OnPress {
        void onPress(PresetButton button);
    }

    private final OnPress onPress;

    public PresetButton(int x, int y, int width, int height, Component message, OnPress onPress) {
        super(x, y, width, height, message);
        this.onPress = onPress;
    }

    //? if >=1.21.11 {
    @Override
    public void onPress(InputWithModifiers input) {
        if (this.onPress != null) {
            this.onPress.onPress(this);
        }
    }
    //?} else {
    /*@Override
    public void onPress() {
        if (this.onPress != null) {
            this.onPress.onPress(this);
        }
    }
    *///?}

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narration) {
        this.defaultButtonNarrationText(narration);
    }

    //? if >=1.21.11 {
    @Override
    protected void renderContents(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderDefaultSprite(guiGraphics);
        this.renderDefaultLabel(guiGraphics.textRendererForWidget(this, GuiGraphics.HoveredTextEffects.NONE));
    }
    //?}
}
