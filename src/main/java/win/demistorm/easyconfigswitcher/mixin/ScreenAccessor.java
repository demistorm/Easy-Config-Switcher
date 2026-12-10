package win.demistorm.easyconfigswitcher.mixin;

//? if >=26.4
//import net.minecraft.client.gui.components.events.GuiEventListener;
//? if >=26.4
//import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Screen.class)
public interface ScreenAccessor {

    //? if <26.4 {
    @Invoker("addRenderableOnly")
    <T extends Renderable> T invokeAddRenderable(T renderable);
    //?} else {
    /*@Invoker("addRenderableWidget")
    <T extends GuiEventListener & Renderable & NarratableEntry> T invokeAddRenderable(T widget);
    *///?}
}
