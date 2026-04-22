/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package meteordevelopment.meteorclient.mixin;

import meteordevelopment.meteorclient.systems.config.Config;
import net.minecraft.client.gui.screen.SplashTextRenderer;
import net.minecraft.client.resource.SplashTextResourceSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Random;

@Mixin(SplashTextResourceSupplier.class)
public abstract class SplashTextResourceSupplierMixin {
    @Unique
    private boolean override = true;
    @Unique
    private static final Random random = new Random();
    @Unique
    private final List<String> meteorSplashes = getMeteorSplashes();

    @Inject(method = "get", at = @At("HEAD"), cancellable = true)
    private void onApply(CallbackInfoReturnable<SplashTextRenderer> cir) {
        if (Config.get() == null || !Config.get().titleScreenSplashes.get()) return;
        cir.setReturnValue(new SplashTextRenderer(meteorSplashes.get(random.nextInt(meteorSplashes.size()))));
    }

    @Unique
    private static List<String> getMeteorSplashes() {
        return List.of(
                //"Meteor on Crack!",
                //"Star Meteor Client on GitHub!",
                //"Based utility mod.",
                //"§6MineGame159 §fbased god",
                //"§4meteorclient.com",
                //"§4Meteor on Crack!",
                //"§6Meteor on Crack!"
                
                //BeryWare original
                "BeryWare!!!!",
                "Play 2b2t.org",
                "We love NSO",
                "Join New Spawn Order",
                "gg/yDBHkFu8NP",
                "Meteor Client Fix!!",
                "Let's play 2b2t",
                "Do you like 2b2t?",
                "By Bery",
                "Do you like grim?",
                "We ♥ Japan",
                "Let's use AntiPhase",
                "Meow",
                "Yes!!",
                "WTF",
                "Best client",
                "2025",
                "This is Splash Text",
                "UwU",
                "OwO",
                
                
                
                //suggest
                "Battnesss is the best player ever"
        );
    }
}

//§0 Black
//§1 Dark Blue
//§2 Dark Green
//§3 Dark Aqua
//§4 Dark Red
//§5 Dark Purple
//§6 Gold
//§7 Gray
//§8 Dark Gray
//§9 Blue
//§a Green
//§b Aqua
//§c Red
//§d Light Purple
//§e Yellow
//§f White
