package org.playerlocater.listners;

import com.google.common.collect.Iterables;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.bossbar.BossBarViewer;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.playerlocater.utils.CreateBossbar;

import java.util.Set;
import java.util.concurrent.TimeUnit;

public class Tracking implements Listener {
    CreateBossbar createBossbar = new CreateBossbar();

    @EventHandler
    public void onLeave(PlayerQuitEvent e) {
        if (createBossbar.getBossbarList().contains(e.getPlayer().getUniqueId())) {
            BossBar bossBar = createBossbar.getBossbar(e.getPlayer().getUniqueId());

            MiniMessage mm = MiniMessage.miniMessage();
            bossBar.name(mm.deserialize("<dark_red><b>" + e.getPlayer().getName() + "</b> hat das Spiel verlassen</dark_red>"));
            try {
                TimeUnit.SECONDS.sleep(5);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }

            Bukkit.getOnlinePlayers().forEach(player -> {
                if (Iterables.contains(player.activeBossBars(), bossBar)) {
                    player.hideBossBar(bossBar);
                }
            });

            createBossbar.removeBossbar(e.getPlayer().getUniqueId());
        }
    }

}
