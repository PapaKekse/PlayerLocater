package org.playerlocater.commands;

import dev.jorel.commandapi.CommandAPIBukkitConfig;
import dev.jorel.commandapi.CommandAPICommand;
import org.bukkit.ChatColor;
import org.playerlocater.Main;
import org.playerlocater.language.LanguageManager;

public class ReloadCommand {

    public static CommandAPICommand getCommand() {
        Main main = Main.getInstance();
        LanguageManager languageManager = main.getLanguageManager();

        return new CommandAPICommand("reload")
                .executesPlayer((sender, args) -> {
                    main.reloadConfig();
                    languageManager.reloadLanguage();
                    sender.sendMessage(main.PLAYERLOCATER_PREFIX + ChatColor.DARK_GRAY + " ◘ " + languageManager.getMessage("command.reload.reload_success"));
                });
    }

}
