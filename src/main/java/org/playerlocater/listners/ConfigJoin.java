package org.playerlocater.listners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.playerlocater.Main;

public class ConfigJoin implements Listener {
    Main main;

    public ConfigJoin(Main main) {
        this.main = main;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        if (!main.Yes.equals(p.getUniqueId())) {
            main.Yes.put(p.getUniqueId(), true);
        }

        if (!main.Color.containsKey(p.getUniqueId())) {
            main.Color.put(p.getUniqueId(), ChatColor.GREEN);
        }
    }
}
