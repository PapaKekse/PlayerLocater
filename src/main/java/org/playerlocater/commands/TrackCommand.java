package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.PlayerArgument;
import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

public class TrackCommand {
    public static CommandAPICommand getCommand() {
        return new CommandAPICommand("track")
                .withArguments(new PlayerArgument("player").setOptional(true))
                .withPermission("position.track")
                .executesPlayer((sender, args) -> {
                    Player target = (Player) args.get("player");
                    Main main = Main.getInstance();
                    Component prefix = main.getPrefix();

                        if (target == null) {
                            sender.sendMessage(prefix.append(Component.text(Main.getInstance().getLanguageManager().getMessage("command.track.player_not_online"))));
                            return;
                        }

                        main.getTrackingManager().trackPlayer(sender, target);
                        sender.sendMessage(prefix.append(Component.text(Main.getInstance().getLanguageManager().getMessage("command.track.success").replace("%player-name%", target.getName()))));
                });
    }
}
