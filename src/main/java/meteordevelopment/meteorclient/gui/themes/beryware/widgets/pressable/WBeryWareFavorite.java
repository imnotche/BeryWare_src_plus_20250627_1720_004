package meteordevelopment.meteorclient.gui.themes.beryware.widgets.pressable;

import meteordevelopment.meteorclient.gui.themes.beryware.BeryWareWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WFavorite;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class WBeryWareFavorite extends WFavorite implements BeryWareWidget {
    public WBeryWareFavorite(boolean checked) {
        super(checked);
    }

    @Override
    protected Color getColor() {
        return theme().favoriteColor.get();
    }
}
