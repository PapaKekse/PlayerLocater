package org.playerlocater.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.playerlocater.utils.GetHead;

public class PlayerHead implements CommandExecutor {
    GetHead getHead = new GetHead();
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Player p = (Player) sender;
        p.getInventory().addItem(getHead.getHead(p));
        return false;
    }
}
