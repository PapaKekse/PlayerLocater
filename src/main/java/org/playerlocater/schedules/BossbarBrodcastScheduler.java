package org.playerlocater.schedules;

import com.google.common.collect.Iterables;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitScheduler;
import org.playerlocater.Main;
import org.playerlocater.utils.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BossbarBrodcastScheduler {
    private Main main;
    private PositionMessigeTransform transform = new PositionMessigeTransform();
    private Bossbarrequest request;
    private CreateBossbar bossbar = new CreateBossbar();



    public BossbarBrodcastScheduler(Main main) {
        this.main = main;
        request = new Bossbarrequest(main);
    }

    public void start() {
        int taskId = 0;
        List<Player> players = new ArrayList<>();
        BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
        taskId = scheduler.scheduleSyncRepeatingTask(main, new Runnable() {
            @Override
            public void run() {
                for (UUID uuid : bossbar.getBossbarList()) {
                    if (Bukkit.getOnlinePlayers().contains(Bukkit.getPlayer(uuid))) {
                        BossBar perbar = bossbar.getBossbar(uuid);
                        if (perbar.progress() == 1.0) {

                            Location position = Bukkit.getPlayer(uuid).getLocation();
                            int X = (int) position.getX();
                            int Y = (int) position.getY();
                            int Z = (int) position.getZ();

                            String X1 = String.valueOf(X);
                            String Y1 = String.valueOf(Y);
                            String Z1 = String.valueOf(Z);

                            String message = transform.TransformToBar(X1, Y1, Z1, ChatColor.GOLD, ChatColor.WHITE);

                            Component messageComponent = Component.text(message + ChatColor.DARK_GRAY + " - ");
                            Component playerName = Component.text(ChatColor.GRAY + Bukkit.getPlayer(uuid).getName());

                            perbar.name(messageComponent.append(playerName));

                            //add Player that request this Bossbar
                            List<UUID> requester = request.getRequesters();
                            for (UUID requesteruuid : requester) {
                                if (uuid == request.getRequestTarget(requesteruuid)) {
                                    perbar.addViewer(Bukkit.getPlayer(requesteruuid));
                                }
                            }
                            for (Player player : Bukkit.getOnlinePlayers()) {
                                if (!requester.contains(player.getUniqueId()) || uuid != request.getRequestTarget(player.getUniqueId())) {
                                    if (Iterables.contains(perbar.viewers(), player)) {
                                        perbar.removeViewer(player);
                                    }
                                }
                            }

                            perbar.progress(0.00f);
                        } else {
                            float addprogress = (float) ProgressCalc.CalcBossbarProggres(30);
                            Float progress = perbar.progress();

                            if (progress < 1.0) {
                                if (progress + addprogress > 1.0) {
                                    perbar.progress(1.0f);
                                } else {
                                    perbar.progress(perbar.progress() + addprogress);
                                }
                            } else {
                                perbar.progress(0.0f);
                            }

                           //Double progress = perbar.getProgress();
                           //progress = Math.round(100.00 * progress) / 100.00;

                           //System.out.println(progress);
                           //if (progress == 0.00) {
                           //    perbar.setProgress(0.25);
                           //} else if (progress == 0.25) {
                           //    perbar.setProgress(0.5);
                           //} else if (progress == 0.5) {
                           //    perbar.setProgress(0.75);
                           //} else if (progress == 0.75) {
                           //    perbar.setProgress(1.00);
                           //}

                           //System.out.println(progress);
                        }
                    }
                    Bukkit.getLogger().info("Step setBBPlayerPosition passed!");
                }
            }
        }, 0L, 20L);
        main.ids.put("Bossbar", taskId);
    }

}
