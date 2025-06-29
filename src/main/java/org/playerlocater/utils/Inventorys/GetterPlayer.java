package org.playerlocater.utils.Inventorys;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.playerlocater.utils.GetHead;
import org.playerlocater.utils.ItemCreator;
import org.playerlocater.Main;

import java.util.*;

public class GetterPlayer {
    Main main;
    ItemCreator itemCreator = new ItemCreator();
    List<Inventory> inventories;
    List<ItemStack> heads;
    List<Player> Players;
    int invSize = 54;
    int headsadded;

    public GetterPlayer(Main main) {
        this.main = main;
        inventories = new ArrayList<>();
        heads = new ArrayList<>();
        Players = new ArrayList<>();
    }

    public List<Inventory> getMenu() {
        for (Player players : Bukkit.getOnlinePlayers()) {
            heads.add(GetHead.getHead(players));
        }

        double neededInventories = (double) /*Math.ceil(*/invSize / heads.size()/*))*/;
        if (neededInventories == 0) {
            neededInventories = 1;
        }
        int checker = (int) neededInventories;
        double c = checker;
        if (neededInventories > c) {
            neededInventories = c + 1;
        }

        Bukkit.getPlayer("PaperDragon1256").sendMessage(String.valueOf(c));

        for (int i = 0; i < neededInventories; i++) {
            Inventory inv = Bukkit.createInventory(null, invSize, main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " | " + ChatColor.GRAY + "Player-Getter Seite: " + ChatColor.GRAY.toString() + ChatColor.BOLD + i);
            inventories.add(inv);
        };

        headsadded = 0;

        for (Inventory inv : inventories) {
          ItemStack previous = GetHead.getDecorateHead("f6dab7271f4ff04d5440219067a109b5c0c1d1e01ec602c0020476f7eb612180");
          ItemMeta previousMeta = previous.getItemMeta();
          previousMeta.setDisplayName(ChatColor.GOLD + "<< Vorherige Seite");
          previous.setItemMeta(previousMeta);

          // ItemStack close = new ItemStack(Material.BARRIER, 1);
          // ItemMeta closeMeta = close.getItemMeta();
          // closeMeta.setDisplayName(ChatColor.RED + "Close Menu");
          // close.setItemMeta(closeMeta);

           ItemStack next = GetHead.getDecorateHead("8aa187fede88de002cbd930575eb7ba48d3b1a06d961bdc535800750af764926");
           ItemMeta nextMeta = next.getItemMeta();
           nextMeta.setDisplayName(ChatColor.GOLD + "Nächste Seite >>");
           next.setItemMeta(nextMeta);

            inv.setItem(45, previous);
            inv.setItem(0, itemCreator.createItem(Material.BARRIER, ChatColor.RED + "Close", Arrays.asList(ChatColor.GRAY + "Schließe das Menu")));
            inv.setItem(53, next);

            for (int i : new int[]{1,2,3,4,5,6,7,8,9,17,18,26,27,35,36,44,46,47,48,49,50,51,52}) {
                inv.setItem(i, itemCreator.createItem(Material.BLUE_STAINED_GLASS_PANE, " ", Arrays.asList(" ")));
            }

            for (Player player : Bukkit.getOnlinePlayers()) {
                Players.add(player);
            }

            for (headsadded = headsadded; headsadded < Bukkit.getOnlinePlayers().size(); headsadded++) {
                if (inv.getItem(42) == null) {
                    inv.addItem(GetHead.getHead(Players.get(headsadded)));
                }
            }

        }

        return inventories;
    }
}
