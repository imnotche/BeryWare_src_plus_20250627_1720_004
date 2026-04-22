package meteordevelopment.meteorclient.systems.modules.client;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class Rotation extends Module {
    public Rotation() {
        super(Categories.Client, "rotation", "test module");
    }
    
    @EventHandler
    public void onTick(TickEvent.Pre event) {
        if (!this.isActive()) toggle();
    }
}