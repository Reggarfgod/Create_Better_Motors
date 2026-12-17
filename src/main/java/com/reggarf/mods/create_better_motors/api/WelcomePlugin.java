package com.reggarf.mods.create_better_motors.api;

import com.reggarf.mods.better_lib.popup.api.PopupTheme;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupButton;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupData;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupPlugin;
import com.reggarf.mods.better_lib.popup.api.WelcomePopupPlugins;
import com.reggarf.mods.create_better_motors.Create_better_motors;
import com.reggarf.mods.create_better_motors.config.CommonConfig;

public class WelcomePlugin implements WelcomePopupPlugin {

    @Override
    public String getModId() {
        return Create_better_motors.MOD_ID;
    }

    @Override
    public String getModName() {
        return "Create: Better Motors";
    }

    @Override
    public boolean enabled() {
        return CommonConfig.MESSAGES_ENABLED.get();
    }

    @Override
    public int getAccentColor() {
        return 0xF7C742;
    }

    @Override
    public PopupTheme getTheme() {
        return PopupTheme.MODERN;
    }

    @Override
    public WelcomePopupData getPopupData() {
        return WelcomePopupData.builder()
                .title("Create: Better Motors")
                .subtitle("ELECTRIC MOTORS & ALTERNATORS")
                .theme(PopupTheme.MODERN)
                .accentColor(0xF7C742)
                .addText("Thank you for using Create: Better Motors! Recent updates improve stability, syncing, and goggles accuracy.", 0xFFFFFF)
                .addText("Need help, found a bug, or have a suggestion? Use command !report or the links below to get support and stay updated:", 0xCCCCCC)
                .addBlankLine()
                .highlightBox("ZAP-HOSTING CODE", "Reggarf-1047", "20% OFF", "Click to copy promo code")
                .addButton(WelcomePopupButton.discord("https://discord.gg/kb6BntpcYq"))
                .addButton(WelcomePopupButton.reportBug("https://github.com/Reggarfgod/Create_Better_Motors/issues"))
                .addButton(WelcomePopupButton.secondary("ZAP-Hosting", "https://zap-hosting.com/reggarf", "Support Reggarf (20% off)"))
                .addButton(WelcomePopupButton.secondary("CurseForge", "https://www.curseforge.com/minecraft/mc-mods/create-better-motors", "Config & Updates"))
                .build();
    }

    public static void register() {
        WelcomePopupPlugins.register(new WelcomePlugin());
    }
}
