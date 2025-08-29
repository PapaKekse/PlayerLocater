package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.StringArgument;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.groups.GroupManager;
import org.playerlocater.groups.exceptions.GroupNotFoundException;
import org.playerlocater.language.LanguageManager;
import org.playerlocater.position.PositionManager;
import org.playerlocater.position.exception.PlayerNotFoundException;
import org.playerlocater.position.exception.PositionNotFoundException;

import java.io.IOException;

public class ShareCommand {
    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        LanguageManager languageManager = main.getLanguageManager();
        PositionManager positionManager = Main.getInstance().getPositionManager();
        GroupManager groupManager = Main.getInstance().getGroupManager();

        return new CommandAPICommand("share")
                .withArguments(new StringArgument("waypoint-name").replaceSuggestions(ArgumentSuggestions.strings((info) -> {
                    Player sender = (Player) info.sender();
                    try {
                        return positionManager.getPositions(sender).keySet().toArray(new String[0]);
                    } catch (IOException e) {
                        return new String[0];
                    } catch (PlayerNotFoundException e) {
                        return new String[0];
                    }
                })))
                .withArguments(new StringArgument("group").replaceSuggestions(ArgumentSuggestions.strings((info) -> {
                    Player sender = (Player) info.sender();
                    return groupManager.getPlayerGroups(sender).toArray(new String[0]);
                })))
                .withPermission("position.share")
                .executesPlayer((sender, args) -> {
                    try {
                        Component component = toChatPosition(positionManager.getPosition(sender, (String) args.get("waypoint-name")), (String) args.get("waypoint-name"), sender.getName());

                        groupManager.getPlayers((String) args.get("group")).forEach(uuid -> {
                            Player player = Bukkit.getPlayer(uuid);
                            if (player != null && player.isOnline()) {
                                player.sendMessage(component);
                            }
                        });
                    } catch (GroupNotFoundException e) {
                        sender.sendMessage(main.getPrefix().append(Component.text(languageManager.getMessage("command.share.group_not_found"))));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    } catch (PlayerNotFoundException e) {
                        throw new RuntimeException(e);
                    } catch (PositionNotFoundException e) {
                        sender.sendMessage(main.getPrefix().append(Component.text(languageManager.getMessage("command.share.position_not_found"))));
                    }
                });
    }

    private static Component toChatPosition(Location location, String waypointName, String playerName) {
        MiniMessage miniMessage = MiniMessage.miniMessage();

        return miniMessage.deserialize("\n <color:#F3E2D4><b>Waypoint:</b></color> <color:#c5b0cd> " + waypointName + " (" + playerName + ")" + "</color>")
                .append(miniMessage.deserialize("\n <color:#CADCAE><b>X:</b> </color>" + "<color:#568f87>" + location.getBlockX() + "</color>"))
                .append(miniMessage.deserialize("\n <color:#CADCAE><b>Y:</b> </color>" + "<color:#568f87>" + location.getBlockY() + "</color>"))
                .append(miniMessage.deserialize("\n <color:#CADCAE><b>Z:</b> </color>" + "<color:#568f87>" + location.getBlockZ() + "</color> \n"));
    }
}
