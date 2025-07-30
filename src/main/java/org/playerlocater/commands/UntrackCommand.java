package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.PlayerArgument;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

public class UntrackCommand {
    public static CommandAPICommand getCommand() {
        return new CommandAPICommand("untrack")
                .withArguments(new PlayerArgument("player"))
                .executesPlayer((sender, args) -> {
                    Main main = Main.getInstance();
                    Player target = (Player) args.get("player");

                    if (target == null) {
                        sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + Main.getInstance().getLanguageManager().getMessage("command.untrack.player_not_online"));
                        return;
                    }

                    main.getTrackingManager().untrackPlayer(sender, target);
                    sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + Main.getInstance().getLanguageManager().getMessage("command.untrack.success"));
                });
    }
}
