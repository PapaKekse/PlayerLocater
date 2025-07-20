package org.playerlocater.language;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.playerlocater.Main;

import java.io.File;

public class LanguageManager {

    private Main main;
    private YamlConfiguration yamlConfiguration;

    public LanguageManager() {
        main = Main.getInstance();
        //Make file the selected language file in config.yml
        File file = new File(main.getDataFolder() + "/lang", main.getConfig().getString("language") + ".yml");
        //If The File exists
        if (file.exists()) {
            yamlConfiguration = YamlConfiguration.loadConfiguration(file);
        } else {
            Bukkit.getLogger().warning("Couldn't start as an invalid language file was selected in config.yml");
            //Disabling the Plugin
            Bukkit.getPluginManager().disablePlugin(main);
            Bukkit.getLogger().info("PlayerLocater has been disabled.");
        }
    }

    public String getMessage(String message) {
        if (yamlConfiguration.getString(message) != null) {
            return yamlConfiguration.getString(message);
        } else {
            return message;
        }
    }

    public void reloadLanguage() {
        File file = new File(main.getDataFolder() + "/lang", main.getConfig().getString("language") + ".yml");
        //If The File exists
        if (file.exists()) {
            yamlConfiguration = YamlConfiguration.loadConfiguration(file);
        } else {
            Bukkit.getLogger().warning("Couldn't start as an invalid language file was selected in config.yml");
            //Disabling the Plugin
            Bukkit.getPluginManager().disablePlugin(main);
            Bukkit.getLogger().info("PlayerLocater has been disabled.");
        }
    }

}
