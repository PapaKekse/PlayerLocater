package org.playerlocater.utils.Inventorys;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.playerlocater.Main;
import org.playerlocater.utils.ItemCreator;

import java.util.Arrays;

public class MainGUI {

    Main main;
    ItemCreator itemCreator = new ItemCreator();

    public MainGUI (Main main) {
        this.main = main;
    }

    public Inventory MainGUI() {

        Inventory inv = Bukkit.createInventory(null, 54, main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " | " + ChatColor.GRAY + "Menu");
        inv.setItem(20, itemCreator.createItem(Material.PLAYER_HEAD, ChatColor.GOLD + "Getter", Arrays.asList(ChatColor.GRAY + "Erhalte die Position von \n - Spieler \n - Gespeicherten Positionen")));
        inv.setItem(22, itemCreator.createItem(Material.DARK_OAK_DOOR, ChatColor.GREEN + "Save", Arrays.asList(ChatColor.GRAY + "Speicher deine aktuelle position")));
        inv.setItem(24, itemCreator.createItem(Material.TUBE_CORAL_BLOCK, ChatColor.GOLD + "Share", Arrays.asList(ChatColor.GRAY + "Veröffentliche deine aktuelle position im Chat")));
        inv.setItem(30, itemCreator.createItem(Material.COMPARATOR, ChatColor.GREEN + "Settings", Arrays.asList(ChatColor.GRAY + "Öffne das Einstellung's Menu")));
        inv.setItem(32, itemCreator.createItem(Material.REDSTONE_TORCH, ChatColor.GREEN + "Help", Arrays.asList(ChatColor.GRAY + "Öffne das Hilf's Menu")));
        inv.setItem(0, itemCreator.createItem(Material.BARRIER, ChatColor.RED + "Close", Arrays.asList(ChatColor.GRAY + "Schließe das Menu")));

        for (int i : new int[]{1,2,3,4,5,6,7,8,9,17,18,26,27,35,36,44,45,46,47,48,49,50,51,52,53}) {
            inv.setItem(i, itemCreator.createItem(Material.BLUE_STAINED_GLASS_PANE, " ", Arrays.asList(" ")));
        }

        return inv;
    }

    public Inventory Getter() {

        Inventory inv = Bukkit.createInventory(null, 27, main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " | " + ChatColor.GRAY + "Getter");
        inv.setItem(11, itemCreator.createItem(Material.PLAYER_HEAD, ChatColor.GOLD + "Player-Getter", Arrays.asList(ChatColor.GRAY + "Erhalte die Position von einem Spieler")));
        inv.setItem(15, itemCreator.createItem(Material.DIAMOND_BLOCK, ChatColor.GREEN + "Position-Getter", Arrays.asList(ChatColor.GRAY + "Erhalte die Position von deinen Abgespeicherten Positionen")));
        inv.setItem(18, itemCreator.createItem(Material.ARROW, ChatColor.RED + "Back", Arrays.asList(ChatColor.GRAY + "Gehe eine Seite zurück")));
        inv.setItem(0, itemCreator.createItem(Material.BARRIER, ChatColor.RED + "Close", Arrays.asList(ChatColor.GRAY + "Schließe das Menu")));

        for (int i : new int[]{1,2,3,4,5,6,7,8,9,13,17,19,20,21,22,23,24,25,26}) {
            inv.setItem(i, itemCreator.createItem(Material.BLUE_STAINED_GLASS_PANE, " ", Arrays.asList(" ")));
        }

        return inv;
    }

    public Inventory Saver() {

        Inventory inv = Bukkit.createInventory(null, InventoryType.ANVIL, main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " | " + ChatColor.GRAY + "Saver");
        inv.setItem(0, itemCreator.createItem(Material.PAPER, ChatColor.RED + "Bitte Namen eingeben", Arrays.asList(ChatColor.GRAY + "Fertig? (Klick)")));

        return inv;
    }


}
