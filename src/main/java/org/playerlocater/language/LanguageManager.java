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
    private File file;

    public LanguageManager() {
        main = Main.getInstance();
        gson = new Gson();
    }

    public boolean loadLanguageFile() {
        file = new File(main.getDataFolder() + "/lang", main.getConfig().getString("language") + ".json");
        if (file.exists()) {
            try (FileReader reader = new FileReader(file)) {
                jsonConfig = gson.fromJson(reader, JsonObject.class);
                if (jsonConfig == null) {
                    throw new JsonParseException("Language File is null");
                }
                return true;
            } catch (IOException | JsonParseException e) {
                Bukkit.getLogger().warning("Error loading language JSON file: " + e.getMessage());
                return false;
            }
        } else {
            Bukkit.getLogger().warning("Couldn't start as an invalid language file was selected in config.yml");
            return false;
        }
    }

    public String getMessage(String message) {
        if (jsonConfig != null && jsonConfig.has(message)) {
            return jsonConfig.get(message).getAsString();
        } else {
            return message;
        }
    }

    public Boolean reloadLanguage() {
        return loadLanguageFile();
    }

    public File getActualLanguageFile() {
        return file;
    }
}
