package org.playerlocater.language;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.playerlocater.Main;

public class onJoinLanguageError implements Listener {
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onJoin(PlayerJoinEvent e) {
        e.getPlayer().kick(Main.getInstance().getPrefix().append(MiniMessage.miniMessage().deserialize("<color:#ff0400>Invalid language file selected.</color>")));
    }
}
