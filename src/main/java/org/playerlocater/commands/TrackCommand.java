package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.PlayerArgument;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

public class TrackCommand {
    public static CommandAPICommand getCommand() {
        return new CommandAPICommand("track")
                .withArguments(new PlayerArgument("player").setOptional(true))
                .executesPlayer((sender, args) -> {
                    Player target = (Player) args.get("player");
                    Main main = Main.getInstance();

                        if (target == null) {
                            sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + Main.getInstance().getLanguageManager().getMessage("command.track.player_not_online"));
                            return;
                        }

                        main.getTrackingManager().trackPlayer(sender, target);
                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + Main.getInstance().getLanguageManager().getMessage("command.track.success"));
                });
    }
}
