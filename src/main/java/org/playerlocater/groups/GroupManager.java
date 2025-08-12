package org.playerlocater.groups;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.groups.exceptions.DuplicateGroupException;
import org.playerlocater.groups.exceptions.GroupNotFoundException;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class GroupManager {

    private Map<String, List<UUID>> groups;
    private Cache<Invite, String> invites = CacheBuilder.newBuilder().expireAfterWrite(60, TimeUnit.SECONDS).build();

    private File file = new File(Main.getInstance().getDataFolder(), "groups.json");

    public GroupManager() {
        try {
            Gson gson = new Gson();
            if (file.exists()) {
                Reader reader = new FileReader(file);

                Type mapToken = new TypeToken<Map<String, List<UUID>>>() {
                }.getType();
                this.groups = gson.fromJson(reader, mapToken);
            } else {
                this.groups = new HashMap<>();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    private Main main = Main.getInstance();

    public void addGroup(String name) throws DuplicateGroupException, IOException {
        //If the Group already exist

        if (groups != null) {
            if (groups.containsKey(name)) {
                //Throw the "DuplicateGroupException"
                throw new DuplicateGroupException("Group '" + name + "' already exists.");
            }
        }
        //Put the Group in the Groups Map with an Empty list of Players
        groups.put(name, new ArrayList<>());
        //Save the File, where the groups are saved
        saveGroupJsonFile();
    }

    public void removeGroup(String name) throws GroupNotFoundException, IOException {
       //If group does not exist
       if (groups == null || !groups.containsKey(name)) {
           //Throw the "GroupNotFoundException"
           throw new GroupNotFoundException("Group '" + name + "' does not exist.");
       }
       //Remove the Group with the Group Name from the Map, where the groupes are saved
       groups.remove(name);
       //Save the File, where the groups are saved
       saveGroupJsonFile();
    }

    public List<UUID> getPlayers(String name) throws GroupNotFoundException {
       //If group does not exist
       if (groups == null || !groups.containsKey(name)) {
           //Throw the "GroupNotFoundException"
           throw new GroupNotFoundException("Group '" + name + "' does not exist.");
       }
       return groups.get(name);
    }

    public void addPlayer(String name, Player player) throws GroupNotFoundException, IOException {
       List<UUID> players = getPlayers(name);
       //Add the player to the group
       players.add(player.getUniqueId());
       //Save the File, where the groups are saved
       saveGroupJsonFile();
    }

    public void removePlayer(String name, Player player) throws GroupNotFoundException, IOException {
       //remove Player from the Group
       getPlayers(name).remove(player.getUniqueId());
       //Save the File, where the groups are saved
       saveGroupJsonFile();
    }

    public List<String> getPlayerGroups(Player player) {
        List<String> playerGroups = new ArrayList<>();
        for (Map.Entry<String, List<UUID>> entry : groups.entrySet()) {
            if (entry.getValue().contains(player.getUniqueId())) {
               playerGroups.add(entry.getKey());
            }
        }
        return playerGroups;
    }

    private void saveGroupJsonFile() throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        FileWriter writer = new FileWriter(file);
        gson.toJson(groups, writer);
        writer.close();
    }

    public Cache<Invite, String> getInvites() {
        return invites;
    }

    public void addInvite(Invite invite, String groupName) {
        invites.put(invite, groupName);
    }
}
