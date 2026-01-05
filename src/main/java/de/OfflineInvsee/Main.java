package de.OfflineInvsee;

import co.aikar.commands.PaperCommandManager;
import de.OfflineInvsee.Command.ArmorCommand;
import de.OfflineInvsee.Command.InvseeCommand;
import de.OfflineInvsee.Listener.*;
import de.OfflineInvsee.Manager.InventoryManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    private InventoryManager inventoryManager;
    private InventoryCloseListener inventoryCloseListener;
    private ArmorCloseListener armorCloseListener;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        inventoryManager = new InventoryManager(this);
        inventoryCloseListener = new InventoryCloseListener(inventoryManager);
        armorCloseListener = new ArmorCloseListener(inventoryManager);


        PaperCommandManager manager = new PaperCommandManager(this);
        manager.registerCommand(new InvseeCommand(this, inventoryManager, inventoryCloseListener));
        manager.registerCommand(new ArmorCommand(inventoryManager, armorCloseListener));

        Bukkit.getPluginManager().registerEvents(new PlayerQuitListener(inventoryManager), this);
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(inventoryManager), this);
        Bukkit.getPluginManager().registerEvents(inventoryCloseListener, this);
        Bukkit.getPluginManager().registerEvents(armorCloseListener, this);
    }
}
