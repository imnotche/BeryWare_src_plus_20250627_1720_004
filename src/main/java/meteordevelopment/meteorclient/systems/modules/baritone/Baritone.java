package meteordevelopment.meteorclient.systems.modules.baritone;

import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.gui.widgets.pressable.WButton;
import meteordevelopment.meteorclient.gui.widgets.containers.WVerticalList;
import net.minecraft.util.Util;

public class Baritone extends Module {
    public Baritone() {
        super(Categories.Baritone, "baritone", "You need the Baritone Mod to use this category.");
    }

    @Override
    public WWidget getWidget(GuiTheme theme) {
        WVerticalList list = theme.verticalList();
        
        
        WButton join = theme.button("First, Click to join the BeryWare Discord");
        join.action = () -> Util.getOperatingSystem().open("https://discord.gg/yDBHkFu8NP");
        list.add(join);

        
        WButton download = theme.button("Second, Click to download Baritone Mod");
        download.action = () -> Util.getOperatingSystem().open("https://discord.com/channels/1380907904290390096/1385582571391291565/1385582991862136974");
        list.add(download);

        return list;
    }
}