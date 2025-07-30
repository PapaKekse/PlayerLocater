package org.playerlocater;

import dev.jorel.commandapi.CommandAPI;
import dev.jorel.commandapi.CommandAPIBukkitConfig;
import net.kyori.adventure.bossbar.BossBar;
import net.minso.chathead.API.ChatHeadAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.playerlocater.commands.PositionCommand;
import org.playerlocater.groups.GroupManager;
import org.playerlocater.language.LanguageManager;
import org.playerlocater.listners.*;
import org.playerlocater.position.PositionManager;
import org.playerlocater.schedules.ShareBrodcastScheduler;
import org.playerlocater.track.TrackerScheduler;
import org.playerlocater.track.TrackingListener;
import org.playerlocater.track.TrackingManager;
import org.playerlocater.utils.*;

import java.io.*;
import java.util.*;

public final class Main extends JavaPlugin implements TabCompleter {

    private static Main instance;

    @Override
    public void onLoad() {
        instance = this;

        trackingManager = new TrackingManager();
        positionManager = new PositionManager();
        languageManager = new LanguageManager();
        groupManager = new GroupManager();

        CommandAPI.onLoad(new CommandAPIBukkitConfig(this).silentLogs(true));
        new PositionCommand();
    }

    public static Main getInstance() {
        return instance;
    }

    private Translater translater = new Translater();
    public String PLAYERLOCATER_PREFIX = translater.translate("#0995fbP#2280fbl#3c6afco#5555fcc#6f40fca#882bfct#a215fde#bb00fdr");
    public HashMap<UUID, Boolean> Yes;
    public HashMap<UUID, org.bukkit.ChatColor> Color;

    private TrackingManager trackingManager;
    private LanguageManager languageManager;
    private GroupManager groupManager;
    private PositionManager positionManager;

    public TrackingManager getTrackingManager() { return trackingManager; }
    public LanguageManager getLanguageManager() {
        return languageManager;
    }
    public GroupManager getGroupManager() {
        return groupManager;
    }
    public PositionManager getPositionManager() {
        return positionManager;
    }

    @Override
    public void onEnable() {
        CommandAPI.onEnable();

        saveDefaultConfig();

        saveResource("lang/lang_de.yml", false);
        saveResource("lang/lang_en.yml", false);

        ChatHeadAPI.initialize(this);

        //Bosbar: for Tracking
        new TrackerScheduler().start();

        //Actionbar: for Sharing
        ShareBrodcastScheduler ABscheduler = new ShareBrodcastScheduler(this);
        //COMMAND ABscheduler.start();

        //Register Events
        Bukkit.getPluginManager().registerEvents(new TabPosition(this), this);
        Bukkit.getPluginManager().registerEvents(new ConfigJoin(this), this);
        Bukkit.getPluginManager().registerEvents(new ConfigReges(this), this);
        Bukkit.getPluginManager().registerEvents(new GuiInteract(this), this);
        Bukkit.getPluginManager().registerEvents(new TrackingListener(), this);

        //List Yes
        File datei = new File(this.getDataFolder(), "/Yes_No.jo");
        if (datei.exists()) {
            try {
                InputStream stream = new FileInputStream(datei);
                ObjectInputStream objecttStream = new ObjectInputStream(stream);
                Yes = (HashMap<UUID, Boolean>) objecttStream.readObject();
                objecttStream.close();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            Yes = new HashMap<>();
        }
        //List Color
        File dateicolor = new File(this.getDataFolder(), "/Color.jo");
        if (dateicolor.exists()) {
            try {
                InputStream stream = new FileInputStream(dateicolor);
                ObjectInputStream objecttStream = new ObjectInputStream(stream);
                Color = (HashMap<UUID, ChatColor>) objecttStream.readObject();
                objecttStream.close();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            Color = new HashMap<>();
        }


        for (Player player : Bukkit.getOnlinePlayers()) {
            player.setPlayerListFooter(" ");
        }


    }

    @Override
    public void onDisable() {
        CommandAPI.onDisable();

        trackingManager.getTrackingBarCreator().getBossBarList().forEach(uuid -> {
            BossBar bossBar = trackingManager.getTrackingBarCreator().getBossBar(uuid);


            trackingManager.getViewers(bossBar).forEach(uuid1 -> {
                bossBar.removeViewer(Bukkit.getPlayer(uuid1));
            });
        });

        //Liste Yes
        if (Yes != null) {
            if (!Yes.isEmpty()) {
                if (!this.getDataFolder().exists()) {
                    this.getDataFolder().mkdirs();
                }
                File datei = new File(this.getDataFolder(), "/Yes_No.jo");
                try {
                    OutputStream stream = new FileOutputStream(datei);
                    ObjectOutputStream objectStream = new ObjectOutputStream(stream);
                    objectStream.writeObject(Yes);
                    objectStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        //Liste Color
        if (Color != null) {
            if (Color.size() > 0) {
                if (!this.getDataFolder().exists()) {
                    this.getDataFolder().mkdirs();
                }
                File datei = new File(this.getDataFolder(), "/Color.jo");
                try {
                    OutputStream stream = new FileOutputStream(datei);
                    ObjectOutputStream objectStream = new ObjectOutputStream(stream);
                    objectStream.writeObject(Color);
                    objectStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

}

