package org.playerlocater;

import com.tchristofferson.configupdater.ConfigUpdater;
import dev.jorel.commandapi.CommandAPI;
import dev.jorel.commandapi.CommandAPIBukkitConfig;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.minso.chathead.API.ChatHeadAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.playerlocater.commands.PositionCommand;
import org.playerlocater.groups.GroupManager;
import org.playerlocater.language.LanguageManager;
import org.playerlocater.language.onJoinLanguageError;
import org.playerlocater.listners.*;
import org.playerlocater.position.PositionManager;
import org.playerlocater.track.TrackerScheduler;
import org.playerlocater.track.TrackingListener;
import org.playerlocater.track.TrackingManager;

import java.io.File;
import java.io.IOException;
import java.util.Collections;

public final class Main extends JavaPlugin implements TabCompleter {

    private static Main instance;

    @Override
    public void onLoad() {
        instance = this;

        trackingManager = new TrackingManager();
        positionManager = new PositionManager();
        groupManager = new GroupManager();

        CommandAPI.onLoad(new CommandAPIBukkitConfig(this).silentLogs(true));
    }

    public static Main getInstance() {
        return instance;
    }

    private MiniMessage miniMessage = MiniMessage.miniMessage();
    private Component PLAYERLOCATER_PREFIX = miniMessage.deserialize("<gradient:#0995fb:#bb00fd>Plocater</gradient> <dark_gray>◘</dark_gray> ");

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
    public Component getPrefix() {
        return PLAYERLOCATER_PREFIX;
    }

    @Override
    public void onEnable() {
        CommandAPI.onEnable();

        saveDefaultConfig();


        saveResource("lang/lang_de.json", false);
        saveResource("lang/lang_en.json", false);

        File configFile = new File(getDataFolder(), "config.yml");

        try {
            ConfigUpdater.update(this, "config.yml", configFile, Collections.emptyList());
        } catch (IOException e) {
            e.printStackTrace();
        }

        languageManager = new LanguageManager();
        if (languageManager.loadLanguageFile()) {
            new PositionCommand();
        } else {
            Bukkit.getPluginManager().registerEvents(new onJoinLanguageError(), this);
            //Bukkit.getOnlinePlayers().forEach(player -> {
            //    player.kick(Main.getInstance().getPrefix().append(MiniMessage.miniMessage().deserialize("<color:#ff0400>Invalid language file selected.</color>")));
            //});
        }

        ChatHeadAPI.initialize(this);

        new TrackerScheduler().start();

        //Register Events
        if (getConfig().getBoolean("tab-position")) {
            Bukkit.getPluginManager().registerEvents(new TabPosition(this), this);
        }
        if (getConfig().getBoolean("track")) {
            Bukkit.getPluginManager().registerEvents(new TrackingListener(), this);
            for (Player player : Bukkit.getOnlinePlayers()) {
                player.setPlayerListFooter(" ");
            }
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
    }

}

