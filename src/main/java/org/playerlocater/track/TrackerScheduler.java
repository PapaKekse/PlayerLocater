package org.playerlocater.track;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitScheduler;
import org.playerlocater.Main;

import java.util.ArrayList;
import java.util.List;

public class TrackerScheduler {
    private Main main = Main.getInstance();

    private TrackingManager trackingManager = main.getTrackingManager();
    private TrackingBarCreator trackingBarCreator = trackingManager.getTrackingBarCreator();

    public void start() {
        int taskId = 0;
        List<Player> players = new ArrayList<>();
        BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
        taskId = scheduler.scheduleSyncRepeatingTask(main, new Runnable() {
            @Override
            public void run() {
                trackingBarCreator.getBossBarList().forEach(uuid -> {
                    if (!Bukkit.getOfflinePlayer(uuid).isOnline()) return; //If the requested Person isn't still online

                    Player requestedPlayer = Bukkit.getPlayer(uuid);

                    BossBar trackingBar = trackingBarCreator.getBossBar(uuid); //Get the BossBar from the requested Person
                    if (trackingBar.progress() >= 1.0) { //If it's time to get the position from the requested Person (the timer is finished)

                        Location position = requestedPlayer.getLocation();
                        String message = transformToBar(position, ChatColor.GOLD, ChatColor.WHITE);

                        Component messageComponent = Component.text(message + ChatColor.DARK_GRAY + " - ");
                        Component playerName = Component.text(ChatColor.GRAY + requestedPlayer.getName());

                        trackingBar.name(messageComponent.append(playerName));

                        trackingBar.progress(0.00f);
                    } else {
                        float addProgress = (float) calcBossbarProggres(5);
                        Float progress = trackingBar.progress();

                        if (progress < 1.0) {
                            if (progress + addProgress > 1.0) {
                                trackingBar.progress(1.0f);
                            } else {
                                trackingBar.progress(progress + addProgress);
                            }
                        }

                    }
                });
            }
        }, 0L, 20L);
    }

    public static String transformToBar(Location location, ChatColor color, ChatColor boldColor) {
        return (boldColor.toString() + ChatColor.BOLD + "X " + color + location.getBlockX() + " " + boldColor + ChatColor.BOLD + "Y " + color + location.getBlockY() + " " + boldColor + ChatColor.BOLD + "Z " + color +  location.getBlockZ());
    }

    public static double calcBossbarProggres(int seconds) {
        Double calc = 1.0 / (seconds - 1);
        return calc;
    }
}
