package de.OfflineInvsee.Listener;

import de.OfflineInvsee.Manager.InventoryManager;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.Inventory;

public class PlayerJoinListener implements Listener {

    private final InventoryManager inventoryManager;

    public PlayerJoinListener(InventoryManager inventoryManager){
        this.inventoryManager = inventoryManager;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e){
        Player player = e.getPlayer();
        Inventory inv = inventoryManager.loadOfflineInventory(player.getUniqueId(), player.getName());
        player.getInventory().setContents(inv.getContents());
        Inventory armorInv = inventoryManager.loadOfflineArmor(player.getUniqueId(), player.getName());
        player.getInventory().setHelmet(armorInv.getItem(0));
        player.getInventory().setChestplate(armorInv.getItem(1));
        player.getInventory().setLeggings(armorInv.getItem(2));
        player.getInventory().setBoots(armorInv.getItem(3));
        player.getInventory().setItemInOffHand(armorInv.getItem(4));
    }
}
