package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import org.bukkit.configuration.file.FileConfiguration;
import org.playerlocater.Main;

public class PositionCommand {

    public PositionCommand() {
        FileConfiguration config = Main.getInstance().getConfig();

        CommandAPICommand command = new CommandAPICommand("position")
                .withAliases("pos")
                .withPermission("position")
                .withSubcommand(WaypointCommand.getCommand()) //Waypoint Command
                .withSubcommand(ReloadCommand.getCommand()); //Reload Command


        if (config.getBoolean("track")) {
            command.withSubcommand(TrackCommand.getCommand())
                    .withSubcommand(UntrackCommand.getCommand());
        }

        if (config.getBoolean("groups")) {
            command.withSubcommand(GroupCommand.getCommand())
                    .withSubcommand(ShareCommand.getCommand());
        }

        command.register();
    }
}
