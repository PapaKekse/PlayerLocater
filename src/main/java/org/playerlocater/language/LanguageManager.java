package org.playerlocater.language;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import org.bukkit.Bukkit;
import org.playerlocater.Main;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class LanguageManager {

    private Main main;
    private JsonObject jsonConfig;
    private Gson gson;

    public LanguageManager() {
        main = Main.getInstance();
        gson = new Gson();

        loadLanguageFile();
    }

    private void loadLanguageFile() {
        File file = new File(main.getDataFolder() + "/lang", main.getConfig().getString("language") + ".json");
        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                jsonConfig = gson.fromJson(reader, JsonObject.class);
                if (jsonConfig == null) {
                    throw new JsonParseException("Language File is null");
                }
            } catch (IOException | JsonParseException e) {
                Bukkit.getLogger().warning("Error loading language JSON file: " + e.getMessage());
                disablePlugin();
            }
        } else {
            Bukkit.getLogger().warning("Couldn't start as an invalid language file was selected in config.yml");
            disablePlugin();
        }
    }

    public String getMessage(String message) {
        if (jsonConfig != null && jsonConfig.has(message)) {
            return jsonConfig.get(message).getAsString();
        } else {
            return message;
        }
    }

    public void reloadLanguage() {
        loadLanguageFile();
    }

    private void disablePlugin() {
        Bukkit.getPluginManager().disablePlugin(main);
        Bukkit.getLogger().info("PlayerLocater has been disabled.");
    }
}
