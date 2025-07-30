package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPICommand;
import net.minso.chathead.API.ChatHeadAPI;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.playerlocater.Main;
import org.playerlocater.utils.Settings;

public class DebugCommand {
    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        Settings settings = new Settings(main);

        return new CommandAPICommand("debug")
                .executesPlayer((sender, args) -> {
                    sender.sendMessage(
                            ChatColor.GOLD + "§lDEBUG"
                                    + "\n" + ChatColor.GOLD + "Actionbarvisibility: §f" + String.valueOf(settings.getActionbarVisibility(sender.getUniqueId()))
                                    + "\n" + ChatColor.GOLD + "ActiveWorkers: §f" + Bukkit.getScheduler().getActiveWorkers().size()
                                    + "\n" + ChatColor.GOLD + "PendingTasks: §f" + Bukkit.getScheduler().getPendingTasks().size()
                                    //+ "\n" + ChatColor.GOLD + "ID'S: §f" + main.ids.get("Actionbar") + " | " + main.ids.get("Bossbar")
                                    //+ "\n" + ChatColor.GOLD + "Bossbarrequest's: §f" + main.getBossBarRequest().getRequesters().toString()
                                    + "\n" + ChatColor.GOLD + "Actionbarrequest's: §f" + "COMMAND: debug"  //main.ABrequester.toString()
                    );
                });
    }
}
