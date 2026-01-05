package de.OfflineInvsee.Listener;

import de.OfflineInvsee.Manager.InventoryManager;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerQuitListener implements Listener {

    private final InventoryManager inventoryManager;

    public PlayerQuitListener(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        inventoryManager.saveOfflineInventory(player.getInventory().getContents(), player.getUniqueId());
        inventoryManager.saveArmorAndOffhand(
                player.getUniqueId(),
                new org.bukkit.inventory.ItemStack[]{
                                player.getInventory().getHelmet(),
                                player.getInventory().getChestplate(),
                                player.getInventory().getLeggings(),
                                player.getInventory().getBoots()
                        },
                player.getInventory().getItemInOffHand()
                );
    }
}
