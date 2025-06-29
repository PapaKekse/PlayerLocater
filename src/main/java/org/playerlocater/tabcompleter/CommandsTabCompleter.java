package org.playerlocater.tabcompleter;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import org.playerlocater.Main;
import org.playerlocater.utils.GetPositionConfig;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommandsTabCompleter implements TabCompleter {
    Main main;

    public CommandsTabCompleter(Main main) {
        this.main = main;
    }

    @Override
    public @Nullable List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
        List<String> list = new ArrayList<>();
        Player player = (Player) sender;
        GetPositionConfig positiongetter = new GetPositionConfig(main);

        // player.sendMessage(String.valueOf(args.length));

        if (args.length == 1) {
            return StringUtil.copyPartialMatches(args[0], Arrays.asList("share", "settings", "get", "debug", "help", "save", "remove", "track", "group", "reload"), new ArrayList<>());
        }
        //#################################____REMOVE
        else if (args[0].equalsIgnoreCase("remove")) {
            YamlConfiguration positions = YamlConfiguration.loadConfiguration(positiongetter.getPlayerConfig(player));
            if (positions.getStringList("NAMES") != null) {
                return StringUtil.copyPartialMatches(args[1], positions.getStringList("NAME"), new ArrayList<>());
            }
        }
        //#################################____SHARE
        else if (args[0].equalsIgnoreCase("share")) {
            YamlConfiguration positions = YamlConfiguration.loadConfiguration(positiongetter.getPlayerConfig(player));
            if (positions.getStringList("NAMES") != null) {
                return StringUtil.copyPartialMatches(args[1], positions.getStringList("NAME"), new ArrayList<>());
            }
        }
        //#################################____SETTINGS
        else if (args[0].equalsIgnoreCase("settings")) {
            if (args.length == 3) {
                if (args[1].equals("actionbar")) {
                    return StringUtil.copyPartialMatches(args[2], Arrays.asList("true", "false"), new ArrayList<>());
                } else if (args[1].equals("color")) {
                    ChatColor chatColor[] = ChatColor.values();
                    List<String> colors = new ArrayList<>();
                    for (ChatColor chatColor1 : chatColor) {
                        if (chatColor1.isColor()) {colors.add(chatColor1.name());}
                    }

                    return StringUtil.copyPartialMatches(args[2], colors, new ArrayList<>());
                }
            } else if (args.length < 4) {
                return StringUtil.copyPartialMatches(args[1], Arrays.asList("actionbar", "color"), new ArrayList<>());
            }
        }
        //#################################____GET
        else if (args[0].equals("get")) {
            if (args.length == 3) {
                if (args[1].equalsIgnoreCase("player")) {
                    for (Player p : Bukkit.getServer().getOnlinePlayers()) {
                        list.add(p.getName());
                    }
                    return StringUtil.copyPartialMatches(args[2], list, new ArrayList<>());
                } else if (args[1].equalsIgnoreCase("pos")) {
                    YamlConfiguration positions = YamlConfiguration.loadConfiguration(positiongetter.getPlayerConfig(player));
                    if (positions.getStringList("NAMES") != null) {
                        return StringUtil.copyPartialMatches(args[2], positions.getStringList("NAME"), new ArrayList<>());
                    }
                }
            } else if (args.length == 2) {
                return StringUtil.copyPartialMatches(args[1], Arrays.asList("player", "pos"), new ArrayList<>());
            }
        }
        //#################################____TRACK
        else if (args[0].equals("track")) {
            for (Player p : Bukkit.getServer().getOnlinePlayers()) {
                list.add(p.getName());
            }
            return StringUtil.copyPartialMatches(args[1], list, new ArrayList<>());
        }
        //#################################____GROUP
        else if (args[0].equalsIgnoreCase("group")) {
            return StringUtil.copyPartialMatches(args[1], Arrays.asList("create", "invite", "remove", "accept"), new ArrayList<>());
        }
        return new ArrayList<>();
    }
}
