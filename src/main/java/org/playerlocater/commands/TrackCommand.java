package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import dev.jorel.commandapi.arguments.PlayerArgument;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;
import org.playerlocater.utils.BossBarRequest;

public class TrackCommand {
    public static CommandAPICommand getCommand() {
        return new CommandAPICommand("track")
                .withArguments(new PlayerArgument("player"))
                .executesPlayer((sender, args) -> {
                    BossBarRequest bossbarrequest = Main.getInstance().getBossBarRequest();
                    Player target = (Player) args.get("player");
                    Main main = Main.getInstance();

                    bossbarrequest.removeRequester(sender.getUniqueId());
                        if (target == null) {
                            sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + Main.getInstance().getLanguageManager().getMessage("command.track.player_not_online"));
                        } else {
                            if (!main.bossbar.getBossbarList().contains(target.getUniqueId())) {
                                main.bossbar.createBossbar(target.getUniqueId());
                            }
                            bossbarrequest.setRequester(sender.getUniqueId(), target.getUniqueId());
                        }
                });
    }
}
