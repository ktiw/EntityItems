package com.KYRLA_Ktiw;

import Command.SpawnMob;
import Command.SuperItem;
import org.bukkit.plugin.java.JavaPlugin;

public final class EntityItems extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("superitem").setExecutor(new SuperItem());
        getCommand("spawnmob").setExecutor(new SpawnMob());
    }

    @Override
    public void onDisable() {

    }
}
