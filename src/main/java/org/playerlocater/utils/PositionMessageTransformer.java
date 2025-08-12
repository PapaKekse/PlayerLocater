package org.playerlocater.utils;

import org.bukkit.ChatColor;
import org.bukkit.Location;


public class PositionMessageTransformer {
    public static String transformToBar(Location location, ChatColor color, ChatColor boldColor) {
        return (boldColor.toString() + ChatColor.BOLD + "X " + color + location.getBlockX() + " " + boldColor + ChatColor.BOLD + "Y " + color + location.getBlockY() + " " + boldColor + ChatColor.BOLD + "Z " + color +  location.getBlockZ());
    }
}
