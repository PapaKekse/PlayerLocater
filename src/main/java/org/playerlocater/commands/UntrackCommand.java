package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.PlayerArgument;
import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

public class UntrackCommand {
    public static CommandAPICommand getCommand() {
        return new CommandAPICommand("untrack")
                .withArguments(new PlayerArgument("player"))
                .withPermission("position.untrack")
                .executesPlayer((sender, args) -> {
                    Main main = Main.getInstance();
                    Component prefix = main.getPrefix();
                    Player target = (Player) args.get("player");

                    if (target == null) {
                        sender.sendMessage(prefix.append(Component.text(Main.getInstance().getLanguageManager().getMessage("command.untrack.player_not_online"))));
                        return;
                    }

                    main.getTrackingManager().untrackPlayer(sender, target);
                    sender.sendMessage(prefix.append(Component.text(Main.getInstance().getLanguageManager().getMessage("command.untrack.success").replace("%player-name%", target.getName()))));
                });
    }
}
