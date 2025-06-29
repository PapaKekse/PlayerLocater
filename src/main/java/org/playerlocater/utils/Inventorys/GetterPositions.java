package org.playerlocater.utils.Inventorys;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.playerlocater.utils.GetHead;
import org.playerlocater.utils.GetPositionConfig;
import org.playerlocater.utils.ItemCreator;
import org.playerlocater.Main;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GetterPositions {

    Main main;
    ItemCreator itemCreator = new ItemCreator();
    GetPositionConfig getPositions;

    GetHead getHead = new GetHead();
    List<Inventory> inventories;
    List<String> names;
    int invSize = 54;
    int positionsadded;

    public GetterPositions(Main main) {
        this.main = main;
        getPositions = new GetPositionConfig(main);
        inventories = new ArrayList<>();
    }

    public Inventory getMenup (Player p) {
        // INVENTORY
        Inventory inventory = Bukkit.createInventory(null, 54, main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " | " + ChatColor.GRAY + "Position-Getter");
        inventory.setItem(0, itemCreator.createItem(Material.BARRIER, ChatColor.RED + "Close", Arrays.asList(ChatColor.GRAY + "Schließe das Menu")));
        inventory.setItem(45, itemCreator.createItem(Material.ARROW, ChatColor.RED + "Back", Arrays.asList(ChatColor.GRAY + "Gehe eine Seite zurück")));

        for (int i : new int[]{1,2,3,4,5,6,7,8,9,17,18,26,27,35,36,44,46,47,48,49,50,51,52,53}) {
            inventory.setItem(i, itemCreator.createItem(Material.BLUE_STAINED_GLASS_PANE, " ", Arrays.asList(" ")));
        }

        YamlConfiguration playerConfig =  YamlConfiguration.loadConfiguration(getPositions.getPlayerConfig(p));
        List<String> names = playerConfig.getStringList("NAME");

        for (String name : names) {
            if (inventory.getItem(43) == null) {
                inventory.addItem(itemCreator.createItem(Material.GRASS_BLOCK, ChatColor.GREEN + name, Arrays.asList(ChatColor.GRAY + "Bekomme die Position von: " + ChatColor.BOLD.toString() + ChatColor.WHITE + name)));
            } else {
                p.sendMessage("Voll");
            }
        }


        return inventory;
    }

    public List<Inventory> getMenu(Player p) {
        YamlConfiguration playerConfig =  YamlConfiguration.loadConfiguration(getPositions.getPlayerConfig(p));

        names = playerConfig.getStringList("NAME");

        double neededInventories = (double) /*Math.ceil(*/ invSize / names.size()/*))*/;
        if (neededInventories == 0) {
            neededInventories = 1;
        }
        int checker = (int) neededInventories;
        double c = checker;
        if (neededInventories > c) {
            neededInventories = c + 1;
        }

        p.sendMessage(String.valueOf(c));

        for (int i = 0; i < neededInventories; i++) {
            Inventory inv = Bukkit.createInventory(null, invSize, main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " | " + ChatColor.GRAY + "Position-Getter Seite: " + ChatColor.GRAY.toString() + ChatColor.BOLD + i);
            inventories.add(inv);
        };

        positionsadded = 0;

        for (Inventory inv : inventories) {
            ItemStack previous = getHead.getDecorateHead("f6dab7271f4ff04d5440219067a109b5c0c1d1e01ec602c0020476f7eb612180");
            ItemMeta previousMeta = previous.getItemMeta();
            previousMeta.setDisplayName(ChatColor.GOLD + "<< Vorherige Seite");
            previous.setItemMeta(previousMeta);

            ItemStack next = getHead.getDecorateHead("8aa187fede88de002cbd930575eb7ba48d3b1a06d961bdc535800750af764926");
            ItemMeta nextMeta = next.getItemMeta();
            nextMeta.setDisplayName(ChatColor.GOLD + "Nächste Seite >>");
            next.setItemMeta(nextMeta);

            inv.setItem(45, previous);
            inv.setItem(0, itemCreator.createItem(Material.BARRIER, ChatColor.RED + "Close", Arrays.asList(ChatColor.GRAY + "Schließe das Menu")));
            inv.setItem(53, next);

            for (int i : new int[]{1,2,3,4,5,6,7,8,9,17,18,26,27,35,36,44,46,47,48,49,50,51,52}) {
                inv.setItem(i, itemCreator.createItem(Material.BLUE_STAINED_GLASS_PANE, " ", Arrays.asList(" ")));
            }

            for (positionsadded = positionsadded; positionsadded < names.size(); positionsadded++) {

                if (inv.getItem(42) == null) {
                    for (String name : names) {
                    inv.addItem(itemCreator.createItem(Material.GRASS_BLOCK, ChatColor.GREEN + name, Arrays.asList(ChatColor.GRAY + "Bekomme die Position von: " + ChatColor.BOLD.toString() + ChatColor.WHITE + name)));
                    }
                }

            }

        }

        return inventories;
    }

}
