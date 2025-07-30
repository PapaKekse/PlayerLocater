package org.playerlocater.commands;

import org.bukkit.World;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.utils.PositionMessageTransformer;
import org.playerlocater.utils.Settings;
import org.playerlocater.utils.Translater;

public class PositionBrodcast {
    PositionMessageTransformer transform = new PositionMessageTransformer();
    Translater translater = new Translater();
    Settings settings;
    Main main;
    World world;

    public PositionBrodcast(Main main, Player player) {
        this.main = main;
        settings = new Settings(this.main);
        world = player.getWorld();

        transform.TransformToChatPublic(player.getLocation(), player.getName());

        String X2 = String.valueOf(transform.getpublicX());
        String Y2 = String.valueOf(transform.getpublicY());
        String Z2 = String.valueOf(transform.getpublicZ());

        String worldname_case = world.getName();
        String worldname;

        switch (worldname_case) {
            case "world_nether":
                worldname = "Nether";
                break;
            case "world_the_end":
                worldname = "End";
                break;
            default:
                worldname = "Overworld";
        }

      // ActionbarBrodcastScheduler actionbarscheduler = new ActionbarBrodcastScheduler(this.main);
      // if (main.ids.get("Actionbar") != null) {
      //     if (Bukkit.getScheduler().isCurrentlyRunning(main.ids.get("Actionbar"))) {
      //         Bukkit.getScheduler().cancelTask(main.ids.get("Actionbar"));
      //         main.ids.remove("Actionbar");
      //         actionbarscheduler.start(worldname, X2, Y2, Z2, player);
      //     } else {
      //         Bukkit.getScheduler().cancelTask(main.ids.get("Actionbar"));
      //     }
      // } else {
      //     actionbarscheduler.start(worldname, X2, Y2, Z2, player);
      // }

    }
}