package org.playerlocater.display;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.Collection;


public class ShareDisplay {

    //Use that, when the Player has only one Position shared
    public ShareDisplay(Collection<Player> players, Location location) {
        players.forEach(player -> {

        });
    }


    //Use that, when the Player has one Position shared, and a private position
    public ShareDisplay(Collection<Player> players, Location location, Location priv) {
        players.forEach(player -> {

        });
    }
}
