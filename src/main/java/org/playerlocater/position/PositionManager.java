package org.playerlocater.position;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.position.exception.PlayerNotFoundException;
import org.playerlocater.position.exception.PositionDuplicateException;
import org.playerlocater.position.exception.PositionNotFoundException;

import java.io.*;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PositionManager {
    private File file = new File(Main.getInstance().getDataFolder(), "positions.json");

    public boolean newPosition(Player player, String positionName, Location location) throws IOException, PositionDuplicateException {
        Map<UUID, Map<String, SimpleLocation>> positions;
        Map<String, SimpleLocation> position;

        Type mapToken = new TypeToken<Map<UUID, Map<String, SimpleLocation>>>() {}.getType();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        if(!file.exists()) {
            file.createNewFile();
        }

        try (Reader reader = new FileReader(file)) {
            positions = gson.fromJson(reader, mapToken);
            if (positions == null) {
                positions = new HashMap<>();
            }
        }

        if (!positions.containsKey((player.getUniqueId()))) { //If no Position was saved from a Player
            position = new HashMap<>();
            position.put(positionName, new SimpleLocation(location));
            positions.put(player.getUniqueId(), position);
        } else {
            position = positions.get(player.getUniqueId());
            if (position.containsKey(positionName)) throw new PositionDuplicateException("This position already exists.");
            position.put(positionName, new SimpleLocation(location));
        }

        try (Writer writer = new FileWriter(file)) {
            gson.toJson(positions, writer);
        }

        return true;
    }

    public Location getPosition(Player player, String positionName) throws IOException, PlayerNotFoundException, PositionNotFoundException {
        if (!getPositions(player).containsKey(positionName)) throw new PositionNotFoundException("This position does not exist in the \"positions.json\" file.");
        SimpleLocation simpleLocation = getPositions(player).get(positionName);
        return simpleLocation.toLocation();
    }

    public Map<String, SimpleLocation> getPositions(Player player) throws IOException, PlayerNotFoundException {
        Map<UUID, Map<String, SimpleLocation>> positions;

        Type mapToken = new TypeToken<Map<UUID, Map<String, SimpleLocation>>>() {}.getType();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (Reader reader = new FileReader(file)) {
            positions = gson.fromJson(reader, mapToken);
        }

        if (positions == null || !positions.containsKey(player.getUniqueId())) throw new PlayerNotFoundException("The player does not exist in the \"positions.json\" file.");

        return positions.get(player.getUniqueId());
    }

    public boolean removePosition(Player player, String positionName) throws IOException, PlayerNotFoundException, PositionNotFoundException {
        Map<UUID, Map<String, SimpleLocation>> positions;
        Map<String, SimpleLocation> position;

        Type mapToken = new TypeToken<Map<UUID, Map<String, SimpleLocation>>>() {}.getType();
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        try (Reader reader = new FileReader(file)) {
            positions = gson.fromJson(reader, mapToken);
        }

        if (positions == null || !positions.containsKey(player.getUniqueId())) throw new PlayerNotFoundException("The player does not exist in the \"positions.json\" file.");

        position = positions.get(player.getUniqueId());
        if (!position.containsKey(positionName)) throw new PositionNotFoundException("This position does not exist in the \"positions.json\" file.");

        position.remove(positionName);

        try (Writer writer = new FileWriter(file)) {
            gson.toJson(positions, writer);
        }
        return true;
    }

}
