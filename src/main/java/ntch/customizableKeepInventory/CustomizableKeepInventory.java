package ntch.customizableKeepInventory;

import ntch.customizableKeepInventory.listeners.DeathListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class CustomizableKeepInventory extends JavaPlugin {

    private static CustomizableKeepInventory plugin;

    @Override
    public void onEnable() {
        // Plugin startup logic
        plugin = this;
        saveDefaultConfig();
        plugin.getServer().getPluginManager().registerEvents(new DeathListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public static CustomizableKeepInventory getPlugin() {
        return plugin;
    }
}
