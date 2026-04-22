package meteordevelopment.meteorclient.systems.modules.player;

import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class AutoSlot extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<Item> item = sgGeneral.add(new ItemSetting.Builder()
        .name("item")
        .description("Item to keep in selected slot.")
        .defaultValue(Items.TOTEM_OF_UNDYING)
        .build()
    );

    private final Setting<Integer> slot = sgGeneral.add(new IntSetting.Builder()
        .name("slot")
        .description("Hotbar slot to place the item in.")
        .defaultValue(0)
        .min(0)
        .max(8)
        .sliderMax(8)
        .build()
    );

    private final Setting<Integer> delay = sgGeneral.add(new IntSetting.Builder()
        .name("delay")
        .description("Delay in ticks between checks.")
        .defaultValue(5)
        .min(1)
        .sliderMax(20)
        .build()
    );

    private int ticks;

    public AutoSlot() {
        super(Categories.Player, "auto-slot", "Keeps a specific item in the specified hotbar slot.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.player.getInventory() == null) return;

        if (ticks++ < delay.get()) return;
        ticks = 0;

        if (mc.player.getInventory().getStack(slot.get()).getItem() == item.get()) return;

        int invSlot = InvUtils.find(item.get()).slot();

        if (invSlot != -1) {
            InvUtils.move().from(invSlot).to(slot.get());
        }
    }
}