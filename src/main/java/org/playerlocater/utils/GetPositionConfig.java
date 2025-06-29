package org.playerlocater.utils;

import org.bukkit.entity.Player;
import org.playerlocater.Main;

import java.io.File;
import java.util.UUID;

public class GetPositionConfig {

    Main main;

    public GetPositionConfig(Main main) {
        this.main = main;
    }

    public File getPlayerConfig(Player player) {
        UUID posuuid = player.getUniqueId();

        String Path = main.getDataFolder().getPath() + "/player-config";
        String filename = "/" + posuuid.toString() + ".yml";
        File file = new File(Path + filename);

        return file;
    }

}
