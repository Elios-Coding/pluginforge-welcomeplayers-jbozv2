package com.pluginforge.welcomeplayers;

import org.bukkit.plugin.java.JavaPlugin;

public final class WelcomePlayers extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("WelcomePlayers v1.0 enabled.");

        getServer().getPluginManager().registerEvents(new JoinListener(), this);
    }

    @Override
    public void onDisable() {
        getLogger().info("WelcomePlayers disabled.");
    }
}
