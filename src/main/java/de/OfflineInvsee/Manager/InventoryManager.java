package de.OfflineInvsee.Manager;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class InventoryManager {

    private final JavaPlugin plugin;
    private final File playerDataFolder;

    public InventoryManager(JavaPlugin plugin){
        this.plugin=plugin;
        playerDataFolder=new File(plugin.getDataFolder(),"playerdata");
        if(!playerDataFolder.exists()) playerDataFolder.mkdirs();
    }

    public void saveOfflineInventory(ItemStack[] items, UUID uuid){
        File file = new File(playerDataFolder,uuid+".yml");
        FileConfiguration cfg=YamlConfiguration.loadConfiguration(file);
        cfg.set("inventory",items);
        try{cfg.save(file);}catch(IOException ignored){}
    }

    public Inventory loadOfflineInventory(UUID uuid, String playerName){
        File file = new File(playerDataFolder, uuid + ".yml");
        Inventory inv = Bukkit.createInventory(null, 36, playerName);
        if(!file.exists()) return inv;
        FileConfiguration cfg = YamlConfiguration.loadConfiguration(file);
        if(!cfg.contains("inventory")) return inv;

        List<?> list = cfg.getList("inventory");
        if(list == null) return inv;

        ItemStack[] items = new ItemStack[36];
        for(int i = 0; i < Math.min(list.size(), 36); i++){
            Object obj = list.get(i);
            if(obj instanceof ItemStack stack) items[i] = stack;
        }
        inv.setContents(items);
        return inv;
    }







    public void saveArmorAndOffhand(UUID uuid, ItemStack[] armor, ItemStack offhand){
        File file=new File(playerDataFolder,uuid+".yml");
        FileConfiguration cfg=YamlConfiguration.loadConfiguration(file);
        cfg.set("armor",armor);
        cfg.set("offhand",offhand);
        try{cfg.save(file);}catch(IOException ignored){}
    }

    public Inventory loadOfflineArmor(UUID uuid,String playerName){
        File file=new File(playerDataFolder,uuid+".yml");
        Inventory inv=Bukkit.createInventory(null,5*9,playerName+"'s Armor");
        if(!file.exists()) return inv;
        FileConfiguration cfg=YamlConfiguration.loadConfiguration(file);
        ItemStack[] armor=new ItemStack[4];
        ItemStack offhand=null;
        if(cfg.contains("armor")){
            Object raw=cfg.get("armor");
            if(raw instanceof List<?> list)
                for(int i1=0;i1<Math.min(list.size(),4);i1++)
                    if(list.get(i1) instanceof ItemStack stack) armor[i1]=stack;
        }
        if(cfg.contains("offhand")){
            Object obj=cfg.get("offhand");
            if(obj instanceof ItemStack stack) offhand=stack;
        }
        for(int i2=0;i2<4;i2++) inv.setItem(i2,armor[i2]);
        inv.setItem(4,offhand);
        return inv;
    }

    public void saveArmorInventory(Inventory inv,UUID uuid){
        ItemStack[] armor=new ItemStack[4];
        for(int i1=0;i1<4;i1++) armor[i1]=inv.getItem(i1);
        ItemStack offhand=inv.getItem(4);
        saveArmorAndOffhand(uuid,armor,offhand);
    }
}
