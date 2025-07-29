package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.StringArgument;
import org.bukkit.ChatColor;
import org.playerlocater.Main;
import org.playerlocater.language.LanguageManager;
import org.playerlocater.position.PositionManager;
import org.playerlocater.position.exception.PlayerNotFoundException;
import org.playerlocater.position.exception.PositionDuplicateException;
import org.playerlocater.position.exception.PositionNotFoundException;

import java.io.IOException;

public class WaypointCommand {

    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        PositionManager positionManager = main.getPositionManager();
        LanguageManager languageManager = main.getLanguageManager();

        return new CommandAPICommand("waypoint")
                .withSubcommand(
                        new CommandAPICommand("save")
                                .withArguments(new StringArgument("name"))
                                .executesPlayer((sender, args) -> {
                                    try {
                                        if (positionManager.newPosition(sender, (String) args.get("name"), sender.getLocation())) sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.save.position_saved").replace("%position-name%", (String) args.get("name")));
                                    } catch (IOException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.error_occurred"));
                                    } catch (PositionDuplicateException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.save.position_already_saved"));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("remove")
                                .withArguments(new StringArgument("name"))
                                .executesPlayer((sender, args) -> {
                                    try {
                                        if (positionManager.removePosition(sender, (String) args.get("name"))) sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.remove.position_removed").replace("%position-name%", (String) args.get("name")));
                                    } catch (IOException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.error_occurred"));
                                    } catch (PlayerNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.remove.player_not_found"));
                                    } catch (PositionNotFoundException e) {
                                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.waypoint.remove.position_not_found"));
                                    }
                                })
                )
                .withSubcommand(
                        new CommandAPICommand("get")
                                .withArguments(new StringArgument("name"))
                                .executesPlayer((sender, args) -> {
                                    //Coming Soon...
                                })
                )
                ;
    }
}
