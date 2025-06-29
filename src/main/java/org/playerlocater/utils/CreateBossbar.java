package org.playerlocater.utils;

import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.playerlocater.Main;

import java.util.List;
import java.util.UUID;

public class CreateBossbar {

    public void createBossbar(UUID pursued) {
        System.out.println("BossBar for Player: " + Bukkit.getPlayer(pursued).getName() + " created!");
        BossBar bossBar = BossBar.bossBar(Component.text("Temp-Name"), 0.0f, BossBar.Color.WHITE, BossBar.Overlay.PROGRESS);
        Main.getInstance().PerBossbarPlayers.add(pursued);
        Main.getInstance().PerBossbar.put(pursued, bossBar);
    }

    public BossBar getBossbar(UUID pursued) {
        System.out.println("BossBar for Player: " + Bukkit.getPlayer(pursued).getName() + " getted!");
        return Main.getInstance().PerBossbar.get(pursued);
    }

    public List<UUID> getBossbarList() {
        return Main.getInstance().PerBossbarPlayers;
    }

    public void removeBossbar(UUID pursued) {
        System.out.println("BossBar for Player: " + Bukkit.getPlayer(pursued).getName() + " removed!");
        Main.getInstance().PerBossbarPlayers.remove(pursued);
        Main.getInstance().PerBossbar.remove(pursued);
    }

}
