package org.playerlocater.utils;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

import java.util.List;
import java.util.UUID;

//requester's are the people that would have the saved private position in the Actionbar between the public position

public class Bossbarrequest {
    private Main main;

    public Bossbarrequest(Main main) {
        this.main = main;
    }


    public void setRequester(UUID uuid, UUID target) {
        main.BBrequester.add(uuid);
        main.BBposition.put(uuid, target);
        Bukkit.getPlayer(uuid).sendMessage(main.BBrequester.toString());
    }

    public List getRequesters() {
        return main.BBrequester;
    }

    public UUID getRequestTarget(UUID uuid) {
        return main.BBposition.get(uuid);
    }

    public void removeRequester(UUID uuid) {
        if (main.BBposition.containsKey(uuid) && main.BBrequester.contains(uuid)) {
            main.BBposition.remove(uuid);
            main.BBrequester.remove(uuid);
        }
    }

}
