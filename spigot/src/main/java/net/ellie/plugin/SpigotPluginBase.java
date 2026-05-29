package net.ellie.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public final class SpigotPluginBase extends JavaPlugin {

    @Override
    public void onEnable() {
        PluginBase.helloWorld();
        getLogger().info("SpigotPluginBase enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("SpigotPluginBase disabled.");
    }
}
