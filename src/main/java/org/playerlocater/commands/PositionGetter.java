package org.playerlocater.commands;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.playerlocater.utils.PositionMessigeTransform;
import org.playerlocater.utils.Translater;


public class PositionGetter {
    Translater translater = new Translater();
    PositionMessigeTransform transform = new PositionMessigeTransform();

    public PositionGetter(Player p, String[] args, int argsnumber) {
        String auswahlvp = args[argsnumber];
        Player player = Bukkit.getServer().getPlayer(auswahlvp);

        transform.TransformToChatPrivate(player.getLocation(), p, player.getName());
    }
}
