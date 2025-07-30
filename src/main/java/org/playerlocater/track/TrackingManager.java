package org.playerlocater.track;

import net.kyori.adventure.bossbar.BossBar;
import org.bukkit.entity.Player;

import java.util.*;

public class TrackingManager {
    private TrackingBarCreator trackingBarCreator = new TrackingBarCreator();
    private HashMap<BossBar, Set<UUID>> viewers = new HashMap<>();

    public Set<UUID> getViewers(BossBar bossBar) {
        return viewers.get(bossBar);
    }

    public TrackingBarCreator getTrackingBarCreator() {
        return trackingBarCreator;
    }

    public void trackPlayer(Player player, Player trackedPlayer) {
        if (!trackingBarCreator.getBossBarList().contains(trackedPlayer.getUniqueId())) {
           trackingBarCreator.createBossBar(trackedPlayer.getUniqueId());
        }



        BossBar bar = trackingBarCreator.getBossBar(trackedPlayer.getUniqueId());
        bar.addViewer(player);

        Set<UUID> barViewer = viewers.computeIfAbsent(bar, k -> new HashSet<>());
        barViewer.add(player.getUniqueId());
    }
}
