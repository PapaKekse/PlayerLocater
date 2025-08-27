package org.playerlocater.language;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.bukkit.Bukkit;
import org.playerlocater.Main;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class LanguageUpdateManager {

    private Main main;

    public LanguageUpdateManager(Main main) {
        this.main = main;
    }

    public void updateLanguage() throws IOException {
        List<String> lang_file_names = new ArrayList<>();
        lang_file_names.add("lang_de.json");
        lang_file_names.add("lang_en.json");

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        File languageFile = main.getLanguageManager().getActualLanguageFile();

        Bukkit.getLogger().info("[PlayerLocater] " + languageFile.getName());

        Type type = new TypeToken<Map<String, String>>(){}.getType();


        Map<String, String> languageObjects; //Data from the language file that is in the server plugin folder.
        Map<String, String> languageRawObjects; //Data form the language file that is in the JAR file.

        try (FileReader fileReader = new FileReader(languageFile)) {
            languageObjects = (Map<String, String>) Optional.ofNullable(gson.fromJson(fileReader, type)).orElse(new HashMap<String, String>());  //Language File from the Plugin Folder, when it was started once.
            //Bukkit.getLogger().info(languageObjects.toString());
        }

        if (languageObjects == null) {

        }

        InputStream inputStream;

        if (lang_file_names.contains(languageFile.getName())) { //Check if there is a self created language file is selected.
            inputStream = Main.class.getClassLoader().getResourceAsStream("lang/" + languageFile.getName());
        } else {
            inputStream = Main.class.getClassLoader().getResourceAsStream("lang/lang_en.json"); //If there is a self created language file selected, the file where it is checked if there are new language Lines, is set to English.
        }

        if (inputStream == null) {
            throw new IllegalArgumentException("File could not be found.");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            languageRawObjects = gson.fromJson(reader, type);
        }

        AtomicInteger count = new AtomicInteger();

        languageRawObjects.keySet().forEach(string -> {
            if (!languageObjects.keySet().contains(string)) { //If the lang file in the plugin folder hasn't the language placeholder (e.g. "command.deactivated").
                languageObjects.put(string, languageRawObjects.get(string));
                Bukkit.getLogger().info("[PlayerLocater] languageRawObjects: " + string);
                count.getAndIncrement();
            }
        });


        List<String> itemsToRemove = new ArrayList<>();

        //If the language file in the JAR hasn't the language placeholder delete it in the language file from the plugin folder file.
        languageObjects.keySet().forEach(string -> {
            if(!languageRawObjects.containsKey(string)) {
                itemsToRemove.add(string);
                Bukkit.getLogger().info("[PlayerLocater] languageObjects: " + string);
                count.getAndIncrement();
            }
        });

        itemsToRemove.forEach(item -> {
            languageObjects.remove(item);
        });

        Bukkit.getLogger().info("[PlayerLocater] " + "Updating language: " + count + " changes.");

        try (FileWriter writer = new FileWriter(main.getDataFolder() + "/lang/" + languageFile.getName())) {
            gson.toJson(languageObjects, writer);
        }

    }
}
