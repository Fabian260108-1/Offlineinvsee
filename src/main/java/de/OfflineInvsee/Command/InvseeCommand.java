package de.OfflineInvsee.Command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.CommandPermission;
import de.OfflineInvsee.Main;
import de.OfflineInvsee.Manager.InventoryManager;
import de.OfflineInvsee.Listener.InventoryCloseListener;
import de.OfflineInvsee.Manager.OfflineHolder;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

@CommandAlias("offlineinvsee")
public class InvseeCommand extends BaseCommand {

    private final InventoryManager inventoryManager;
    private final InventoryCloseListener inventoryCloseListener;

    public InvseeCommand(Main plugin, InventoryManager inventoryManager, InventoryCloseListener inventoryCloseListener){
        this.inventoryManager = inventoryManager;
        this.inventoryCloseListener = inventoryCloseListener;
    }

    @Default
    @CommandPermission("offlineinvsee.use")
    public void onInvsee(Player sender, String targetName) {
        OfflinePlayer target = Bukkit.getOfflinePlayer(targetName);
        Inventory rawInv;
        if (target != null) {
            rawInv = inventoryManager.loadOfflineInventory(target.getUniqueId(), target.getName());
        } else {
            java.util.UUID uuid = Bukkit.getOfflinePlayer(targetName).getUniqueId();
            rawInv = inventoryManager.loadOfflineInventory(uuid, targetName);
        }
        Inventory inv = Bukkit.createInventory(new OfflineHolder(rawInv), 36, targetName + "'s Inventar");
        inv.setContents(rawInv.getContents());
        sender.openInventory(inv);
        inventoryCloseListener.registerOpenInventory(inv, Bukkit.getOfflinePlayer(targetName).getUniqueId());
    }
    }
