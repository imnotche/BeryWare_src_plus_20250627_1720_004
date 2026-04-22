package meteordevelopment.meteorclient.systems.modules.render;

import meteordevelopment.meteorclient.events.render.GetFovEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class Fov extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Integer> fov = sgGeneral.add(new IntSetting.Builder()
        .name("fov")
        .description("What the FOV should be.")
        .defaultValue(130)
        .range(0, 150)
        .sliderRange(0, 150)
        .build()
    );

    public Fov() {
        super(Categories.Render, "FOV", "Overrides the field of view.");
    }

    @EventHandler
    private void onFov(GetFovEvent event) {
        event.fov = fov.get();
    }
}