package meteordevelopment.meteorclient.systems.modules.player;

import meteordevelopment.meteorclient.events.entity.player.StartBreakingBlockEvent; 
import meteordevelopment.meteorclient.events.render.Render3DEvent; 
import meteordevelopment.meteorclient.renderer.ShapeMode; 
import meteordevelopment.meteorclient.settings.*; 
import meteordevelopment.meteorclient.systems.modules.Categories; 
import meteordevelopment.meteorclient.systems.modules.Module; 
import meteordevelopment.meteorclient.utils.player.InvUtils; 
import meteordevelopment.meteorclient.utils.player.FindItemResult; 
import meteordevelopment.meteorclient.utils.render.color.SettingColor; 
import meteordevelopment.meteorclient.utils.render.color.Color; 
import meteordevelopment.orbit.EventHandler; 
import net.minecraft.block.Blocks; 
import net.minecraft.item.Items; 
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket; 
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket; 
import net.minecraft.util.math.BlockPos; 
import net.minecraft.util.math.Direction;

public class SpeedMine extends Module { 
    private final SettingGroup sgMine = settings.createGroup("Mine"); 
    private final SettingGroup sgRender = settings.createGroup("Render");

    // Mine
    private final Setting<MineMode> mineMode = sgMine.add(new EnumSetting.Builder<MineMode>()
        .name("mode")
        .description("Which mining method to use")
       .defaultValue(MineMode.Packet)
       .build());

    private final Setting<SwapMode> swapMode = sgMine.add(new EnumSetting.Builder<SwapMode>()
       .name("swap-mode")
        .description("Which swap mode to use")
        .defaultValue(SwapMode.Normal)
        .visible(() -> mineMode.get() == MineMode.Packet)
        .build());

    private final Setting<Boolean> swapBack = sgMine.add(new BoolSetting.Builder()
       .name("swap-back")
       .description("Switch back to original slot after mining.")
       .defaultValue(false)
       .visible(() -> mineMode.get() == MineMode.Packet && swapMode.get() == SwapMode.Normal)
       .build());

    private final Setting<Boolean> doubleMine = sgMine.add(new BoolSetting.Builder()
        .name("double-mine")
        .description("Try to mine two blocks at once.")
        .defaultValue(true)
        .visible(() -> mineMode.get() == MineMode.Packet)
        .build());

    // Render
    private final Setting<Boolean> render = sgRender.add(new BoolSetting.Builder()
        .name("render")
        .defaultValue(true)
        .build());

    private enum MineMode {
        Packet,
        damage
    }

    private enum SwapMode {
        Normal,
       Silent,
        NewGrim
    }

    private BlockPos currentPos = null;

    public SpeedMine() {
        super(Categories.Player, "speed-mine", "Allows you to quickly mine blocks.");
    }

    @EventHandler
    private void onStartBreaking(StartBreakingBlockEvent event) {
        if (mineMode.get() != MineMode.Packet) return;

        currentPos = event.blockPos;
        Direction direction = event.direction;

        FindItemResult pick = InvUtils.findInHotbar(Items.NETHERITE_PICKAXE);

        if (!pick.found()) return;

        int originalSlot = mc.player.getInventory().selectedSlot;

        Runnable sendPackets = () -> {
            mc.player.networkHandler.sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, currentPos, direction));
            mc.player.networkHandler.sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, currentPos, direction));

            if (doubleMine.get()) {
              BlockPos below = currentPos.down();
                if (!mc.world.getBlockState(below).isAir()) {
                  mc.player.networkHandler.sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, below, direction));
                  mc.player.networkHandler.sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, below, direction));
                }
            }
        };

      switch (swapMode.get()) {
          case Normal -> {
              mc.player.getInventory().selectedSlot = pick.slot();
              sendPackets.run();
              if (swapBack.get()) mc.player.getInventory().selectedSlot = originalSlot;
          }
          case NewGrim -> {
              mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(pick.slot()));
              sendPackets.run();
              mc.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(originalSlot));
          }
      }
       event.cancel();
    }
}

