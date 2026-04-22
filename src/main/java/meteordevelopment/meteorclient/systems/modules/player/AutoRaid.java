package meteordevelopment.meteorclient.systems.modules.player;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.modules.Categories;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.systems.modules.combat.AutoAnvil;
import meteordevelopment.meteorclient.systems.modules.combat.AnchorAura;
import meteordevelopment.meteorclient.systems.modules.combat.BedAura;
import meteordevelopment.meteorclient.systems.modules.combat.KillAura;
import meteordevelopment.meteorclient.pathing.PathManagers;
import meteordevelopment.meteorclient.utils.Utils;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AutoRaid extends Module {
    private static final Class<? extends Module>[] AURAS = new Class[] { AutoAnvil.class, KillAura.class, AnchorAura.class, BedAura.class };
    
    private final SettingGroup sgDrink = settings.createGroup("Drink");
    private final SettingGroup sgBaritone = settings.createGroup("Baritone");
    private final SettingGroup sgMisc = settings.createGroup("Misc");
    
    private final Setting<BlockPos> drinkPos = sgDrink.add(
        new BlockPosSetting.Builder()
            .name("drink-ominous-bottle-pos")
            .description("Where drink ominous bottle")
            .defaultValue(BlockPos.ORIGIN)
            .build());
    
    private final Setting<Boolean> stopBadOmen = sgDrink.add(new BoolSetting.Builder()
            .name("stop-bad-omen")
            .defaultValue(false)
            .build());
    
    private final Setting<Boolean> swap = sgDrink.add(new BoolSetting.Builder()
            .name("swap")
            .description("Do you swap Bad Omen Bottle?")
            .defaultValue(false)
            .build());
    
    private final Setting<Boolean> pauseBaritone = sgBaritone.add(new BoolSetting.Builder()
            .name("pause-baritone")
            .defaultValue(true)
            .build());
    
    private final Setting<Boolean> pauseAuras = sgMisc.add(new BoolSetting.Builder()
           .name("pause-auras")
           .defaultValue(false)
           .build());
    
    private final Setting<Boolean> drinkInfo = sgMisc.add(new BoolSetting.Builder()
            .name("drink-info")
            .description("Do you want drinking maeesage?")
            .defaultValue(true)
            .build());
    
    private boolean drinking;
    private int slot, prevSlot;
    private final List<Class<? extends Module>> wasAura = new ArrayList<>();
    private boolean wasBaritone;
    
    private long startTime = 0;
    private boolean executed = false;
    
    public AutoRaid() {
        super(Categories.Player, "auto-raid", "Automatically perform raid farming.");
    }
    @Override
    public void onActivate() {
        startTime = System.currentTimeMillis();
        executed = false;
    }
    
    @Override
    public void onDeactivate() {
        if (drinking) stopEating();
    }
    
    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (mc.player == null) return;

        BlockPos pos = mc.player.getBlockPos();

        boolean hasBadOmen = mc.player.hasStatusEffect(StatusEffects.BAD_OMEN);

        if (!drinking && pos.equals(drinkPos.get()) && !hasBadOmen) {
            drinking = true;
            swapBottle();
        }
        
        if (stopBadOmen.get()) {
            if (drinking && hasBadOmen) {
                if (drinkInfo.get()) info("Bad Omen detected :3 Cancelling.");
                stopEating();
                Utils.rightClick();
            }
        }
    }
    
    private void swapBottle() {
        if (executed) return;
        long elapsed = System.currentTimeMillis() - startTime;
        
        if (swap.get()) {
            if (MeteorClient.SWAP.beginSwap(Items.OMINOUS_BOTTLE, true)) {
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                MeteorClient.SWAP.endSwap(false);
            } else {
                if (drinkInfo.get()) {
                    warning("Bottle NotFound");
                }
            }
        }
        drink();
        if (elapsed >= 1000) { //1000 -> 1s
            executed = true;
            Utils.rightClick();
        }
        
        if (drinkInfo.get()) {
            info("Drinked");
        }
    }
    
    private void drink() {
        changeSlot(slot);
        setPressed(true);
        if (!mc.player.isUsingItem()) Utils.rightClick();
        
        if (drinkInfo.get()) {
            info("Drinking...");
        }

        drinking = false;
    }
    
    private void changeSlot(int slot) {
        InvUtils.swap(slot, false);
        this.slot = slot;
    }
    
    private void setPressed(boolean pressed) {
        mc.options.useKey.setPressed(pressed);
    }
    
    private void stopEating() {
        changeSlot(prevSlot);
        setPressed(false);

        drinking = false;
        
        //pause auras
        if (pauseAuras.get()) {
            for (Class<? extends Module> klass : AURAS) {
                Module module = Modules.get().get(klass);

                if (wasAura.contains(klass) && !module.isActive()) {
                    module.toggle();
                }
            }
        }
        
        //pause baritone
        if (pauseBaritone.get() && wasBaritone) {
            PathManagers.get().resume();
        }
    }
    
    public boolean isEating() {
        return isActive() && drinking;
    }
}
