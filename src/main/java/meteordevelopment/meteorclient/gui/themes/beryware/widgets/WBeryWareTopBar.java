package meteordevelopment.meteorclient.gui.themes.beryware.widgets;

import meteordevelopment.meteorclient.gui.themes.beryware.BeryWareWidget;
import meteordevelopment.meteorclient.gui.widgets.WTopBar;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class WBeryWareTopBar extends WTopBar implements BeryWareWidget {
    @Override
    protected Color getButtonColor(boolean pressed, boolean hovered) {
        return theme().backgroundColor.get(pressed, hovered);
    }

    @Override
    protected Color getNameColor() {
        return theme().textColor.get();
    }
}
