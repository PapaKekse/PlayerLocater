package org.playerlocater.listners;

import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.playerlocater.Main;

public class TabPosition implements Listener {
    Main main;

    public TabPosition(Main main) {
        this.main = main;
    }

    @EventHandler (priority = EventPriority.HIGHEST)
    public void onPlayerMove(PlayerMoveEvent event) {
        Player p = event.getPlayer();
        ChatColor color = main.Color.get(p.getUniqueId());
        Location location = p.getLocation();

        double X1 = location.getX();
        double Y1 = location.getY();
        double Z1 = location.getZ();

        int X = (int) X1;
        int Y = (int) Y1;
        int Z = (int) Z1;

        p.setPlayerListHeader("\n\n" + ChatColor.BOLD + "X " + color + X + " " + ChatColor.WHITE + ChatColor.BOLD + "Y " + color + Y + " " + ChatColor.WHITE + ChatColor.BOLD + "Z " + color +  Z + "\n\n" + "                                                          ");
    }
}
