package meteordevelopment.meteorclient.systems.cc;

import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.renderer.Fonts;
import meteordevelopment.meteorclient.renderer.text.FontFace;
//import meteordevelopment.meteorclient.managers.game.*;
//import meteordevelopment.meteorclient.managers.other.*;
import meteordevelopment.meteorclient.managers.player.*;
//import meteordevelopment.meteorclient.managers.server.*;
import meteordevelopment.meteorclient.settings.*;
import meteordevelopment.meteorclient.systems.System;
import meteordevelopment.meteorclient.systems.Systems;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;

import java.util.ArrayList;
import java.util.List;

import static meteordevelopment.meteorclient.MeteorClient.mc;

public class ClientConfig extends System<ClientConfig> {
    public final Settings settings = new Settings();

    private final SettingGroup sgServer = settings.createGroup("Server");
    private final SettingGroup sgRotate = settings.createGroup("Rotate");
    private final SettingGroup sgClient = settings.createGroup("Client");
    private final SettingGroup sgMisc = settings.createGroup("Misc");

    //Server
    public final Setting<Server> server = sgServer.add(new EnumSetting.Builder<Server>()
            .name("server")
            .description("What server type playing")
            .defaultValue(Server.Vanilla)
            .build());

    public final Setting<Boolean> airPlace = sgServer.add(new BoolSetting.Builder()
            .name("air-place")
            .description("use air place")
            .defaultValue(true)
            .visible(() -> server.get() == Server.Vanilla)
            .build());

    public final Setting<Boolean> placeSupport = sgServer.add(new BoolSetting.Builder()
            .name("placeSupport")
            .description("When placing blocks, prevent air pockets from forming.")
            .defaultValue(true)
            .visible(() -> server.get() == Server.Grim)
            .build());

    public final Setting<Boolean> org = sgServer.add(new BoolSetting.Builder()
            .name("2B2T")
            .description("Do you plaing 2b2t now?")
            .defaultValue(false)
            .visible(() -> server.get() == Server.NewGrim)
            .build());

    public final Setting<Boolean> newAirPlace = sgServer.add(new BoolSetting.Builder()
            .name("grim-v3-air-place")
            .description("Do you use grim v3 air placement")
            .defaultValue(true)
            .visible(() -> server.get() == Server.NewGrim)
            .build());

    public final Setting<Boolean> newCrystalPlace = sgServer.add(new BoolSetting.Builder()
            .name("1.13-place")
            .description("Do you use 1.13 crystal place?")
            .defaultValue(true)
            .visible(() -> server.get() == Server.NewGrim)
            .build());

    //Rotate
    public final Setting<Boolean> rotate = sgRotate.add(new BoolSetting.Builder()
            .name("rotation")
            .defaultValue(true)
            .build());

    public final Setting<rMode> rmode = sgRotate.add(new EnumSetting.Builder<rMode>()
            .name("rotation-mode")
            .defaultValue(rMode.Motion)
            .visible(() -> rotate.get())
            .build());

    public final Setting<Boolean> orgRotate = sgRotate.add(new BoolSetting.Builder()
            .name("2B2T-rotate")
            .defaultValue(false)
            .visible(() -> rotate.get())
            .build());

    public final Setting<Boolean> snapRotate = sgRotate.add(new BoolSetting.Builder()
            .name("snap-rotate")
            .defaultValue(false)
            .visible(() -> rotate.get())
            .build());

    //Client
    public final Setting<Double> fixDilay = sgClient.add(new DoubleSetting.Builder()
            .name("fix-dilay")
            .defaultValue(0)
            .sliderMax(5)
            .build());

    public final Setting<Boolean> moveFix = sgClient.add(new BoolSetting.Builder()
            .name("movement-fix")
            .defaultValue(true)
            .build());

    public final Setting<Boolean> mouseFix = sgClient.add(new BoolSetting.Builder()
            .name("mouse-fix")
            .defaultValue(false)
            .build());

    public final Setting<SwapManager.SwapMode> swapMode = sgClient.add(new EnumSetting.Builder<SwapManager.SwapMode>()
            .name("swap-mode")
            .description("How to swap to item")
            .defaultValue(SwapManager.SwapMode.Auto)
            .build());

    //Misc
    public final Setting<Boolean> antiCloseScreen = sgMisc.add(new BoolSetting.Builder()
            .name("anti-close-screen")
            .defaultValue(true)
            .build());

    public final Setting<Boolean> fakeACS = sgMisc.add(new BoolSetting.Builder()
            //ACS -> anti close screen
            .name("anti-close-screen-fake-packet")
            .defaultValue(false)
            .visible(() -> antiCloseScreen.get())
            .build());

    public final Setting<Boolean> antiTf = sgMisc.add(new BoolSetting.Builder()
            .name("anti-totem-fail")
            .defaultValue(false)
            .build());

    public List<String> dontShowAgainPrompts = new ArrayList<>();

    public enum Server {
        Vanilla,
        //Strict.
        Grim,
        NewGrim
    }

    public enum rMode {
        Motion,
        Silent
    }

    public ClientConfig() {
        super("ClientConfig");
    }

    public static ClientConfig get() {
        return Systems.get(ClientConfig.class);
    }

    @Override
    public NbtCompound toTag() {
        NbtCompound tag = new NbtCompound();

        tag.putString("version", MeteorClient.VERSION.toString());
        tag.put("settings", settings.toTag());
        tag.put("dontShowAgainPrompts", listToTag(dontShowAgainPrompts));

        return tag;
    }

    @Override
    public ClientConfig fromTag(NbtCompound tag) {
        if (tag.contains("settings")) settings.fromTag(tag.getCompound("settings"));
        if (tag.contains("dontShowAgainPrompts")) dontShowAgainPrompts = listFromTag(tag, "dontShowAgainPrompts");

        return this;
    }

    private NbtList listToTag(List<String> list) {
        NbtList nbt = new NbtList();
        for (String item : list) nbt.add(NbtString.of(item));
        return nbt;
    }

    private List<String> listFromTag(NbtCompound tag, String key) {
        List<String> list = new ArrayList<>();
        for (NbtElement item : tag.getList(key, 8)) list.add(item.asString());
        return list;
    }
}
