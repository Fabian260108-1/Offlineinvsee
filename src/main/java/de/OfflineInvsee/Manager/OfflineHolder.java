package de.OfflineInvsee.Manager;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class OfflineHolder implements InventoryHolder {
    private final Inventory inv;

    public OfflineHolder(Inventory inv) {
        this.inv = inv;
    }

    @Override
    public Inventory getInventory() {
        return inv;
    }
}
