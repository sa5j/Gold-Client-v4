package com.gold.client;

import com.gold.client.commands.DeepScanCommand;
import com.gold.client.hud.GoldTextHud;
import com.gold.client.modules.AmethystEsp;
import com.gold.client.modules.BetterFreecam;
import com.gold.client.modules.BetterFreelook;
import com.gold.client.modules.DeepScan;
import com.gold.client.modules.GoldGui;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class GoldClientAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();
    public static final Category CATEGORY = new Category("Gold");

    @Override
    public void onInitialize() {
        LOG.info("Gold client loaded");
        Modules.get().add(new DeepScan());
        Modules.get().add(new AmethystEsp());
        Modules.get().add(new BetterFreelook());
        Modules.get().add(new BetterFreecam());
        Modules.get().add(new GoldGui());
        Commands.add(new DeepScanCommand());
        Hud.get().register(GoldTextHud.INFO);
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "com.gold.client";
    }
}
