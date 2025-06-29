package org.playerlocater.utils;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.playerlocater.Main;

import java.util.UUID;

public class Settings {

    private Main main;

    public Settings(Main main) {
        this.main = main;
    }


    public void setColor(UUID uuid, ChatColor chatColor) {
        main.Color.put(uuid, chatColor);
    }

    public ChatColor getColor(UUID uuid) {
        return main.Color.get(uuid);
    }

    public boolean getActionbarVisibility(UUID uuid) {
        return main.Yes.get(uuid);
    }

    public void setActionbarVisibility(Player p, Boolean b) {
        main.Yes.put(p.getUniqueId(), b);

        if (b) {
            p.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Du hast erfolgreich die Actionbar-naricht " + ChatColor.GREEN + ChatColor.BOLD + "eingeschaltet");
        } else {
            p.sendMessage(ChatColor.BOLD + main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + ChatColor.GRAY + "Du hast erfolgreich die Actionbarnaricht " + ChatColor.RED + ChatColor.BOLD + "ausgeschaltet");
        }

    }

}
