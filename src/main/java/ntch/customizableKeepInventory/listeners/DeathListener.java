package ntch.customizableKeepInventory.listeners;

import ntch.customizableKeepInventory.CustomizableKeepInventory;
import org.bukkit.GameRule;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class DeathListener implements Listener {
    private static CustomizableKeepInventory plugin = CustomizableKeepInventory.getPlugin();
    private static List<Material> bypassedItems = new ArrayList<>(List.of());

    public DeathListener() {

        FileConfiguration config = plugin.getConfig();

        for (var material : config.getList("bypass-keep-inventory")) {
            bypassedItems.add(Material.getMaterial(material.toString().toUpperCase()));
        }
    }

    @EventHandler
    public static void OnDeath(PlayerDeathEvent ev) {
        if (ev.getEntity().getWorld().getGameRuleValue(GameRule.KEEP_INVENTORY)) {
            Player player = ev.getEntity();
            for (ItemStack itemStack : player.getInventory().getContents()) {
                if (itemStack == null) {continue;}
                if (bypassedItems.contains(itemStack.getType())) {
                    player.getWorld().dropItemNaturally(player.getLocation(), itemStack);
                    player.getInventory().remove(itemStack);
                }
            }
        }
    }
}
