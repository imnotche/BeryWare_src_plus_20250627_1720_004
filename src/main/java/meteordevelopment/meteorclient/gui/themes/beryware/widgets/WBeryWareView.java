package meteordevelopment.meteorclient.gui.themes.beryware.widgets;

import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.themes.beryware.BeryWareWidget;
import meteordevelopment.meteorclient.gui.widgets.containers.WView;

public class WBeryWareView extends WView implements BeryWareWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        if (canScroll && hasScrollBar) {
            renderer.quad(handleX(), handleY(), handleWidth(), handleHeight(), theme().scrollbarColor.get(handlePressed, handleMouseOver));
        }
    }
}
