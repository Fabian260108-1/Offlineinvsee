package de.OfflineInvsee.Command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.CommandPermission;
import de.OfflineInvsee.Manager.InventoryManager;
import de.OfflineInvsee.Listener.ArmorCloseListener;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import de.OfflineInvsee.Manager.OfflineHolder;

@CommandAlias("offlinearmor")
public class ArmorCommand extends BaseCommand {

    private final InventoryManager inventoryManager;
    private final ArmorCloseListener armorCloseListener;

    public ArmorCommand(InventoryManager inventoryManager, ArmorCloseListener armorCloseListener){
        this.inventoryManager = inventoryManager;
        this.armorCloseListener = armorCloseListener;
    }

    @Default
    @CommandPermission("offlineinvsee.use")
    public void onArmor(Player sender, String targetName) {
        OfflinePlayer target = Bukkit.getOfflinePlayer(targetName);
        Inventory rawArmor;
        if (target != null) {
            rawArmor = inventoryManager.loadOfflineArmor(target.getUniqueId(), target.getName());
        } else {
            java.util.UUID uuid = Bukkit.getOfflinePlayer(targetName).getUniqueId();
            rawArmor = inventoryManager.loadOfflineArmor(uuid, targetName);
        }
        Inventory inv = Bukkit.createInventory(new OfflineHolder(rawArmor), 5 * 9, targetName + "'s Armor");
        inv.setContents(rawArmor.getContents());
        sender.openInventory(inv);
        armorCloseListener.registerOpenArmorInventory(inv, Bukkit.getOfflinePlayer(targetName).getUniqueId());
    }

    }
