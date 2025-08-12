package org.playerlocater.track;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.playerlocater.Main;

public class TrackingListener implements Listener {
    TrackingManager trackingManager = Main.getInstance().getTrackingManager();
    TrackingBarCreator trackingBarCreator = trackingManager.getTrackingBarCreator();

    @EventHandler
    public void onLeave(PlayerQuitEvent e) {
        if (trackingBarCreator.getBossBarList().contains(e.getPlayer().getUniqueId())) {
            BossBar bossBar = trackingBarCreator.getBossBar(e.getPlayer().getUniqueId());

            trackingManager.getTrackingBarCreator().getBossBarList().forEach(uuid -> {
                BossBar bossBarTracked = trackingManager.getTrackingBarCreator().getBossBar(uuid);


                trackingManager.getViewers(bossBarTracked).forEach(uuid1 -> {
                    Player p = Bukkit.getPlayer(uuid1);
                    bossBarTracked.removeViewer(p);
                    Component prefix = Main.getInstance().getPrefix();
                    p.sendMessage(prefix.append(Component.text(Main.getInstance().getLanguageManager().getMessage("tracking.player_left_game").replace("%player-name%", e.getPlayer().getName()))));
                });
            });

            trackingBarCreator.removeBossBar(e.getPlayer().getUniqueId());
        }
    }

}
