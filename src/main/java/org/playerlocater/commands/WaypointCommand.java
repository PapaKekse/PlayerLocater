package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.Argument;
import dev.jorel.commandapi.arguments.ArgumentSuggestions;
import dev.jorel.commandapi.arguments.StringArgument;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.language.LanguageManager;
import org.playerlocater.position.PositionManager;
import org.playerlocater.position.exception.PlayerNotFoundException;
import org.playerlocater.position.exception.PositionDuplicateException;
import org.playerlocater.position.exception.PositionNotFoundException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WaypointCommand {

    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        PositionManager positionManager = main.getPositionManager();
        LanguageManager languageManager = main.getLanguageManager();
        Component prefix = main.getPrefix();

        return new CommandAPICommand("waypoint")
                .withPermission("position.waypoint")
                .withSubcommand(
                        new CommandAPICommand("save")
                                .withArguments(new StringArgument("name"))
                                .withPermission("position.waypoint.save")
                                .executesPlayer((sender, args) -> {
                                    try {
                                        if (positionManager.newPosition(sender, (String) args.get("name"), sender.getLocation())) sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.waypoint.save.position_saved").replace("%position-name%", (String) args.get("name")))));
                                    } catch (IOException e) {
                                        sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.error_occurred"))));
                                    } catch (PositionDuplicateException e) {
                                        sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.waypoint.save.position_already_saved"))));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("remove")
                                .withArguments(new StringArgument("name").replaceSuggestions(ArgumentSuggestions.strings((info) -> {
                                    Player sender = (Player) info.sender();
                                    try {
                                        return positionManager.getPositions(sender).keySet().toArray(new String[0]);
                                    } catch (IOException e) {
                                        return new String[0];
                                    } catch (PlayerNotFoundException e) {
                                        return new String[0];
                                    }
                                })))
                                .withPermission("position.waypoint.remove")
                                .executesPlayer((sender, args) -> {
                                    try {
                                        if (positionManager.removePosition(sender, (String) args.get("name"))) sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.waypoint.remove.position_removed").replace("%position-name%", (String) args.get("name")))));
                                    } catch (IOException e) {
                                        sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.error_occurred"))));
                                    } catch (PlayerNotFoundException e) {
                                        sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.waypoint.remove.player_not_found"))));
                                    } catch (PositionNotFoundException e) {
                                        sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.waypoint.remove.position_not_found"))));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("get")
                                .withArguments(new StringArgument("name").replaceSuggestions(ArgumentSuggestions.strings((info) -> {
                                    Player sender = (Player) info.sender();
                                    try {
                                        return positionManager.getPositions(sender).keySet().toArray(new String[0]);
                                    } catch (IOException e) {
                                        return new String[0];
                                    } catch (PlayerNotFoundException e) {
                                        return new String[0];
                                    }
                                })))
                                .withPermission("position.waypoint.get")
                                .executesPlayer((sender, args) -> {
                                    try {
                                        String name = (String) args.get("name");
                                        sender.sendMessage(toChatPosition(positionManager.getPosition(sender, name), name));
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    } catch (PlayerNotFoundException | PositionNotFoundException e) {
                                        sender.sendMessage(prefix.append(Component.text(languageManager.getMessage("command.waypoint.get.position_not_found"))));
                                    }
                                })
                )
                ;
    }

    private static Component toChatPosition(Location location, String waypointName) {
        MiniMessage miniMessage = MiniMessage.miniMessage();

        return miniMessage.deserialize("\n <color:#F3E2D4><b>Waypoint:</b></color> <color:#c5b0cd>" + waypointName + "</color>")
                .append(miniMessage.deserialize("\n <color:#CADCAE><b>X:</b> </color>" + "<color:#568f87>" + location.getBlockX() + "</color>"))
                .append(miniMessage.deserialize("\n <color:#CADCAE><b>Y:</b> </color>" + "<color:#568f87>" + location.getBlockY() + "</color>"))
                .append(miniMessage.deserialize("\n <color:#CADCAE><b>Z:</b> </color>" + "<color:#568f87>" + location.getBlockZ() + "</color> \n"));
    }
}
