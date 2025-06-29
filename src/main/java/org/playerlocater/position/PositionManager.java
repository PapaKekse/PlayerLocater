package org.playerlocater.position;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.utils.GetPositionConfig;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;

public class PositionManager {
    Main main;
    GetPositionConfig getPositions;

    public PositionManager(Main main) {
        this.main = main;
        getPositions = new GetPositionConfig(main);
    }

    public void newPosition(Location location, Player player, String positionname) {
        YamlConfiguration positions = YamlConfiguration.loadConfiguration(getPositions.getPlayerConfig(player));

        positions.set("positions." + positionname, location);

        List<String> list = positions.getStringList("NAME");
        list.add(positionname);

        positions.set("NAME", list);

        try {
            positions.save(getPositions.getPlayerConfig(player));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public Location getPosition(Player player, String positionname) {
        YamlConfiguration playerConfig = YamlConfiguration.loadConfiguration(getPositions.getPlayerConfig(player));
        Location location = (Location) playerConfig.get("positions." + positionname);

        return location;
    }

    public boolean removePosition(Player player, String positionname, String errormessage) {
        Boolean finish = false;

        GetPositionConfig getPositionConfig = new GetPositionConfig(main);
        File file = getPositionConfig.getPlayerConfig(player);
        YamlConfiguration positions = YamlConfiguration.loadConfiguration(file);

        List<String> list = positions.getStringList("NAME");
        if (list.contains(positionname) && positions.contains("positions." + positionname)) {
            list.remove(positionname);
            positions.set("positions." + positionname, null);
            finish = true;
        } else {
            player.sendMessage(errormessage);
        }

        positions.set("NAME", list);

        try {
            positions.save(file);
        } catch (IOException e) {
            Bukkit.getLogger().log(Level.SEVERE ,"Could not save positions file in PositionSavetter.\nHere is the stack trace:");
            e.printStackTrace();
        }
        return finish;
    }

}
