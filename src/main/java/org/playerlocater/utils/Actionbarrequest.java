package org.playerlocater.utils;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

import java.util.List;
import java.util.UUID;

//requester's are the people that would have the saved private position in the Actionbar between the public position

public class Actionbarrequest {
    private Main main;

    public Actionbarrequest(Main main) {
        this.main = main;
    }


    public void setRequester(UUID uuid, Location position) {
     //  main.ABrequester.add(uuid);
     //  /*int X = (int) position.getX();
     //  int Y = (int) position.getY();
     //  int Z = (int) position.getZ();
     //  Location location = new Location(position.getWorld(), (double) X, (double) Y, (double) Z);*/
     //  main.ABposition.put(uuid, position);
    }

    public List getRequesters() {
        return null;
       // return main.ABrequester;
    }

    public Location getRequestPosition(UUID uuid) {
        return null;
      //  return main.ABposition.get(uuid);
    }

    public void removeRequester(UUID uuid) {
      //  if (main.ABposition.containsKey(uuid) && main.ABrequester.contains(uuid)) {
      //      main.ABposition.remove(uuid);
      //      main.ABrequester.remove(uuid);
      //  }
    }

}
