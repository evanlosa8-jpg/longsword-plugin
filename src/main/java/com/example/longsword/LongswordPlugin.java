package com.example.longsword;

import org.bukkit.plugin.java.JavaPlugin;

public class LongswordPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Longsword plugin enabled.");
        getServer().getPluginManager().registerEvents(new LongswordListener(this), this);
        getCommand("longsword").setExecutor(new LongswordCommand());
        LongswordRecipe.register(this);
    }

    @Override
    public void onDisable() {
        getLogger().info("Longsword plugin disabled.");
    }
}
