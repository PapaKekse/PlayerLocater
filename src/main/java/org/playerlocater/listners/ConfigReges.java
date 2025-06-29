package org.playerlocater.listners;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.playerlocater.Main;

import java.io.*;
import java.util.UUID;
import java.util.logging.Level;

public class ConfigReges implements Listener {
    Main main;

    public ConfigReges(Main main) {
        this.main = main;

        // Pfad des übergeordneten Ordners
        String Path = main.getDataFolder().getPath();

        // Überprüfen, ob der übergeordnete Ordner existiert
        File parentDir = new File(Path);
        if (!parentDir.exists()) {
            System.out.println("Der übergeordnete Ordner existiert nicht.");
            return;
        }

        String newFolderPath = Path + "/player-config";

        // Erstellen des neuen Ordners
        File newFolder = new File(newFolderPath);

        // Überprüfen, ob der neue Ordner erfolgreich erstellt wurde
        if (!newFolder.exists()) {
            newFolder.mkdir();
            System.out.println("Der neue Ordner wurde erfolgreich erstellt.");
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        UUID player = event.getPlayer().getUniqueId();

        String Path = main.getDataFolder().getPath() + "/player-config";
        String filename = "/" + player.toString() + ".yml";

        File file = new File(Path, filename);

        YamlConfiguration positions = YamlConfiguration.loadConfiguration(file);

        try {
            positions.save(file);
        } catch (IOException e) {
            Bukkit.getLogger().log(Level.SEVERE ,"Could not save positions file.\nHere is the stack trace:");
            e.printStackTrace();
        }
    }
}
