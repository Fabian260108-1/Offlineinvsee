package de.OfflineInvsee.Listener;

import de.OfflineInvsee.Manager.InventoryManager;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class InventoryCloseListener implements Listener {

    private final InventoryManager inventoryManager;
    private final Map<Inventory, UUID> openedInventories = new HashMap<>();

    public InventoryCloseListener(InventoryManager inventoryManager){
        this.inventoryManager = inventoryManager;
    }

    public void registerOpenInventory(Inventory inv, UUID uuid){
        openedInventories.put(inv, uuid);
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent e){
        Inventory inv = e.getInventory();
        UUID uuid = openedInventories.remove(inv);
        if(uuid != null)
            inventoryManager.saveOfflineInventory(inv.getContents(), uuid);
    }
}
