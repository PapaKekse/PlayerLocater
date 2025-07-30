package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import org.playerlocater.Main;

public class PositionCommand {

    public PositionCommand() {
        new CommandAPICommand("position")
                .withAliases("pos")
                //.withSubcommand(DebugCommand.getCommand()) //Debug Command
                .withSubcommand(WaypointCommand.getCommand()) //Waypoint Command
                .withSubcommand(ReloadCommand.getCommand()) //Reload Command
                .withSubcommand(GroupCommand.getCommand()) //Group Command
                .withSubcommand(TrackCommand.getCommand())
                .withSubcommand(UntrackCommand.getCommand())
                .register(Main.getInstance());
    }
}
