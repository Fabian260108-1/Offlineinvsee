package de.OfflineInvsee.Listener;

import de.OfflineInvsee.Manager.InventoryManager;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ArmorCloseListener implements Listener {

    private final InventoryManager inventoryManager;
    private final Map<Inventory, UUID> openedArmorInventories = new HashMap<>();

    public ArmorCloseListener(InventoryManager inventoryManager){
        this.inventoryManager = inventoryManager;
    }

    public void registerOpenArmorInventory(Inventory inv, UUID uuid){
        openedArmorInventories.put(inv, uuid);
    }

    @EventHandler
    public void onArmorClose(InventoryCloseEvent e){
        Inventory inv = e.getInventory();
        UUID uuid = openedArmorInventories.remove(inv);
        if(uuid != null)
            inventoryManager.saveArmorInventory(inv, uuid);
    }
}
