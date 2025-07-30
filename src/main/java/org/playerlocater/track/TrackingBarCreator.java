package org.playerlocater.track;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class TrackingBarCreator {

    private HashMap<UUID, BossBar> TargetBossBars = new HashMap<>();

    public void createBossBar(UUID pursued) {
        //System.out.println("BossBar for Player: " + Bukkit.getPlayer(pursued).getName() + " created!");
        BossBar bossBar = BossBar.bossBar(Component.text("§aLoading..."), 0.0f, BossBar.Color.WHITE, BossBar.Overlay.PROGRESS);
        TargetBossBars.put(pursued, bossBar);
    }

    public BossBar getBossBar(UUID pursued) {
        //System.out.println("BossBar for Player: " + Bukkit.getPlayer(pursued).getName() + " getted!");
        return TargetBossBars.get(pursued);
    }

    public List<UUID> getBossBarList() {
        return TargetBossBars.keySet().stream().toList();
    }

    public void removeBossBar(UUID pursued) {
        //System.out.println("BossBar for Player: " + Bukkit.getPlayer(pursued).getName() + " removed!");
        TargetBossBars.remove(pursued);
    }

}
